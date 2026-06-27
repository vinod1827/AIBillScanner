# Project Plan

A modern expense tracking app called AIBillScanner. Users take a photo of a receipt, and the app processes it completely offline using on-device AI. It extracts line items, categorizes the tax bracket, and flags suspicious transactions. The app should follow Material Design 3, have a vibrant and energetic color scheme, and support edge-to-edge display. Integration of gallery and file picker for scanning receipts is also required.

## Project Brief

# Project Brief: AIBillScanner

A private, high-performance expense tracking application that leverages on-device AI to digitize physical receipts. AIBillScanner ensures data privacy by processing all information locally, providing instant insights without the need for an internet connection.

## Features
- **Multi-Source Receipt Capture**: Scan receipts directly via the integrated camera or import existing images and documents using the system gallery and file picker.
- **Offline AI Extraction**: Real-time, on-device OCR and data processing to extract line items, merchants, and total amounts.
- **Smart Categorization & Tax Analysis**: Automatically assigns items to tax brackets and expense categories based on extracted data.
- **Anomaly Detection**: Integrated security layer to flag suspicious transactions, duplicate receipts, or potential data inconsistencies.
- **Adaptive Material 3 Dashboard**: A vibrant, edge-to-edge interface that adapts seamlessly to phones, foldables, and tablets for reviewing scanned data.

## High-Level Technical Stack
- **Kotlin & Coroutines**: The foundation for reactive programming and efficient background processing of AI models.
- **Jetpack Compose (Material Design 3)**: Implementation of a vibrant, energetic UI with full edge-to-edge support and dynamic color surfacing.
- **Jetpack Navigation 3**: A state-driven navigation architecture to manage the application's flow and UI state.
- **Compose Material Adaptive Library**: Ensures the MVP interface scales perfectly across all Android form factors.
- **CameraX & Android Photo Picker**: Robust APIs for high-quality image capture and secure file selection.
- **On-Device AI (ML Kit / TFLite)**: Privacy-first machine learning for local text recognition and transaction analysis.

## Implementation Steps
**Total Duration:** 23m 37s

### Task_1_Foundation_and_Theme: Setup the foundational architecture including Material 3 theme, Edge-to-Edge display, Navigation, and Room database.
- **Status:** COMPLETED
- **Updates:** Implemented Material 3 theme with vibrant colors, edge-to-edge display, Navigation 3, and Room database. Created Receipt entity and DAO. Generated an adaptive app icon.
- **Acceptance Criteria:**
  - Material 3 theme implemented with a vibrant, energetic color scheme.
  - Edge-to-Edge display enabled throughout the app.
  - Navigation 3 structure initialized.
  - Room Database, Entities, and DAO for receipts are defined and compiled.
- **Duration:** 13m 1s

### Task_2_Camera_and_OCR: Integrate CameraX for receipt capture and Google ML Kit for offline Text Recognition.
- **Status:** COMPLETED
- **Updates:** Integrated CameraX for receipt capture and ML Kit for offline text recognition. Implemented ScanScreen with camera preview and capture functionality. Handled permissions and navigation. Captured images are saved locally and processed for raw text.
- **Acceptance Criteria:**
  - CameraX preview is functional.
  - Image capture saves receipt images locally.
  - ML Kit Text Recognition successfully extracts raw text from images offline.
- **Duration:** 2m 55s

### Task_3_Extraction_and_Logic: Implement the parsing logic to extract structured data from raw OCR text and identify suspicious activities.
- **Status:** COMPLETED
- **Updates:** Implemented ReceiptParser utility using Regex for structured data extraction. Added categorization logic and suspicious activity detection. Integrated parsing results with Room database. Updated ScanViewModel to handle the flow and navigate to ReceiptDetailScreen.
- **Acceptance Criteria:**
  - Line items, prices, and totals are correctly extracted from OCR text.
  - Tax brackets are automatically categorized.
  - Suspicious activity detection logic flags irregular patterns.
- **Duration:** 1m 23s

### Task_4_Adaptive_Dashboard_UI: Build the main dashboard and receipt detail screens using Material 3 Adaptive layouts.
- **Status:** COMPLETED
- **Updates:** Built the main dashboard and receipt detail screens using Material 3 Adaptive layouts. Used ListDetailPaneScaffold to provide side-by-side views on tablets/foldables. Dashboard displays a list of receipts, and Detail screen shows extracted data, categories, and suspicious activity flags. UI follows the vibrant Material 3 theme and supports edge-to-edge.
- **Acceptance Criteria:**
  - Dashboard displays a list/grid of scanned receipts.
  - Detail screen shows extracted data and flagged issues.
  - UI adapts seamlessly to mobile, foldable, and tablet screens using Compose Adaptive components.
- **Duration:** 3m 20s

### Task_5_Import_Integration: Integrate Android Photo Picker and system file picker to support importing receipts from the gallery and local storage.
- **Status:** COMPLETED
- **Updates:** Integrated Android Photo Picker and system file picker. Users can now import receipts from the gallery and local storage. Imported images are processed using the existing ML Kit OCR and parsing logic, then saved to the Room database. Navigation to details works as expected.
- **Acceptance Criteria:**
  - User can select receipt images using the Android Photo Picker.
  - User can select document files using the system file picker.
  - Imported files are correctly processed by the ML Kit OCR engine and saved to the database.
- **Duration:** 2m 58s

### Task_6_Final_Polish_and_Verification: Perform comprehensive verification and finalize the application.
- **Status:** IN_PROGRESS
- **Acceptance Criteria:**
  - The app builds successfully and passes all existing tests.
  - Final application is stable (no crashes) and aligns with the updated Project Brief.
  - App does not crash.
  - All imported and captured receipts are correctly displayed in the adaptive dashboard.
- **StartTime:** 2026-06-27 10:20:35 AEST

