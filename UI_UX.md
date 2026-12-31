# Dear Me — Phase 2 screen designs

The five destinations, content and product rules below are approved requirements. Layouts, sample wording and interaction details are proposals for screen-by-screen review. These screens and widgets are planned. See [REQUIREMENTS.md](REQUIREMENTS.md) and [SECURITY.md](SECURITY.md).

## Navigation and presentation

Propose a persistent bottom bar in this order. Keep labels visible and indicate selection with more than colour. Return from an editor to the same date and list position.

| Destination | Main content |
| --- | --- |
| Today | Greeting, current task, Start work, daily schedule |
| Plan | Daily and weekly schedules, recurring routines, tasks, On Hold |
| Alarm | Upcoming alarms and alarm settings |
| Focus | Start or return to a focus session |
| More | Personal tools, history, settings and privacy |

Use a temporary neutral light and dark theme. Visual identity, logo, typography and overall colour palette remain undecided. The challenge heatmap has its own approved green scale. Support large text, readable contrast, generous touch targets and descriptive screen reader labels. Show unavailable features honestly. Use only synthetic preview data.

## Onboarding

Explain offline use and personal control first. Offer an optional preferred name and a way to skip directly to Today. Offer timetable setup through Plan. No account wall or permission prompts on arrival. Explain each permission when the user enables its feature.

## Today

Lead with a short greeting using the preferred name only when supplied. Give the current task and Start work the most space. Follow with the day's timeline, including classes, breaks and protected time. Keep charts in dedicated views.

| Sample state | Main content | Action |
| --- | --- | --- |
| Scheduled work | Review lecture notes · 10:00 | Start work |
| Paused work | Review lecture notes · Paused | Resume |
| Protected break | Lunch until 13:00 | View next task |
| Empty day | Nothing scheduled today | Open Plan |

Starting records a check-in. Completion remains separate. Omit missing duration instead of showing zero.

## Plan

### Daily and weekly schedules

Show a date selector and Day/Week switch above the schedule. A repeating week can contain several college sessions and named breaks each day. Example Monday has lectures at 09:00–11:00 and 12:00–14:00 with a protected lunch between them. Distinguish protected breaks from free time.

When editing, offer **This day**, **Selected week** and **All future weeks**. Preview exact affected dates or the first effective week, show conflicts and allow cancellation. Preserve earlier history. Never silently move fixed or protected blocks.

### Routines, tasks and On Hold

List recurring routines separately from individual occurrences. Keep unscheduled tasks reachable without a date filter. Give **On Hold** its own section for paused and unfinished tasks. Show prior progress and offer resume or reschedule without creating a second copy.

### Create or edit task

Start with title and recurrence. For one-time work offer scheduled date/time, deadline only or unscheduled. Reveal relevant date fields as needed. Offer optional duration, priority and fixed/flexible classification. Allow saving without a duration in every flow, including routines and rescheduling. Never require choosing a completion method. Show conflicts beside the affected fields.

## Alarm and alarm settings

List next alarm, repeat days and enabled state. Open a dedicated editor for time, one-time or recurring days, sound, vibration, snooze and optional wake checks. Keep flashlight off by default with bounded steady illumination. Explain missing access and delivery limitations before enabling. Keep snooze, dismiss and emergency stop accessible while ringing.

## Focus session

Show the linked task if present, timed or open-ended mode and Start. During work show elapsed time, pause/resume and End session. Offer partial progress or completion separately. Ending the timer alone never marks the task complete. Compare planned and actual time only when an estimate exists.

## More

| Group | Destinations |
| --- | --- |
| Progress | Challenges, Digital wellbeing, Progress history |
| Personal | My Why, Dear Future Me, Reflections |
| Tools | Smart Call Assistant, Widgets |
| Preferences | Settings, Privacy Centre |

Keep personal writing private in list previews. Progress history can show task and session records by date. Mark Smart Call Assistant as feasibility-gated. Do not offer active spoken call handling or imply screening can answer and converse with callers.

### Challenges

Before Start, review duration, commitments and targets and explain the lock. After Start, display those terms read-only. Allow new commitments with a visible effective date that leaves past days unchanged. Keep Discontinue and Delete data available as separate actions.

Show a compact GitHub-style activity grid with one cell per day and a green palette tuned for light and dark modes. Propose neutral for no activity, lighter green for partial and deeper green for complete. Distinguish future and exception days with symbols. Include a legend and date/status labels accessible without colour.

Show elapsed days, completed days, partial completion and streaks separately. For example, five elapsed days can include three completed days, one partial day and one missed day. Do not infer a streak from those totals. Review streak and exception rules before implementation.

### Digital wellbeing

Explain usage access and offer opt-in. Show estimated daily totals, per-app times, weekly history and coverage gaps. Distinguish missing access from zero usage. Allow app classification and access management. Keep planning available after refusal or revocation.

### Privacy Centre

List each feature's access, purpose, status, stored data and revocation or deletion controls. Separate the following actions.

- **Back up** — choose a file, set and confirm a password and explain the need to keep it for encrypted restore.
- **Restore** — choose a backup, enter its password, validate it and preview changes before confirmation. Leave current data intact on error or cancellation.
- **Selective export** — choose data categories, review included content and destination, then confirm. Warn that independent copies survive local deletion.

Keep Android automatic backup disabled. No sign-in or cloud sync setup is planned for this phase.

## Widget previews and configuration

Offer privacy-safe previews in More → Widgets. Hide sensitive details by default. Show unavailable or stale data explicitly and open the relevant screen for recovery.

| Widget | Proposed content and action when enabled |
| --- | --- |
| Current task | Current work and quick start or resume |
| Daily schedule | Upcoming blocks and link to Plan |
| Challenge | Selected challenge progress and link to its grid |
| Screen time | Estimated usage or access unavailable |
| Next alarm | Next enabled alarm or no alarm set |
| Personal companion | Brief local message and link to Today |
