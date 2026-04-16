# Smart-EIDI-JAVA
# Smart Eidi App 🌙💰

A Java-based application designed to manage "Eidi" (Eid gift money) through a structured, Object-Oriented approach. This project demonstrates foundational Java concepts such as **Encapsulation**, input validation, and interactive menu-driven logic.

## 🚀 Project Overview

Developed during my **1st Semester**, this app serves as a practical introduction to Java programming. It allows users to track their total Eidi, plan traditional Eid activities, and manage their finances by categorizing their spending, giving, and savings.

## ✨ Key Features

- **Encapsulated Data Management:** Uses the `EidiManager` class with `private` fields (`name`, `fatherName`, `totalEidi`) to protect user data.
- **Eid Activity Menu:** Displays a curated list of traditional Eid activities, such as "Collect Eidi," "Eat Biryani," and "Visit Relatives," with timed intervals for better UX.
- **Financial Tracking:**
  - **Spend:** Deducts money for personal expenses after checking the available balance.
  - **Give:** Tracks money gifted to others.
  - **Save:** Moves funds to a "savings" category within the manager.
  - **Balance Inquiry:** Provides a real-time view of remaining funds.
- **Robust Input Validation:** Includes a specialized `getValidDouble` method using `try-catch` blocks to handle `InputMismatchException` and prevent crashes.
- **Interactive UI:** Utilizes `Thread.sleep()` and `Scanner` inputs to create an engaging terminal experience.

## 🛠️ Technical Concepts

- **Access Modifiers:** Proper use of `private` variables and `public` methods to implement data hiding.
- **Constructors:** Uses parameterized constructors to initialize user details.
- **Control Flow:** Implements `switch-case` for navigation and `while` loops for continuous session management.
- **Exception Handling:** Manages invalid user inputs through Java's exception handling framework.

## 🚀 How to Run

1. **Prerequisites:** Ensure you have the [Java Development Kit (JDK)](https://www.oracle.com/java/technologies/downloads/) installed.
2. **Setup:** Download the `SmartEidiApp.java` file.
3. **Compile:**
   ```bash
   javac SmartEidiApp.java

## Author
M. Ahsan Idrees
