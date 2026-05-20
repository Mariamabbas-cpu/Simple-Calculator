# 🧮 Java Swing Calculator

![Java](https://img.shields.io/badge/Java-Swing-orange)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen)
![UI](https://img.shields.io/badge/UI-Desktop-blue)
![OOP](https://img.shields.io/badge/Concepts-OOP%20%26%20Event--Driven-important)

A modern, fully interactive **desktop calculator application** built using **Java Swing & AWT**, featuring a clean UI, theme customization, and a dynamic history system.

---

## 📸 Screenshots

### 🌙 Dark Mode

<img width="300" height="350" alt="image" src="https://github.com/user-attachments/assets/f2467138-27b5-40a3-b3d9-8771d0810001" />


### ☀️ Light Mode

<img width="300" height="350" alt="image" src="https://github.com/user-attachments/assets/b41ecb5b-bec5-4204-b12f-128d1117b341" />


---

## ✨ Overview

This project demonstrates strong understanding of:

* GUI development using **Swing & AWT**
* Event-driven programming
* Clean UI/UX design principles
* State management

---

## 🚀 Key Features

### 🔢 Arithmetic Operations

* Addition (+)
* Subtraction (-)
* Multiplication (×)
* Division (÷)
* Modulus (%)

---

### 🧠 Smart Input Handling

* Prevents multiple decimal points
* Handles invalid and empty inputs
* Supports continuous calculations
* Clean number formatting (no unnecessary `.0`)

---

## 📜 History System (Detailed Explanation)

The calculator includes a **dynamic history tracking system** that records all operations performed by the user.

### 🧠 Core Idea

The history is implemented using a **Stack (LIFO - Last In, First Out)**:

* The most recent calculation appears **at the top**
* Older operations appear below it

---

### ⚙️ How It Works Internally

#### 1. Saving Operations

Every time the user presses `=`, the full expression is stored:

```java
historyStack.push("num1 operator num2 = result");
```

---

#### 2. Displaying History

Handled by:

```java
updateHistoryArea()
```

* Iterates from top to bottom:

```java
for (int i = historyStack.size() - 1; i >= 0; i--)
```

👉 This ensures the **latest operation appears first**

---

#### 3. UI Representation

* Displayed in a **side panel**
* Uses:

  * `JTextArea` → display text
  * `JScrollPane` → scrolling support

---

#### 4. Toggle Behavior

The history panel is shown/hidden using:

```java
historyVisible = !historyVisible;
historyPanel.setVisible(historyVisible);
```

---

#### 5. Clearing History

When clicking 🗑️:

```java
historyStack.clear();
```

Then UI updates to:

```
No history yet
```

---

### 🎯 Example

If the user performs:

```
5 + 3 = 8
10 × 2 = 20
```

The history will display:

```
10 × 2 = 20
5 + 3 = 8
```

👉 Latest operation always appears first.

---

### 💡 Why Stack?

A Stack is ideal because:

* It naturally supports **latest-first behavior**
* Efficient insertion using `push()`
* Simple reverse traversal for display

---

### 🎨 Theme Switching

* 🌙 Dark Mode (default)
* ☀️ Light Mode
* Fully dynamic UI updates

---

### 🔌 Power Control

* ON / OFF functionality
* Disables/enables full application
* Resets state when turned OFF

---

### 🖱️ UI/UX Enhancements

* Hover effects (brightness change)
* Click effects (pressed feedback)
* Custom fonts & alignment
* Hand cursor for interactivity

---

## 🧱 Architecture

### 🖥️ Main Class

`Frame.java`
Implements:

```java
ActionListener
```

---

### 🧩 Components

#### Panels

* `panel1` → Display (input + result)
* `panel2` → Buttons grid
* `historyPanel` → History view
* `bottomPanel` → Controls

#### Fields

* `textfield1` → Expression
* `textfield2` → Result
* `historyArea` → Logs

#### Menu

* Mode → ON / OFF
* Theme → Light / Dark
* History toggle

---

## ⚙️ Core Logic

### Event Handling

```java
actionPerformed(ActionEvent e)
```

### Calculation Engine

```java
calculate(double n1, double n2, String op)
```

Supports:

```
+   -   ×   ÷   %
```

### History Update

```java
updateHistoryArea()
```

---

## 🧠 Concepts Used

* Object-Oriented Programming (OOP)
* Event-Driven Programming
* Java Swing & AWT
* Stack Data Structure
* Layout Managers:

  * BorderLayout
  * GridLayout
  * FlowLayout

---

## 🛠️ How to Run

1. Clone the repository

```bash
git clone <your-repo-link>
```

2. Open in IDE (IntelliJ / Eclipse)


3. Run:

```java
new Frame();
```

---

## 📌 Future Enhancements

* ⌨️ Keyboard support
* 📐 Scientific mode
* 💾 Save history
* 🎞️ Animations


## ⭐ Support

If you like this project, don’t forget to ⭐ the repository!
