# BLT Tactical: Omni-Guardian

**A high-end command center monitoring suite for parental oversight and device management.**

## Architecture Overview

```
BLT Tactical (Single App, Vertical Arrangement)
├── Entry & Identity (Main Gateway)
│   ├── [Parent Command] Button
│   └── [Child Unit] Button
│
├── Parent Command Center
│   ├── Child Manager (Code Generator)
│   ├── Live Monitor (Grid View + WebView Streaming)
│   └── Remote Settings (Stealth Mode, Device Admin)
│
└── Child Unit (Invisible Slave)
    ├── Verification & Pairing (Code Entry)
    └── Ghost Background Service (Silent Operation)
```

## Features

### Parent Side
- **Child Manager**: Generate unique 6-digit codes (BLT-XXXX) for child pairing
- **Live Monitor**: Grid view of connected children with full-screen camera streaming
- **Remote Controls**: Two-way audio, camera switching, flashlight control
- **Remote Settings**: Toggle stealth mode, enable device admin lock, battery optimization

### Child Side
- **Verification**: Enter 6-digit code to pair with parent device
- **Ghost Service**: Runs silently in background after pairing
- **Invisible Operation**: App icon hidden, transparent to user
- **Emergency Wake**: Responds to parent commands

## Project Structure

```
blt-tactical/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/blt/tactical/
│   │   │   │   ├── MainActivity.java
│   │   │   │   ├── ParentDashboardActivity.java
│   │   │   │   ├── ChildVerificationActivity.java
│   │   │   │   ├── LiveMonitorActivity.java
│   │   │   │   ├── RemoteSettingsActivity.java
│   │   │   │   ├── services/
│   │   │   │   │   ├── GhostService.java
│   │   │   │   │   ├── CameraStreamService.java
│   │   │   │   │   └── FirebaseListenerService.java
│   │   │   │   ├── firebase/
│   │   │   │   │   ├── FirebaseManager.java
│   │   │   │   │   ├── CodeGenerator.java
│   │   │   │   │   └── ChildDataManager.java
│   │   │   │   ├── utils/
│   │   │   │   │   ├── Constants.java
│   │   │   │   │   ├── EncryptionUtils.java
│   │   │   │   │   ├── DeviceAdminReceiver.java
│   │   │   │   │   └── PermissionManager.java
│   │   │   │   └── adapters/
│   │   │   │       ├── ChildListAdapter.java
│   │   │   │       └── GridChildAdapter.java
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── activity_parent_dashboard.xml
│   │   │   │   │   ├── activity_child_verification.xml
│   │   │   │   │   ├── activity_live_monitor.xml
│   │   │   │   │   ├── activity_remote_settings.xml
│   │   │   │   │   └── fragment_ghost_service.xml
│   │   │   │   ├── drawable/
│   │   │   │   ├── values/
│   │   │   │   └── color/
│   │   │   └── AndroidManifest.xml
│   │   └── google-services.json
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle
├── settings.gradle
├── firebase-config.json
└── documentation/
    ├── ARCHITECTURE.md
    ├── FIREBASE_SETUP.md
    ├── SETUP_GUIDE.md
    └── API_REFERENCE.md
```

## Quick Start

1. **Clone Repository**
   ```bash
   git clone https://github.com/bonfilsradiance-glitch/blt-tactical.git
   cd blt-tactical
   ```

2. **Setup Firebase**
   - Create Firebase project at console.firebase.google.com
   - Download `google-services.json`
   - Place in `app/` directory

3. **Build & Run**
   ```bash
   ./gradlew build
   ./gradlew installDebug
   ```

4. **First Launch**
   - Select "Parent Command" or "Child Unit"
   - Parent: Generate codes for children
   - Child: Enter code to pair

## Technology Stack

- **Language**: Java/Kotlin
- **Backend**: Firebase Realtime Database
- **Camera**: Custom Camera API
- **Audio**: MediaRecorder & AudioTrack
- **Device Admin**: Device Policy Manager
- **Services**: Foreground Service + Intent Service

## Security Features

- AES-256 encryption for code transmission
- Firebase Rules with read/write restrictions
- Device Admin lock prevents uninstallation
- Secure code validation before pairing
- Hidden app icon with password-protected access

## Navigation Structure

| Screen | Parent Role | Child Role | Components |
|--------|-------------|-----------|------------|
| Main Gateway | Entry Point | Entry Point | 2 Buttons, BLT Logo |
| Parent Home | Child Manager | N/A | ListView, Firebase DB |
| Live Monitor | Video Stream | N/A | CustomWebView, Controls |
| Child Pairing | N/A | Verification | TextBox, Button |
| Ghost Service | N/A | Background | Invisible Service |
| Remote Settings | Control Panel | N/A | Toggles, Options |

## Firebase Database Structure

```
blt-tactical/
├── unassigned_codes/
│   ├── BLT-9902: { created: timestamp, status: "pending" }
│   └── BLT-5847: { created: timestamp, status: "pending" }
├── parents/
│   ├── parent_id_1/
│   │   ├── device_info: { model, android_version, ip }
│   │   ├── children: { child_id_1: true, child_id_2: true }
│   │   └── settings: { stealth_enabled, admin_locked }
└── children/
    ├── child_id_1/
    │   ├── parent_id: "parent_id_1"
    │   ├── device_info: { model, android_version, ip }
    │   ├── pairing_code: "BLT-9902"
    │   ├── camera_stream: { status, url }
    │   └── ghost_service: { running, last_check }
```

## Documentation Files

- **ARCHITECTURE.md** - Detailed component breakdown
- **FIREBASE_SETUP.md** - Database rules and configuration
- **SETUP_GUIDE.md** - Installation and initial setup
- **API_REFERENCE.md** - API endpoints and service communication

## License

Proprietary - BLT Tactical Suite

## Support

For issues, feature requests, or documentation, please refer to the documentation folder.

---

**BLT Tactical: Omni-Guardian** - Command Center for Connected Families
