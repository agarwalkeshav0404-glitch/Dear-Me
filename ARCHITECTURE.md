# Dear Me — Android architecture

**Status:** Proposed technical design; core platform/minSdk decisions confirmed. Verify the current repository before implementation. This document describes intended architecture, not existing code.

## 1. Baseline and stack

| Area | Decision / recommendation |
| --- | --- |
| Platform | Native Android, Kotlin, Jetpack Compose; minSdk 33 (confirmed) |
| App identity | com.dearme.app; existing single :app module |
| Compile/target | Previously reported API 37; verify Gradle, SDK stability and compatibility; no change without review |
| Build | Gradle Kotlin DSL, existing wrapper and version catalog where present |
| UI | Compose; Material 3 as a starting toolkit, not a finalized visual design |
| Architecture | Proposed MVVM with unidirectional state, repositories, testable domain logic |
| Storage | Room + DataStore proposed, private local storage |
| Scheduling | AlarmManager for justified time-sensitive delivery; WorkManager for deferrable reconciliation |
| Widget | Jetpack Glance proposed |
| APIs | Notification, usage stats, sensors, camera torch, telecom adapters only as approved |
| Testing | JVM unit tests, Android instrumented/Compose tests, physical Android 15 device plus API 33 and newer device matrix |
| Network | None required for core; any optional integrations isolated behind explicit approval |

Do not add all of the libraries now. Inspect and select compatible stable versions when each feature needs them; avoid unnecessary frameworks. Firebase, AI services and external telephony are not baseline dependencies.

## 2. Proposed source structure

Start with feature-oriented packages within the generated `:app` module; evolve only when complexity justifies it.

```text
app/src/main/java/com/dearme/app/
  MainActivity.kt
  ui/
    theme/
    navigation/
    components/
  feature/
    tasks/
    schedule/
    reminders/
    focus/
    challenges/
    alarm/
    wellbeing/
    insights/
    settings/
    callassistant/   # gated; implement only approved subset
  domain/
    model/
    repository/
    scheduling/
    accountability/
  data/
    local/
    repository/
    preferences/
  platform/
    alarm/
    notification/
    permissions/
    usage/
    widget/
    telecom/
    hardware/
app/src/test/
app/src/androidTest/
```

Package names are proposals, not an instruction to create empty directories or move starter files immediately.

## 3. Data and event flow

```mermaid
flowchart TD
  UI[Compose / Widget / Notification action] --> VM[ViewModel or action handler]
  VM --> UC[Use case / Domain policy]
  UC --> R[Repository]
  R --> DB[(Local Room database)]
  UC --> PA[Platform adapter]
  PA --> OS[Android APIs]
  OS --> EV[Receiver / permitted service]
  EV --> UC
  DB --> R
  R --> VM
  VM --> UI
```

Compose observes immutable state, emits events; business policies live outside UI. System callbacks invoke the same domain operations as UI actions. A repository provides the source of truth; platform schedules are derived from persisted state. Inject Clock and test adapters; use structured coroutines, dispatch I/O appropriately. WorkManager is not an exact-alarm replacement.

## 4. Conceptual local data model

| Entity | Purpose / key fields (illustrative) |
| --- | --- |
| TaskSeries | ID, title, optional duration, recurrence, priority, fixed/flexible flag, time zone, constraints, purpose, archived |
| TaskOccurrence | ID, optional series, optional start/end, optional duration and deadline, state, schedule revision, actual timestamps |
| TimetableBlock | Weekly session or break, weekday, local start/end, protection, effective dates, scoped exceptions |
| OccurrenceHistory | Occurrence, event/state change, timestamp, optional skip reason |
| FocusSession | Task occurrence, start/end, paused duration, state |
| PersonalGoal | ID, label, user-provided reason, optional preferences |
| Challenge | ID, start, locked duration, lifecycle state, exceptions |
| ChallengeCommitment | Snapshot of commitment and target, challenge ID, effective date, optional task link |
| ChallengeDay | Challenge, local date, results, exception reason |
| Alarm | ID, local time/date, recurrence, sound/torch/vibration options, verification settings |
| AlarmOccurrence | ID, scheduled instant, state, snooze/follow-up counters, verification outcome |
| UsageSummary | Date, package ID or category, estimated foreground duration, coverage |
| Reflection | Date, optional private text |
| CallPolicy / CallMessage | Only when approved; allowlist/repeat rules, minimal metadata/messages and retention |
| Preferences | Quiet hours, tone, reminder cadence, visibility, privacy choices |

Use foreign keys, relevant indexes, versioned schema and tested migrations. Avoid collecting raw event histories when summaries suffice. No real data in sample DB. Decide encryption and retention before storing sensitive content. Room does not automatically provide application-level database encryption.

### Time and recurrence

Use java.time types: LocalDate/LocalTime plus ZoneId for user-intended schedules; Instant for actual timestamps; stable occurrence IDs and schedule revisions for deduplication. Explicitly handle midnight, time zones, DST, device clock changes, one-time/recurring exceptions, and day/week/future semantics. Use a monotonic elapsed clock for an active timer while possible and reconcile persisted sessions after reboot/process loss.

Resolve a repeating weekly template with date exceptions for a single day or a bounded selected week. Version the template for all future weeks from the confirmed boundary. Preview overlapping exceptions before saving. Keep past occurrences stable.

