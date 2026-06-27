# AIBillScanner 🧾🤖

A private, high-performance expense tracking application that leverages on-device AI to digitize physical receipts. **AIBillScanner** ensures data privacy by processing all information locally, providing instant insights without the need for an internet connection.

---

## ✨ Features

- **📸 Multi-Source Receipt Capture**: Scan receipts directly via the integrated CameraX interface or import existing images and documents using the system gallery and file picker.
- **🧠 Offline AI Extraction**: Real-time, on-device OCR powered by Google ML Kit to extract line items, merchants, dates, and total amounts.
- **🏷 Smart Categorization**: Automatically assigns transactions to tax brackets and expense categories (Dining, Travel, Groceries, etc.) based on extracted data.
- **🚩 Anomaly Detection**: Integrated security layer to flag suspicious transactions, such as unusually high totals or invalid receipt dates.
- **📱 Adaptive Material 3 Dashboard**: A vibrant, edge-to-edge interface that adapts seamlessly to phones, foldables, and tablets using Compose Material 3 Adaptive components.
- **🗑 Interactive Management**: Swipe-to-delete functionality for easy expense list management.

## 🛠 Tech Stack

- **Language**: Kotlin & Coroutines for reactive programming and efficient background processing.
- **UI Framework**: Jetpack Compose (Material Design 3) with full Edge-to-Edge support.
- **Navigation**: **Jetpack Navigation 3** for state-driven architecture.
- **Adaptive Layouts**: Compose Material 3 Adaptive Library for multi-pane support.
- **AI/ML**: Google ML Kit (Text Recognition) for privacy-first, offline OCR.
- **Camera**: CameraX for robust image capture.
- **Database**: Room for secure local persistence.
- **Serialization**: Kotlinx Serialization for complex data types.

---

## 🚀 Getting Started

### Prerequisites

- **Android Studio Ladybug** or newer.
- **JDK 17** or higher.
- A physical Android device or emulator running **Android API 24** or higher.

### Build & Run

1. Clone this repository:
   ```bash
   git clone https://github.com/your-username/AIBillScanner.git
   ```
2. Open the project in Android Studio.
3. Sync Project with Gradle Files.
4. Run the `:app` module on your target device.

---

## 🔒 Privacy

AIBillScanner is a **Privacy-First** application. No receipt data, images, or extracted information are uploaded to any server. All AI processing and data storage happen locally on your device.

---

## 📝 Note

This is a **Read-only** repository sample provided for architectural demonstration and portfolio purposes.

---

*Developed with vibrant energy and Material Design excellence.*
