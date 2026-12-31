# Dear Me — Product requirements

**Baseline:** Phase 2 requirements approved · 1 January 2027

## 1. Purpose and status

Dear Me helps users keep promises to themselves by turning schedules into action. It must adapt to college, employment, breaks and irregular responsibilities instead of demanding a rigid daily routine. It is personal, persistent but controllable, and private by design.

**Status legend:** **C** = confirmed product goal; **P** = proposed behavior/default or future enhancement, not approved as a final design; **G** = desired capability subject to feasibility, permissions, policy and privacy review. No feature below is claimed implemented. Initial Android starter application ran on the owner's Android 15 phone.

**Platform decisions:** Android only initially, native Kotlin + Jetpack Compose, minSdk 33, app ID `com.dearme.app`. Offline-first and no automatic cloud upload. Previous compile/target SDK 37 report must be verified in local Gradle files.

## 2. Core functional requirements

### TASK — Tasks and scheduling (C)

- TASK-01: Create, view, edit, complete and delete daily, weekly/custom recurring and one-time tasks. One-time tasks may be scheduled, deadline-only or unscheduled.
- TASK-02: Support planned start, deadline, priority and fixed/flexible classification. Task duration is optional in every flow. Never require a completion-method selection.
- TASK-03: Show today's activities and upcoming dates in a unified schedule; prevent accidental overlaps and clearly indicate conflicts.
- TASK-04: Track per-occurrence status: scheduled, due, in progress, paused, completed, skipped, overdue or rescheduled; recurring series and individual exceptions remain distinct.
- TASK-05: Allow start, pause, resume, finish, snooze, reschedule, skip (optional reason), edit one recurrence or edit future recurrences. Preserve appropriate history without counting a rescheduled occurrence twice.
- TASK-06 (P): Categories, notes, subtasks, search, filters, weekly time targets and an unscheduled inbox.
- TASK-07: Provide a dedicated On Hold section for paused and unfinished work. Resume or reschedule the same occurrence without losing progress.

**Acceptance:** Create a daily 7 AM task and a separate task for a particular date at 11 AM; both appear correctly on the relevant dates, persist after restart and allow independent completion; editing the single dated entry does not alter the daily series.

### PLAN — Adaptive timetable (C)

- PLAN-01: Repeat a weekly timetable with multiple college sessions and explicit breaks per day. Support weekday differences, exams, travel, holidays and canceled/extra lectures.
- PLAN-02: Classify commitments as fixed, flexible or protected (sleep/meal/rest/travel). Respect availability, task duration, priority, due dates, user constraints and locked events.
- PLAN-03: Detect free intervals, suggest suitable personal tasks and adjust when a class ends late or is canceled. Account for location/equipment requirements only if provided voluntarily; no automatic location tracking.
- PLAN-04: Rescue a disrupted day by proposing remaining realistic work and distinguishing legitimate unavailability from delay. No scheduling over protected rest or missing a deadline silently; show unresolved tasks.
- PLAN-05 (P): Day presets (college, holiday, exam, recovery), energy preference, weekly targets, minimum commitment and timetable image/PDF import with review.
- PLAN-06: Apply a change to a particular day, the selected week or all future weeks. Show affected dates before saving. Preserve prior history and unrelated blocks.

**Acceptance:** If lectures occupy 09:00–12:00 and 14:00–17:00, 12:00–14:00 is a potential opening after meal/rest preferences are applied. On a continuous 09:00–14:00 day no personal task may be inserted inside that block. Extending a class cannot silently move an exam or sleep; request confirmation for material changes.

### REM — Accountability reminders (C)

- REM-01: Notify at a task's scheduled time; follow up at a configurable cadence until start, completion, snooze, reschedule, skip or explicit stop according to that action.
- REM-02: Notification actions allow quick start, snooze or open task. Snooze suspends follow-ups until its end; start/complete/skip/stop cancel obsolete follow-ups.
- REM-03: Personal messages reflect the task, stated purpose, available time and known context. Avoid interrupting fixed commitments, quiet hours and protected rest unless specifically authorized (e.g. wake alarms).
- REM-04: Provide quiet hours, intensity controls, emergency stop, permission status and understandable degraded behavior. Respect device settings.
- REM-05 (P): Strict mode with user-selected follow-up intervals, bounded escalation and varied messages. No harassment, forced compliance or guilt.

**Acceptance:** A scheduled occurrence receives a reminder, then a follow-up if not started; pressing Start reliably changes state and cancels later reminders for that occurrence. No duplicate reminder after rescheduling/reboot reconciliation.

