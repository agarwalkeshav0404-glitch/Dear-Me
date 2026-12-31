# Dear Me — Development roadmap

**Planning baseline:** 1 January 2027. Phase 2 requirements are approved. Implementation and device checks remain separate milestones. No release date is committed.

## Working method

Use VS Code + Codex to edit the existing Android project, Android Studio to build/debug, a physical Android 15 phone to validate hardware behavior and GitHub for version control. Use an emulator/API 33 device for minimum-version coverage when available. Review implementation with the owner before each major UI/architecture/permission change. Do not push or commit without owner instruction.

Each phase ends with demonstrable acceptance criteria, appropriate automated tests and a Fry review. Keep changes small and independently testable. Unimplemented ideas remain documented, not silently dropped.

## Phase 0 — Environment (reported complete)

- [x] Install Android Studio, SDK/tools and VS Code.
- [x] Enable physical phone debugging and test starter app.
- [x] Create Dear Me native Android project; select minSdk 33.
- [x] Initialize Git, connect GitHub main branch and push initial commit.
- [x] Install/sign into Codex and request read-only inspection.

**Gate:** Initial “Hello Android” app ran on phone per conversation. Verify actual SDK/dependencies and Git status locally before changes. No feature implementation is claimed.

## Phase 1 — Foundation (current)

- [ ] Review the seven root Markdown documents with the owner.
- [ ] Inspect actual `:app` structure, Gradle versions, application ID, min/target/compile SDK and current tests read-only.
- [ ] Confirm project conventions, privacy baseline, first milestones and architecture with owner.
- [ ] Establish baseline build/test/lint results and record any blockers.

**Gate:** Owner approves documentation; project builds without unintended config changes; no broad permissions, remote services or feature code introduced at this stage.

## Phase 2 — UI/UX and navigation

- [x] Document approved destinations and screen responsibilities in [UI_UX.md](UI_UX.md).
- [ ] Review Today in a temporary neutral theme. Defer logo, typography and overall palette.
- [ ] Design task editor, timetable, alarm, focus, challenge, personal purpose, digital wellbeing, insights/privacy screens; call settings later.
- [ ] Build Today, Plan, Alarm, Focus and More navigation with a synthetic Today preview. Label unfinished destinations clearly.

**Gate:** Owner signs off on actual screen designs; no generic dashboard treated as approved. Core screens are reachable and accessible.

## Phase 3 — Task management and schedules

- [ ] Introduce minimal persistence (Room and DataStore when needed), models and repositories.
- [ ] Support scheduled, deadline-only and unscheduled one-time tasks, daily/weekly/custom recurrence, On Hold and occurrence history. Require neither duration nor a completion method.
- [ ] Repeat weekly sessions and breaks. Support day, selected-week and all-future-weeks changes with conflict previews and fixed/flexible/protected commitments.
- [ ] Build unified day/week view with user-controlled task actions.

**Gate:** Create daily and dated tasks, edit just one occurrence, restart and verify persistence; split and continuous college schedules render correctly and conflicts are visible. Unit-test recurrence, DST/timezone, conflicts and migrations. Test all three scopes across week boundaries, resume unfinished work without duplicates and save every task type without duration.

## Phase 4 — Built-in smart alarm

- [ ] Implement independent one-time/recurring alarms, sound, vibration, snooze and dismiss.
- [ ] Provide permission education and diagnostics; test genuine alarm-clock delivery on locked screen.
- [ ] Add optional safe torch assistance with default off, bounded steady illumination, cleanup and override; consider slow pulses only after safety review (no rapid flashing).
- [ ] Add opt-in wake verification/follow-up and wake-up history, then bedtime and recovery integration.

**Gate:** Test on physical device with screen locked, permission refusal/revocation, camera busy, battery settings, reboot/clock changes and dismissal; sound/vibration/torch shut off on stop/error/timeout. Never claim guaranteed wakefulness.

## Phase 5 — Accountability and adaptable scheduling

- [ ] Implement task notifications with start/snooze/reschedule/skip/stop, next-follow-up scheduling and cancellation on state change.
- [ ] Build context-aware local personal messages and My Why; include tone/quiet-hour/reminder controls.
- [ ] Implement deterministic free-slot solver using fixed/protected time, priority and duration, with preview of proposed changes.
- [ ] Add recovery after late wake-ups or class changes and optional minimum commitment.

