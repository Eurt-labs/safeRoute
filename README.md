# 🛡️ SafeRoute — Women's Safety & Dynamic Risk-Aware Navigation

**SafeRoute** is an AI-enhanced, community-powered safety navigation app for Android built with **Kotlin** and **Jetpack Compose**. It helps women navigate cities safely by estimating route risks, evaluating real-time lighting and crowd data, and offering proactive emergency protections inspired by platforms like **SafetiPin**.

---

## ✨ Key Features

### 1. 🗺️ Dual-Engine Map Support
- **Google Maps SDK Integration**: High-precision vector maps, 3D perspective mode, and smooth camera animations.
- **OpenStreetMap (OSMDroid)**: Fully offline-capable, open-source mapping engine without API quota limitations.
- **Runtime Provider Switcher**: Toggle between Google Maps and OpenStreetMap anytime from the Settings menu.

### 2. 🛡️ Risk-Aware Route Planning
- **Safety Priority Route**: Maximizes well-lit arterial roads, passes police booths and high-footfall commercial zones.
- **Balanced Route**: Optimal trade-off between travel time and safety confidence.
- **Time Priority Route**: Fastest path for emergency travel, clearly highlighting darker or deserted segments.
- **Visual Risk Metrics**: Real-time lighting score, crowd footfall index, and safety score comparison for each route alternative.

### 3. 🚨 Instant SOS & Emergency Response
- **Pulsing Radar SOS Button**: Prominent, animated floating action button with tactile feedback.
- **3-Second Siren Countdown**: Prevents accidental triggers while offering instant broadcast.
- **Emergency Helplines**: 1-tap direct access to **Police 112**, **Women Helpline 1091**, and **Distress Helpline 181**.
- **Live Location Broadcast**: Automated GPS coordinate sharing with designated emergency contacts.

### 4. 📍 Guardian Mode ("Stay With Me")
- Live journey tracking with an active animated beacon indicator.
- Real-time battery status and ETA sharing with trusted family and friends.
- Proactive route deviation detection alerts.

### 5. 📞 Discreet Fake Call Escape
- Realistic incoming phone call simulation to help users exit uncomfortable or unsafe situations without drawing attention.

### 6. 📝 9-Parameter Community Safety Audits (SafetiPin Pillars)
- Rate public spaces across key safety parameters:
  - **Lighting Quality** (Streetlights, commercial illumination)
  - **Visibility & Openness** (Sightlines, absence of blind spots)
  - **Crowd Footfall** (Presence of women and families)
  - **Security Presence** (Guards, police booths, PCR vans)
  - **Overall Safety Feeling**
- 100% anonymous crowdsourcing with no PII storage.

### 7. 📊 Predictive Safety Analytics Dashboard
- Live area safety gauge (0–100 score).
- **24-Hour Time-of-Day Risk Forecast**: Predictive curve illustrating safety variations by hour.
- Verified incident feeds and community upvoting.

---

## 🏗️ Architecture & Technology Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Kotlin 2.0+ |
| **UI Framework** | Jetpack Compose (Material3) |
| **Architecture** | MVVM (Model-View-ViewModel) + Coroutines Flow |
| **Maps** | Google Maps Compose (`com.google.maps.android:maps-compose`) + OSMDroid (`org.osmdroid:osmdroid-android`) |
| **Build System** | Android Gradle Plugin (AGP) 9.3.1 + Compose Compiler Plugin |
| **Min SDK / Target SDK** | Android 8.0 (API 26) / Android 14 (API 34) |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Ladybug / Meerkat or newer
- JDK 17+ or Android Studio JBR
- Android SDK Platform 34+

### Installation & Run
1. Clone the repository:
   ```bash
   git clone https://github.com/Eurt-labs/safeRoute.git
   ```
2. Open the project in **Android Studio**.
3. Add your Google Maps API key in `app/src/main/AndroidManifest.xml`:
   ```xml
   <meta-data
       android:name="com.google.android.geo.API_KEY"
       android:value="YOUR_GOOGLE_MAPS_API_KEY" />
   ```
4. Sync Gradle files and run on an emulator or physical device.

---

## 🔒 Privacy & Data Protection
- **No Identity Tracking**: Safety reports and audits do not store names, phone numbers, or personal identifying information.
- **Client-Side Anonymization**: All location coordinates used for community scoring are aggregated.
- **Transparency**: Never claims guaranteed safety; provides honest risk estimation based on corroborating evidence.
