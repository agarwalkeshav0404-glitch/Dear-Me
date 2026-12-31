# Dear Me — Fry privacy and security policy

**Status:** Required design and release guardrails, not a statement that all controls exist today. “Fry” is the owner's shorthand for a privacy and security review. Treat the policy as mandatory for all features, regardless of whether the keyword is used.

## 1. Principles

- Offline-first and local-first; no registration, analytics, ad SDKs, background tracking, server dependency or undisclosed network transmission for core features.
- Collect as little as possible, only for an explained user-selected purpose; avoid contacts, precise location, media, message contents and broad phone permissions where alternatives exist.
- Request just-in-time access; user can refuse, revoke or disable it. Other modules must keep working. Never bypass platform permission, battery, accessibility or privacy protections.
- No selling/sharing personal information, covert recording or hidden camera/microphone use. No feature that obstructs disabling permissions, emergency use or uninstalling.
- No external provider (AI, cloud sync, external telephony, crash reporting) without separate explicit approval, data-flow/security review and meaningful opt-in.
- Never promise virus-free or perfectly secure operation. Reduce risk through reviewed source, trusted dependencies, signing and ongoing testing.

## 2. Proposed data inventory and handling

| Data | Minimize / normal location | Control or concern |
| --- | --- | --- |
| Tasks, timetable, goals | App-private local DB; only user-supplied fields | Edit/delete; prevent lock-screen/widget leakage |
| Focus/challenge history | Local aggregates and necessary event history | Configurable retention; no behavioral profiling export |
| Alarms/wake history | Local settings and verification result | Do not retain verification photos or QR images by default |
| Phone use | Local estimated foreground duration by day/app | Avoid raw continuous app events; clear history, disable access |
| Personal messages/letters | App-private local storage | Protect sensitive data; redact notification previews |
| Voice recordings | Optional, only after informed action | Store minimum needed locally; deletion; no background microphone |
| Priority contacts | Prefer minimal selected-contact identifiers or labels | Avoid entire address book copy; remove on disable |
| Call messages | Gated; no collection in baseline | Consent, limited retention, access/deletion and provider review if feasible |
| Diagnostics | Non-sensitive local metadata | No names, phone numbers, task text, audio, app history or tokens in logs |

Draft retention policy: raw verification media not retained by default; usage and call/message histories should have configurable short retention appropriate to user needs. Exact durations and export categories and backup format require owner approval before release. Implement deletion of app-owned data and linked derived records; do not misrepresent deletion of carrier/system records outside app control.

## 3. Permission matrix (feature-gated)

| Feature | Candidate access/API | Requirement / fallback |
| --- | --- | --- |
| Tasks/reminders | POST_NOTIFICATIONS | Ask when enabling reminders; display disabled status and in-app schedule when denied |
| Time-critical wake alarm | Appropriate exact alarm authorization; full-screen intent/FGS only if eligible | Verify current policy, check exact-alarm capability; offer approximate/in-app fallback clearly labeled or ask user to use system alarm |
| Active alarm | Audio/vibration and optional torch via CameraManager | No continuous service; visible bounded alarm, default torch off, safe stop |
| Torch/photo verification | Camera access only if required by implementation | Explain precisely; torch failure must not disable sound; no secret capture |
| Step challenge | Activity recognition / supported sensor authorization as applicable | Optional; provide QR/manual alternative |
| Phone usage | Usage access special setting | Explain estimated app usage only, not content; local summaries and graceful denial |
| Voice message | RECORD_AUDIO for optional user-initiated recording | No always-on microphone, visible recording state, cancel/delete |
| Call screening | User-selected call-screening role | Only approved subset; fail open if unavailable; immediate disable |
| Priority contacts | Selected-contact picker preferred; broader contacts access only if independently justified | Minimal selection; no automatic address book ingestion |
| App limitations | Gated policy/permission assessment | No default AccessibilityService, device-admin, VPN or overlay escalation |
| Network/cloud | None for core | Do not add INTERNET or external data processing by default; approved integration only |

Manifest uses minimum capabilities actually required by implemented features. A permission listed here is not authorization to add it. Verify Android behavior/version and relevant distribution policies at implementation time; preserve accessibility and emergency controls.

## 4. Storage and application security

- Use app-private storage and Android sandboxing; determine threat model before storing sensitive information. Room is not encrypted by default. Use reviewed authenticated encryption for sensitive fields/files or database as appropriate, with keys protected via Android Keystore; never hardcode keys or devise custom cryptography.
- Preserve `android:allowBackup="false"` and all exclusions in `data_extraction_rules.xml` (cloud backup and device transfer) and `backup_rules.xml` (legacy). Manual backup must never relax these controls. Protect data in transit (TLS) only if a network feature is approved.
- Optional biometric/app lock is a proposal, not a substitute for encryption or secure storage. Handle key invalidation/recovery and deletion clearly; avoid claiming security on compromised devices.
- Minimize exported activities, services, receivers and providers. Where Android requires exposure, apply appropriate platform binding permissions, explicit intents and input validation. Use safe PendingIntent mutability/identity, validate occurrence IDs and reject stale actions.
- Avoid cleartext transport for any approved network feature, WebView exposure, unchecked deserialization and unnecessary dynamic loading.
- No personal data in logs, exceptions, notifications on lock screen by default or preview screenshots. Support redacted widget/task previews and optional user choice to reveal content. Treat imported files, caller transcripts and future AI output as untrusted.
- Provide a privacy/settings page explaining access, reason, current status, how to revoke it, what is stored, and how to clear/export approved data. Exports require explicit action and clear destination/sensitivity warning.