**Gate:** Test reminder sequences, no duplicate after reschedule/restart, stop on start/complete/skip, quiet hours and denial; 3h class + 2h interval + 3h class case and 5h continuous case both work without conflicting with protected time. UI shows impossible deadlines rather than overbooking.

## Phase 6 — Digital wellbeing

- [ ] Implement explicit usage-access opt-in, local daily/per-app summaries and weekly trends.
- [ ] Add user-defined productive/distracting classifications and compare usage against scheduled/focus periods.
- [ ] Evaluate optional app-limit warnings and digital discipline challenges.
- [ ] Research near-real-time detection/app restriction separately; do not add AccessibilityService or other invasive access by default.

**Gate:** Usage access denied or revoked leaves other features usable; estimates and gaps are clearly labeled; collection and retention reviewed; no app contents or usage histories leave device.

## Phase 7 — Focus and challenges

- [ ] Implement focus sessions (can be delivered earlier to support phase 5), pause/resume and tracked duration.
- [ ] Add custom-duration challenges (including 30 and 101 days), linked tasks, progress and rest/exception rules.
- [ ] Lock duration, existing commitments and targets on start. Test prospective additions, discontinuation and deletion.
- [ ] Verify the compact GitHub-style green heatmap in both themes. Test elapsed days, completed days, partial completion and streaks independently. Review exception and scoring rules.

**Gate:** Session timing reconciles across process recreation; a challenge counts correct dates and does not incorrectly penalize approved legitimate exceptions. No shame-based notifications.

## Phase 8 — Widget and insights

- [ ] Add current-task, daily-schedule, challenge, screen-time, next-alarm and personal-companion widgets.
- [ ] Update widget on state changes, configure privacy visibility and handle launcher constraints.
- [ ] Build separate usage/progress/working-hours/history insights, not a stats-heavy default home.
- [ ] Evaluate weekly reflection, personal voice messages and Future Me letters.

**Gate:** Widget actions update the authoritative task state, survive normal app recreation and avoid stale/private content disclosure. Progress matches underlying task/session records.

## Phase 9 — Smart Call Assistant feasibility and approved subset

- [ ] Research current Android call-screening role, device/carrier restrictions and distribution policies.
- [ ] Prototype only approved native call-screening/focus integration, allowlisted contacts, repeat-call policy, explicit opt-in, immediate disable and fail-open defaults.
- [ ] Evaluate whether an actual spoken greeting and caller voice-message experience are feasible through permitted integration. Separate proposal must cover processor, costs, consent, data transfer, retention, security and fallback.
- [ ] Do not implement voice interception, recording/transcription or cloud telephony without approval; do not promise AI urgency classification as reliable.

**Gate:** User can disable screening; normal calls remain available when uncertain or unsupported. Real-call tests use consenting participants and synthetic data. Full receptionist is gated, not a release blocker for the baseline app.

## Phase 10 — Release hardening

- [ ] Implement manual password-protected encrypted backup/restore and selective export after format and privacy review. Test offline round trips, selection boundaries, wrong passwords, corrupt files and interrupted restores. Verify existing automatic backup and transfer exclusions remain intact.

- [ ] Test API 33, Android 15 owner device and newer supported versions; cover alarm/notification permissions, battery modes, widget launchers and call-policy failures.
- [ ] Run build, unit tests, lint, instrumentation, migration and accessibility checks.
- [ ] Perform dependency/secret/manifest review, permission/data-flow audit, backup/export and delete verification. Validate signed release artifact and distribution requirements.
- [ ] Prepare honest README/privacy disclosure, install and recovery instructions and known limitations.
- [ ] Obtain owner approval before release or publishing.

**Gate:** Core tasks, reminders, alarms, schedules, focus, challenges, screen-time summaries and widget are usable; known limitations are documented. Optional features have independent approval and testing.

## Post-baseline backlog (proposals)

Optional account creation and cloud sync have no selected provider. AI companion and conversational replanning, calendar integration, timetable image/PDF import, desktop sync/widget, accountability partner, advanced app restrictions, external telephony and automated voice summaries. Prioritize based on usefulness, privacy, feasibility and maintenance cost; do not add networking until approved.

## Suggested first implementation task

Verify the baseline, then review a Today mockup with current-task and empty states. After approval, build only the navigation shell and Today with local sample state. Check Back, rotation, large text, screen reader labels and both themes. Defer persistence, permissions and platform services.
