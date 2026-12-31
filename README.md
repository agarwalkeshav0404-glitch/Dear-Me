# Dear Me

A native Android personal accountability companion that helps you plan your day, actually start your work, adapt when life changes, and stay connected to your goals.

Dear Me is intended to sound personal—not like a motivational speaker—and help users build consistency without sacrificing legitimate rest or personal control.

## Project status

**Early development.** The Android starter app was created and run on a physical phone, and the initial project was pushed to GitHub according to the project conversation. The planned features are not yet implemented. This README describes the product direction, not existing functionality or a finished security guarantee.

## Planned core features

- Recurring tasks and scheduled, deadline-only or unscheduled one-time tasks. Duration is optional throughout. No completion method is required. On Hold gathers paused and unfinished work.
- Weekly college timetables with multiple sessions and breaks per day. Edit one day, a selected week or all future weeks.
- Persistent, configurable follow-up reminders that stop when work starts or the user chooses another action.
- Current-task, daily-schedule, challenge, screen-time, next-alarm and personal-companion widgets.
- Challenges lock duration, commitments and targets at start. Additions preserve history. Users can discontinue or delete data. A compact green heatmap accompanies separate elapsed, completed, partial and streak measures.
- Focus sessions, progress history, reflections and personal goal reminders.
- Built-in alarm clock with optional safe flashlight assistance, vibration, wake-up verification and bedtime support.
- Opt-in screen time and per-app usage estimates, with local insights and configurable limits proposed.
- Smart Call Assistant: desired focus-aware call handling, priority callers and message flow; full spoken call handling remains subject to Android/carrier feasibility and privacy approval.

Phase 2 defines Today, Plan, Alarm, Focus and More. Today opens with a greeting, current task, Start work and daily schedule. Initial layouts use a temporary neutral theme while branding remains open. Advanced AI, app restrictions, desktop sync and social features remain proposals.

Users will be able to create and restore password-protected encrypted backups manually or export selected data. Android automatic backup remains disabled. Core use stays offline-first. Optional accounts and cloud sync are future possibilities with no provider selected.

## Technology

| Component | Baseline / planned |
| --- | --- |
| Platform | Android only initially |
| Language / UI | Kotlin + Jetpack Compose |
| Minimum OS | Android 13 (API 33) |
| Package | com.dearme.app |
| Gradle | Kotlin DSL; verify actual toolchain, compile and target SDK in the checkout |
| Architecture | MVVM and local repositories (proposed) |
| Storage | Room and DataStore (planned) |
| Reminders, alarms and widget | Android platform APIs, WorkManager for deferrable work, Jetpack Glance (planned) |

## Local development

Prerequisites: Git, Android Studio and installed SDK/Gradle components compatible with the existing project. VS Code and Codex can edit the same working tree. Use an Android 13+ emulator/device; physical hardware is recommended for alarm, torch, vibration and usage behavior.

Clone only if you do not already have the local project:

```bash
git clone https://github.com/agarwalkeshav0404-glitch/Dear-Me.git
cd Dear-Me
```

Open the root folder in Android Studio, allow Gradle Sync, select the app and a connected device, and run the app. Enable USB debugging on a trusted computer if testing over USB; disconnect when not needed.

From PowerShell at the repository root:

```powershell
.\gradlew.bat :app:assembleDebug
.\gradlew.bat :app:testDebugUnitTest
.\gradlew.bat :app:lintDebug
# With an authorized compatible device attached, if instrumented tests are ready:
.\gradlew.bat :app:connectedDebugAndroidTest
```

For Linux/macOS use `./gradlew` instead of `.\gradlew.bat` (ensure the wrapper is executable). Actual task availability and toolchain must be confirmed against the checkout. The project does not require a cloud account for core functionality.

## Privacy and safety

Dear Me follows an offline-first, least-privilege design. Sensitive permissions are requested only when needed for enabled features. No advertising trackers, secret recording or automatic sharing of personal information. No claim of perfect security: safeguards must be implemented, reviewed and tested. Alarm delivery, phone usage monitoring and call handling depend on user permissions, OS/device policies and hardware. See [SECURITY.md](SECURITY.md).

## Documentation

- [AGENTS.md](AGENTS.md): instructions for Codex and contributors.
- [REQUIREMENTS.md](REQUIREMENTS.md): confirmed goals, proposals, acceptance criteria and limitations.
- [ARCHITECTURE.md](ARCHITECTURE.md): proposed technical architecture.
- [UI_UX.md](UI_UX.md) covers approved destinations, proposed screen layouts and widgets.
- [ROADMAP.md](ROADMAP.md): milestones and development gates.
- [SECURITY.md](SECURITY.md): Fry privacy and security requirements.

Contribute in small scoped changes and test before sharing; do not upload secrets or personal data. Owner approval is required for new privileged permissions, external integrations and major changes. No license has been selected in this specification; the owner should choose one before inviting public reuse.

**Dear Me should be strict about commitments, understanding about circumstances, and always under the user's control.**
