🍎 Online Nutrition Management System
📘 Overview

The Online Nutrition Management System is a JavaFX-based desktop application designed to help users manage and track their nutritional habits effectively. It allows users to register, log in, plan meals, track calorie intake, and access healthy diet recommendations. The system uses MySQL for data storage and JDBC for database connectivity, ensuring seamless and efficient CRUD operations.

🚀 Features

👤 User Registration & Login

🥗 Add / Update / Delete Meal Plans

🍽️ Calorie and Nutrient Tracking

📊 View Personalized Nutrition Reports

🔍 Search and Filter Food Items

💾 Data Stored Securely in MySQL Database

💻 Interactive JavaFX User Interface

🏗️ Tech Stack
Component	Technology Used
Frontend (UI)	JavaFX
Backend	Core Java (JDBC)
Database	MySQL
IDE	Eclipse / IntelliJ IDEA
Build Tool	Maven (optional)
Version Control	Git + GitHub
⚙️ System Requirements

Java JDK 17 or later

JavaFX SDK 25 or compatible

MySQL Server

Eclipse IDE with JavaFX configuration

🧩 Database Design

Database Name: nutrition_db
Tables:

users — stores user credentials and profile info

meals — stores food items, nutrients, and meal times

progress — tracks daily calorie and nutrition summary

CREATE DATABASE nutrition_db;
USE nutrition_db;

CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50),
  password VARCHAR(100),
  email VARCHAR(100)
);

CREATE TABLE meals (
  meal_id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  meal_name VARCHAR(100),
  calories INT,
  protein FLOAT,
  carbs FLOAT,
  fat FLOAT,
  date DATE,
  FOREIGN KEY (user_id) REFERENCES users(user_id)
);

🧠 Project Modules

User Module – Register and authenticate users

Meal Module – Add, update, delete, and view meal details

Tracking Module – Track daily nutrient and calorie intake

Report Module – Generate summary reports

🔗 How to Run

Clone this repository:

git clone https://github.com/Priyavarshini13/OnlineNutritionSystem.git


Open the project in Eclipse IDE

Configure JavaFX in Run Configurations:

--module-path "C:\path\to\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml


Connect the database in DBUtil.java:

private static final String DB_URL = "jdbc:mysql://localhost:3306/nutrition_db";
private static final String DB_USER = "root";
private static final String DB_PASS = "your_password";


Run the application!

📈 Future Enhancements

Add AI-based diet recommendations

Enable cloud data backup

Integrate fitness tracker APIs

Add BMI and body fat analysis modules

📚 References

Oracle JavaFX Documentation: https://openjfx.io/

MySQL Developer Guide: https://dev.mysql.com/doc/

JDBC API Reference: https://docs.oracle.com/javase/8/docs/api/java/sql/package-summary.html

👩‍💻 Author

Priyavarshini V
💡 Java Developer | Database & UI Enthusiast