### Manual backup, restore and selective export

- Require a deliberate user action and a user-chosen file. Explain scope, destination and sensitivity before writing. Export only selected categories, including checks for private fields in linked records. Avoid broad storage access.
- Require password-protected encryption for backups. Review password-based key derivation and authenticated encryption before implementation. Never include device keys, retain passwords or log file contents. Avoid plaintext temporary copies.
- Treat restore files as untrusted. Authenticate and validate size, schema, references and challenge history before applying changes. Preview conflicts and require confirmation. Wrong passwords, damage, cancellation or interrupted writes must leave local records intact.
- Explain that deleting local data cannot erase independent copies. Keep challenge deletion available despite progress locks. Redact all six widgets by default and clear stale previews on deletion or access loss.
- Optional accounts and cloud synchronization are future work. No provider is selected. This plan authorizes no network access, services, new permissions or dependencies.

## 5. Alarm and wellbeing safety

Never promise guaranteed wakefulness or alarm delivery. Sound, vibration and flashlight must stop on dismissal, timeout, exception or cancellation. Default flashlight off; prefer steady illumination; never rapid strobing, no flashing without explicit opt-in and safety review. Provide accessible manual dismissal and warnings for photosensitivity and discomfort. Keep focus controls revocable and never interfere with emergency communications. Respect notification, DND and battery settings; explain degraded behavior rather than circumventing them. Screen time estimates must not be treated as definitive evidence of laziness or health status.

## 6. Smart Call Assistant boundary

Android's ordinary call-screening role supports screening decisions, not general two-way cellular call audio access. The full voice receptionist is a research goal, not an approved implementation.

- Start, if approved, with minimal native screening during focus; allow calls through if policy/permission is uncertain, including priority/repeat callers as configured. Never depend on AI to determine that a call is safe to ignore.
- Do not intercept audio, secretly record, transcribe or upload calls; do not acquire default dialer role or call logs just to bypass restrictions.
- A future viable provider requires a separate assessment: actual call routing and permissions, caller disclosure and required consent, applicable recording/privacy laws, provider retention and training practices, data location/deletion, encryption, cost, access controls, emergency/failure path and explicit owner approval. Use synthetic data or consenting test callers.
- Separate what was actually said from generated summaries; label uncertainty. Let users inspect/delete permissible recordings and messages. Do not auto-execute instructions embedded in caller messages or create tasks without confirmation.

## 7. Development supply-chain and Git hygiene

- Prefer official Android/Jetpack libraries and maintained dependencies from vetted repositories. Review licenses, versions, release notes and transitive dependencies; pin compatible versions and consider Gradle dependency verification/checksums and dependency locking.
- Never run unknown scripts, install random APKs/plugins, commit generated executables unnecessarily or pipe arbitrary downloaded code into a shell. Review Codex edits including manifest, build logic, network calls and permission requests.
- Exclude build outputs/caches, local.properties, signing keys/keystores, credential properties, .env files, tokens and personal test data from Git. Check staged diff before committing; use synthetic test fixtures.
- Keep Gradle wrapper and source provenance reviewable. Scan known dependencies/secrets using approved tools; avoid transmitting repo content to unapproved scanners.
- Sign release builds with the owner's securely managed key, never share it with an assistant/commit it. Install development APKs from trusted builds. USB debugging only on trusted computers; revoke/disconnect when no longer needed.
- Never push, publish or rewrite history without owner authorization. If a secret is exposed, revoke/rotate it first, assess impact and coordinate remediation; removing the file from latest commit alone is insufficient.

## 8. Fry review checklist

Before approving a change:

- [ ] What new permission, data collection, retention or sharing does it introduce? Is a narrower design possible?
- [ ] Is it opt-in where appropriate, explained, revocable and functional when denied?
- [ ] Can information leak through backups, logs, exports, widgets, lock-screen notifications or Android components?
- [ ] Does it add a dependency, build script, third-party service or network call? Is provenance verified and owner approval obtained?
- [ ] Are audio/camera/torch, background tasks and call behavior visible, bounded and safe?
- [ ] Does failure leave the user in control and emergency communications available?
- [ ] Are tests using synthetic data, and are actual security checks/results documented?
- [ ] Are implementation claims accurate and remaining risks disclosed?

Release gates: manifest/data-flow audit, dependency and secret review, permissions denied/revoked tests, backup/delete verification, exported-component review, physical-device alarm/usage behavior, signed-build verification, and review of distribution policies. Repeat for each new sensitive module.

## 9. Security incident reporting and limitations

Report suspected vulnerabilities privately to the repository owner; do not post personal data or secrets publicly. No specific security contact has been approved yet. The owner should establish a private reporting channel before public release.

If suspicious behavior occurs, disable the affected feature/permission, stop using an untrusted build, review changes and dependencies, rotate exposed credentials if relevant, and notify the owner. Keep a minimal incident record without spreading sensitive data.

Official implementation references: [Android security best practices](https://developer.android.com/privacy-and-security/security-best-practices), [Android Keystore](https://developer.android.com/privacy-and-security/keystore), [Android backup](https://developer.android.com/identity/data/autobackup), [call screening](https://developer.android.com/reference/android/telecom/CallScreeningService), [alarm scheduling](https://developer.android.com/develop/background-work/services/alarms). Verify current guidance and device-specific behavior before privileged feature development.

The user controls Dear Me; Dear Me must never control the user.