### FOCUS — Focus sessions (C)

- FOCUS-01: Start a timed or open-ended work session from a task, notification or widget; pause, resume, end and record actual tracked time. Support planned vs actual comparison.
- FOCUS-02: Clearly distinguish checking in, partial completion and declaring completion. Track elapsed time across screen lock and process recreation where feasible.
- FOCUS-03 (P): Configurable break timer, quick emergency focus session, session notes and interruption reasons.

### CHAL — Discipline challenges (C)

- CHAL-01: Create 30-day, 101-day or arbitrary positive custom-duration challenges; link recurring tasks or habits and personal reasons.
- CHAL-02: Show a compact GitHub-style green activity heatmap in light and dark modes. Report elapsed challenge days, completed days, partial completion and streaks separately. Include end date and review.
- CHAL-03: Allow planned rest, exams, emergencies or legitimate exceptions without equating them to procrastination. Show how exceptions affect progress.
- CHAL-04 (P): Suggested 7/75-day presets, weekly goals, minimum commitments, comeback mode and an optional transparent consistency score (formula not decided).
- CHAL-05: Starting locks duration, existing commitments and targets. New commitments apply prospectively and cannot rewrite past progress. Users can discontinue a challenge and delete its data.

**Acceptance:** Add a commitment mid-challenge and verify earlier cells and counts stay unchanged. Reject edits to locked terms, including through linked tasks. Verify discontinuation and deletion independently.

### VOICE — Personal companion and language (C)

- VOICE-01: Capture the user's preferred name (optional), goals, why they matter and communication preferences. Ask when information is absent; do not invent personal facts.
- VOICE-02: Messages are natural, concise, context-aware, warm but firm when requested. No generic motivational-speaker quotes, shame, excessive cheerleading or disrespect.
- VOICE-03: Remind users of their own stated purpose when they delay; acknowledge busyness and real achievements. Offer small starts and recovery after a difficult day.
- VOICE-04 (P): Friendly/strict/mentor/logical tone presets; morning briefing, evening check-in, nightly reflection, “Dear Future Me” letters and optional recordings of the user's own voice. Start with local templates; AI coaching is gated.

Examples (fictional):
- “Hey, you've got 30 minutes before class. Want to finish that assignment?”
- “You wanted to get better at coding. Can we start with ten minutes?”
- “You've had a long day. Let's move the optional task to tomorrow.”
- “You've been on Instagram for a while. Your project is scheduled now—ready to start?”

### WIDGET — Android home screen widget (C)

- WIDGET-01: Provide native home-screen widget showing relevant current/upcoming tasks and a quick way to start or open them.
- WIDGET-02: Keep the widget synchronized with task changes, show meaningful empty/unavailable states, and avoid revealing personal content unnecessarily.
- WIDGET-03 (P): Multiple sizes, quick focus and configurable visibility. Refresh accuracy is subject to launcher/OS limits.
- WIDGET-04: Support current-task, daily-schedule, challenge, screen-time, next-alarm and personal-companion widgets.

### ALARM — Built-in clock and wake-up support (C)

- ALARM-01: Dear Me owns its alarm UI and scheduling; multiple daily, one-time or custom-day alarms with snooze/dismiss, sound, vibration and safe optional flashlight assistance.
- ALARM-02: Make flashlight controllable, default off; steady light preferred, no rapid strobing. If slow on/off assistance is evaluated, require explicit opt-in, safety review and bounded duration. Stop all outputs on dismissal, error or timeout; offer an always-available emergency stop.
- ALARM-03: Support wake verification and follow-up check as selectable behaviors; do not guarantee wakefulness. Possible verification methods (P): steps, QR code away from bed, simple math, typing, photo. Minimize permissions and data retention; always offer accessible manual override.
- ALARM-04: Wake-up history, scheduled wake time integration, bedtime reminder and schedule recovery if the user wakes late. Protect sleep and legitimate rest.
- ALARM-05 (P): Gradual volume, configurable snooze count, custom sound, flexible wake times around timetable, selectable follow-up interval.

**Acceptance:** User sets a one-off 6 AM wake alarm; the device alerts when supported, including locked-screen tests. Opted-in flashlight is bounded and turns off when stopped. Denied exact-alarm access, unavailable torch, camera in use or DND settings produce honest, usable fallback behavior.

### USAGE — Digital wellbeing (C)

