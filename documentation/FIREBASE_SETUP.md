# Firebase Setup Guide

## Database Structure

```json
{
  "unassigned_codes": {
    "BLT-9902": {
      "created": 1672531200000,
      "status": "pending"
    }
  },
  "parents": {
    "parent_id_1": {
      "device_info": {
        "model": "Pixel 6",
        "android_version": "13"
      },
      "children": {
        "child_id_1": true
      },
      "settings": {
        "stealth_enabled": false,
        "admin_locked": false
      }
    }
  },
  "children": {
    "child_id_1": {
      "parent_id": "parent_id_1",
      "device_info": {
        "model": "Samsung A54"
      },
      "pairing_code": "BLT-9902",
      "ghost_service": {
        "running": true
      }
    }
  }
}
```

## Firebase Rules

```json
{
  "rules": {
    "unassigned_codes": {
      "$code": {
        ".read": true,
        ".write": "root.child('parents').child(auth.uid).exists()"
      }
    },
    "parents": {
      "$parentId": {
        ".read": "auth.uid === $parentId",
        ".write": "auth.uid === $parentId"
      }
    },
    "children": {
      "$childId": {
        ".read": true,
        ".write": true
      }
    }
  }
}
```

## Setup Steps

1. Create Firebase project at console.firebase.google.com
2. Enable Realtime Database
3. Import the database rules above
4. Download google-services.json
5. Place google-services.json in app/ folder
