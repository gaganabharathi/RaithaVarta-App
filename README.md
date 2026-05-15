# RaithaVarta (ರೈತವಾರ್ತೆ) 🌾
**A Bilingual Agri-Tech Advisor App**

[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org/)
[![Architecture](https://img.shields.io/badge/Architecture-MVVM-blue.svg)](https://developer.android.com/topic/libraries/architecture)
[![Database](https://img.shields.io/badge/Database-Room-orange.svg)](https://developer.android.com/training/data-storage/room)

RaithaVarta is a specialized Android application designed to empower farmers with localized agricultural knowledge in both **English and Kannada**. It transforms complex, lengthy research into digestible, **1-minute daily tips** using a modern flash-card interface.

---

## 📌 Problem Statement
Agricultural experts release "Crop Advisories" weekly, but these are often long PDF files or complex text messages that farmers find difficult to engage with. There is a critical need for a platform that delivers specific, actionable, and scientifically verified tips tailored to the farmer's local language and specific crop types.

## ✨ Key Features
* **Daily Flash-Cards:** A swipeable card interface featuring high-quality images and concise 2-sentence instructions.
* **Bilingual Support:** Complete interface and content support for **Kannada** and **English**.
* **Crop-Specific Filtering:** Targeted advice for major crops like Paddy, Areca nut, Coconut, and Tomato.
* **Success Stories:** An "Inspiration" section featuring real-world local farmer success stories.
* **Expert Ask (Simulated):** A dedicated channel for farmers to send images of crop issues for professional advice.
## 📸 Screenshots

| Login & Authentication | Daily Advisory (Home) | Bilingual Tip (Kannada) |
| :---: | :---: | :---: |
| <img src="https://github.com/user-attachments/assets/26cd1d51-ec1e-42d3-9ad3-f663d3f124dd" width="260" /> | <img src="https://github.com/user-attachments/assets/4a01451b-ba59-41b2-a085-6beb0bee5740" width="260" /> | <img src="https://github.com/user-attachments/assets/80c33f13-ac24-4ee4-8bd2-2df70b9fcdf0" width="260" /> |

| Expert Ask (Upload) | Disease Diagnosis | Success Stories |
| :---: | :---: | :---: |
| <img src="https://github.com/user-attachments/assets/39b8a139-52cd-43b3-a4b8-b7281fae2520" width="260" /> | <img src="https://github.com/user-attachments/assets/8ada55a9-ec77-49c2-97bd-c5027b08fcf3" width="260" /> | <img src="https://github.com/user-attachments/assets/5408bcdf-a9ea-4fe1-b248-a8438a66d080" width="260" /> |

## 🛠 Technical Implementation & Architecture
The app follows the **MVVM (Model-View-ViewModel)** architectural pattern to ensure separation of concerns and ease of testing.

### **1. Core Components**
* **View Layer:** Built using **Fragments** and **ViewPager2**. The flash-card UI utilizes `CardView` and `ConstraintLayout` for a responsive, high-contrast experience suitable for outdoor use.
* **ViewModel:** Manages UI-related data in a lifecycle-aware manner, ensuring data survives configuration changes.
* **Local Persistence (Room DB):** Stores `CropTip` and `SuccessStory` entities to enable 100% offline functionality, crucial for remote farming zones.

### **2. Technical Tech Stack**
* **Language:** Kotlin.
* **UI Components:** Material Design 3, RecyclerView, ViewPager2.
* **Image Handling:** **Glide** library for memory-efficient image caching.
* **Database:** **Room Persistence Library**.

## 📂 Project Structure
```text
app/
├── src/main/java/com/raithavarta/
│   ├── ui/             # Fragments, Adapters, and UI logic
│   ├── data/           # Room Database, DAOs, and Local Repositories
│   ├── model/          # Data Classes (Crop, Tip, SuccessStory)
│   └── util/           # Helper classes and Constants
└── src/main/res/       # Bilingual Layouts, Drawables, and Strings

## 🚀 Installation & Setup
1. **Clone the Repository:**
   `git clone https://github.com/gaganabharathi/RaithaVarta-App.git`
2. **Open in Android Studio:**
   File > Open > Select the cloned folder.
3. **Gradle Sync:**
   Allow Android Studio to sync the `build.gradle.kts` files and download dependencies.

## 🏃 Run Command
1. Connect an Android device (API 24+) or start an Emulator.
2. Select the **'app'** configuration in the top toolbar.
3. Press **Shift + F10** or click the **Green Play Button** to build and run.

## 🔮 Future Improvements
* **AI Diagnosis:** Integration of TensorFlow Lite for pest detection via camera.
* **Weather Integration:** Localized alerts based on real-time farm coordinates.
* **Voice Assistant:** Adding Kannada voice commands for hands-free field use.