Derive On Hold from paused and unfinished occurrences. Resume by ID. Allow missing start and deadline together. Keep task duration nullable throughout, with no required completion method. Track actual focus time independently.

Snapshot commitments and targets on challenge start. Enforce locks in domain writes even if linked tasks change. Append new locked commitments with prospective effective dates. Compute elapsed days from dates and completed days, partial results and streaks separately from daily records. Preserve discontinuation and deletion as explicit operations.

### Data portability

Separate user-initiated encrypted backup/restore from selective export and Android backup. Read a consistent local snapshot. Filter exports by explicit selection. Validate password-protected archives in isolation, then apply confirmed changes atomically and reconcile reminders and widgets. Follow [SECURITY.md](SECURITY.md). Optional accounts and cloud sync are future work without a chosen provider.

## 5. Scheduling and accountability

1. Expand relevant fixed, protected and flexible commitments over a bounded planning horizon.
2. Find free intervals by subtracting occupied intervals; account for rest, travel and user constraints.
3. Place flexible work by priority/deadline/duration and optionally preferred windows; surface conflicts and unscheduled tasks. When duration is unknown, show the task without assuming it fits or assigning a default length.
4. Preview changes, obtain confirmation for substantive movement, apply atomically, increment schedule revisions.
5. Reconcile platform schedules; cancel stale pending actions. Record state transition and update widget.

The first solver can be deterministic and local, not AI. Treat replan and recurring edits as idempotent operations and never double-count completed occurrences.

For reminders, maintain only the next necessary follow-up per occurrence rather than an unbounded alarm queue. Verify occurrence state/revision on delivery; snooze, start, complete, skip or disable must cancel or replace pending work. Respect quiet hours and permission/capability state. User controls reminder cutoff and cadence; no guaranteed minute-level delivery under all OS policies.

## 6. Alarm and hardware design

AlarmManager can use a suitable alarm-clock operation for genuine user alarms when permitted. Obtain and recheck the relevant exact-alarm authorization and handle denial/revocation. Full-screen notifications and foreground services require feature-specific eligibility, permission and current policy checks. Use a visible, bounded active alarm lifecycle with audio/vibration/torch adapters and cleanup. Never force volume beyond user-approved behavior or circumvent DND. Test camera availability/torch errors; default off, prohibit rapid flashing. Follow-up verification is optional and not proof of wakefulness.

Reconcile on app launch and appropriate OS broadcasts for reboot, time/timezone change and permission changes. Android force-stop, powered-off device, unavailable permissions and OEM battery restrictions can prevent scheduled behavior. Explain limitations in the UI. Never use persistent foreground services or wake locks as a blanket workaround.

## 7. Usage, widget and call modules

- **Usage:** Use UsageStatsManager/UsageEvents with user-granted special access; aggregate locally, handle gaps and approximate foreground time, label limitations and avoid reading app content. Restrict polling; do not assume package visibility or background timing guarantees.
- **Widget:** Glance/RemoteViews-backed widget renders a limited snapshot; update on meaningful changes and reconcile stale content. Guard actions using appropriate immutable PendingIntents and validate IDs. Hide sensitive task text when configured. Home screen widgets are not live unrestricted Compose screens.
- **Call assistant:** Start with a separate opt-in feasibility prototype for Android's call-screening role/service. Its role-based callbacks are not a stream of cellular audio. Respect call screening deadline/eligibility, allow priority/repeated calls per user policy, fail open, avoid broad call log/contacts access and avoid changing default dialer unnecessarily. A voice receptionist requires a separate approved, viable telephony implementation and consent/data-flow review. No promise of recording or speaking into cellular calls from ordinary app APIs.

## 8. UI strategy

Use [UI_UX.md](UI_UX.md) for the Today, Plan, Alarm, Focus and More destinations. Share schedule state between Today, Plan and widget snapshots. Begin with a temporary neutral theme and synthetic previews. Model empty, error, denied and unavailable states explicitly. Keep privileged operations outside composition.

## 9. Security and tests

Follow SECURITY.md. Separate privileged APIs behind adapters; narrow components and explicit intents; validate incoming IDs/actions; no logs with personal data. Use Keystore-managed keys and a reviewed sensitive-data storage strategy. No network permission unless needed for an explicitly approved integration.

Test recurrence/date boundaries, conflicts, fixed/protected slots, transitions, notification cancellation/deduplication, score rules when defined, persistence/migrations, permission denial, process recreation, reboot/time changes, alarm cancellation/torch timeout, screen usage aggregation and call fail-open logic. Confirm Android version/launcher/OEM behavior on hardware. Document unavailable checks rather than claiming success.

## 10. Official references for implementation-time verification

- [Schedule alarms](https://developer.android.com/develop/background-work/services/alarms)
- [Exact alarm access changes](https://developer.android.com/about/versions/14/changes/schedule-exact-alarms)
- [Notification runtime permission](https://developer.android.com/develop/ui/views/notifications/notification-permission)
- [UsageStatsManager](https://developer.android.com/reference/android/app/usage/UsageStatsManager)
- [CallScreeningService](https://developer.android.com/reference/android/telecom/CallScreeningService)
- [Sharing audio input](https://developer.android.com/media/platform/sharing-audio-input)
- [Android security best practices](https://developer.android.com/privacy-and-security/security-best-practices)

Recheck the relevant current Android and distribution-policy documentation before implementing privileged features; these links are starting points, not a certification of support on every device.
