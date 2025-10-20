```markdown
# 🎨 Color Changing Text App  

## 📘 Overview  
This is a simple Android application built using **Kotlin** that demonstrates how to dynamically change the color of a `TextView` when a button is clicked.  
Each click on the button cycles the text color through **Red → Green → Blue**, and then repeats the sequence.

---

## 🧠 Concept  
This project showcases:  
- Basic **Android UI development** using **ConstraintLayout**  
- Handling **Button click events** with Kotlin lambdas  
- Changing **TextView properties** programmatically  
- Using an **array of colors** and a **counter** to manage cyclic color changes  

---

## 🏗️ Project Structure  

```
app/
 └── src/
      └── main/
           ├── java/com/shobhu/assignment2/
           │    └── MainActivity.kt
           └── res/
                └── layout/
                     └── activity_main.xml
```

---

## 💻 Code Explanation  

### 🔹 `MainActivity.kt`  
- Initializes `TextView` and `Button` using `findViewById`.  
- Defines an array of colors: `[Color.RED, Color.GREEN, Color.BLUE]`.  
- On every button click:
  1. The text color of the `TextView` changes to the next color in the array.  
  2. The counter increments.  
  3. If the counter reaches 3, it resets to 0 to loop the sequence.  

### 🔹 `activity_main.xml`  
- Contains:
  - A `TextView` displaying “Hello World!”  
  - A `Button` labeled “Change the colour of the text”  
- Layout is centered using **ConstraintLayout**.  

---

## 🧩 How It Works  

1. App starts → "Hello World!" text appears in default color.  
2. Tap the button → text color changes to **Red**.  
3. Tap again → color changes to **Green**.  
4. Tap once more → color changes to **Blue**.  
5. Tap again → loops back to **Red**.  

---

## ⚙️ Requirements  

- **Android Studio** (Arctic Fox or newer)  
- **Kotlin** enabled project  
- **Minimum SDK:** 21 (Android 5.0 Lollipop)  

---

## 🚀 How to Run  

1. Clone or download this repository.  
2. Open the project in **Android Studio**.  
3. Sync Gradle and build the project.  
4. Run the app on an emulator or physical device.  

---

## 📸 Preview  

| Before Click | After Click |
|---------------|--------------|
| “Hello World!” (Default) | “Hello World!” turns Red → Green → Blue |

---

## 🧑‍💻 Author  
**ShobhU**  
> A student exploring Android development and Kotlin fundamentals.  
```
