# 🚀 NavDrawerApp: The Modern Indigo Navigation Experience

A sophisticated Android application demonstrating the power of **Jetpack Compose** and **Material3** through a highly accessible and visually stunning navigation architecture.

---

## 🌟 Key Features

| Feature | Description |
| :--- | :--- |
| **Global Navigation Drawer** | Seamless access via the hamburger menu icon or a intuitive swipe gesture from any screen. |
| **Modern Dashboard** | A vibrant home screen featuring a gradient welcome card and a quick-action grid for rapid navigation. |
| **Indigo & Violet Theme** | A custom-tailored visual identity utilizing a palette of Indigo and Violet accents set against a professional Slate background. |
| **Multi-Screen Ecosystem** | Comprehensive navigation flow covering Home, Profile, Services, Settings, and detailed information views. |
| **Universal Accessibility** | Demonstrates advanced gesture control: the Navigation Drawer remains accessible via swipe even on screens displaying a Back button. |

---

## 📸 Screenshots

| Dashboard | Navigation Drawer | Profile View |
| :---: | :---: | :---: |
| ![Dashboard](dashboard.png) | ![Navigation Drawer](navigation.png) | ![Profile View](profile.png) |

| Services | Settings | Detail Info |
| :---: | :---: | :---: |
| ![Services](layanankami.png) | ![Settings](pengaturan.png) | ![Detail Info Placeholder](https://via.placeholder.com/200x400?text=Detail+Info) |

---

## 🎨 Visual Identity

Our design system focuses on legibility and modern aesthetics:

- **Primary Colors**: `Indigo` & `Violet`
- **Background**: `Slate` (Dark/Light variants)
- **Typography**: Material3 dynamic type scales
- **Components**: Rounded corners, gradient surfaces, and elevation shadows.

---

## 🛠 Project Structure & Navigation

### File Organization
```
NavDrawerApp/
├── app/src/main/
│   ├── java/.../navdrawerapp/
│   │   ├── MainActivity.kt        ← App entry point
│   │   └── ui/
│   │       ├── components/        ← Reusable UI (Drawer, Cards, etc.)
│   │       ├── navigation/        ← Routes and NavGraph definitions
│   │       ├── screens/           ← Feature-specific screens (Home, Profile, etc.)
│   │       └── theme/             ← Material3 Theme & Color definitions
│   └── res/values/
│       ├── color.xml              ← Centralized hex color definitions
│       └── strings.xml            ← Localized text resources
```

### Navigation Flow
```mermaid
graph TD
    Home[🏠 Home Dashboard] -->|Tap/Swipe| Drawer{Navigation Drawer}
    Drawer --> Profile[👤 Profile - Screen 1]
    Drawer --> Services[🛠 Services - Screen 2]
    Drawer --> Settings[⚙️ Settings - Screen 3]
    Home -->|Quick Action| Detail[ℹ️ Detail Info]
    Profile -->|Back| Home
    Services -->|Back| Home
    Settings -->|Back| Home
    Detail -->|Back/Swipe| Home
```

---

## 🚀 Getting Started

1. **Clone & Open**: Open the project in the latest version of **Android Studio**.
2. **Sync**: Allow Gradle to download dependencies and sync the project structure.
3. **Run**: Press `Shift + F10` or click the **Run** icon to deploy to an emulator or physical device (Android 8.0+ recommended).

---

## 📚 Technical Stack

- **UI Framework**: Jetpack Compose (Modern Declarative UI)
- **Design System**: Material Design 3 (Material You)
- **Navigation**: Navigation Compose with Type-Safe Routes
- **Icons**: Material Icons Extended

---

*Developed with ❤️ by Kukuh Yudhistiro - 2026*