- USAGE-01: With opt-in Android usage access, show estimated total daily phone usage and estimated per-app time.
- USAGE-02: Present daily/weekly histories, meaningful time boundaries, and an explanation of coverage/gaps; usage access refusal or revocation must not break scheduling.
- USAGE-03: Compare relevant phone usage with task/focus intervals without treating all phone use as unproductive. Let the user label work, education, necessary and distracting apps.
- USAGE-04 (P): App open counts where reliable, daily/app limits, trends, gentle limit warnings, screen time challenges and bedtime reminders.
- USAGE-05 (G): Near-real-time distraction detection and optional app restrictions are a later feasibility study. No continuous invasive surveillance or accessibility abuse.

### CALL — Smart Call Assistant (C goal, G implementation)

- CALL-01: Provide an opt-in focus-aware call assistant. Desired experience: while busy, tell the caller that the user cannot take the call, invite a message, and show important information at the appropriate time.
- CALL-02: Proposed first step: supported call screening, priority contact allowlist, repeat-call policy and missed-call/callback workflow; leave calls alone if disabled, unavailable or uncertain. Configure explicit overrides.
- CALL-03 (G): Full greeting playback to cellular caller, two-way conversation, message recording/transcription and summarization are desired but **not confirmed feasible via ordinary Android APIs**. Investigate permitted carrier/telephony options separately; no default dialer change, external provider or sensitive data transfer without approval.
- CALL-04: If an approved message workflow exists, disclose automation/recording before collection, obtain required consent, minimize retention, restrict access, allow deletion and preserve original/summary distinction.
- CALL-05: Never rely solely on an AI urgency score; provide user-defined exceptions, fail-open behavior and immediate manual disable. Not an emergency service.
- CALL-06 (P): Custom greeting, callback reminder, missed-call inbox, suggested task (confirm first), user-defined follow-up behavior.

Example greeting: “Hey, I'm busy right now. If it's important, please leave a message and I'll get back to you.”

### DATA — User-controlled portability (C)

- DATA-01: Provide manual password-protected encrypted backup and restore, independent of Android automatic backup. A failed or canceled restore must leave existing data intact.
- DATA-02: Allow selective export. Preview the selection and destination and exclude unselected data.
- DATA-03 (future): Optional account creation and cloud synchronization have no selected provider. Core functions remain offline-first and account-free.

## 3. Insights and interface

- C: Show personal progress, task history, actual working time, challenge progress and phone use in useful dedicated views.
- C: No statistics-heavy conventional dashboard as the default home screen; the owner rejected that concept.
- C: Use Today, Plan, Alarm, Focus and More as defined in [UI_UX.md](UI_UX.md). Start with a temporary neutral theme. Detailed layouts and branding remain open.
- P: Daily reflections, weekly summaries, procrastination patterns, comeback suggestions, personal voice reminders, future-self letters.
- G/P: AI companion, conversational scheduling, calendar sync, desktop widget/sync, accountability partners and timetable scanning are future ideas. No automatic data sharing; approval and feasibility required.

## 4. Non-functional requirements

- **Privacy/security (C):** Fry principles apply everywhere; follow SECURITY.md. Local-first; explicit opt-in permissions and no undisclosed upload, trackers, ads or recording.
- **Reliability (C):** Persist important state; restore/reconcile after normal restart/reboot, time changes and permission changes when OS permits. Handle duplicates, crashes, force-stop limitations, lock screen and unavailable hardware.
- **Battery (C):** Bound alarm/torch work, avoid continuous polling and unnecessary wakeups. Timeliness depends on device policies.
- **Accessibility (C):** Readable, usable screens; accessible controls, reduced interruption options and manual verification overrides. No rapid flashing.
- **User control (C):** Disable modules, revoke access, delete personal data, override reminders and use core features without optional permissions.
- **Offline availability (C):** Tasks, alarms, local scheduling, templates, challenges and local usage summaries do not require a network or account.
- **Release (P):** Signed APK, testing, security review and Android distribution-policy evaluation before public release.

## 5. Open decisions

Approve actual UI screen designs; repeat-reminder cadence and cutoff; challenge scoring, partial-day, streak and exception rules; conflict-resolution UX; safe flashlight behavior; retention periods; database encryption model; backup format, export categories and restore conflict handling; dependency versions; exact compile/target SDK; policy eligibility for alarms/foreground services/call screening; future AI/telephony provider feasibility. No advanced permissions or cloud services are pre-authorized.
