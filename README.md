# 🎓 Student Performance Analyzer

A desktop application developed using **JavaFX** and **MySQL** that helps manage student records, analyze academic performance, visualize progress, and recommend learning resources based on students' weak areas.

---

## 📌 Features

- ➕ Add new students
- 📝 Record marks for assignments, quizzes, and exams
- 📊 View student performance using interactive charts
- 📈 Analyze performance by exam type
- 🎯 Get recommendations based on weak subjects
- 💾 Store and retrieve student data using MySQL
- 🎨 Clean and user-friendly JavaFX interface

---

## 🛠️ Tech Stack

- Java
- JavaFX
- JDBC
- MySQL
- MySQL Workbench
- Eclipse IDE

---

## 📂 Project Structure

```
StudentPerformanceAnalyzer/
│
├── src/
├── screenshots/
├── database/
│   └── student_performance.sql
├── README.md
└── .gitignore
```

---

## 🗄️ Database Setup

1. Open **MySQL Workbench**.
2. Create a database named:

```sql
student_performance
```

3. Import the SQL file located in the **database** folder:

```
database/student_performance.sql
```

4. Update the database credentials in:

```
src/application/utils/sql.java
```

```java
private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/student_performance";
private static final String DATABASE_USER = "root";
private static final String DATABASE_PASSWORD = "your_password";
```

---

## ▶️ How to Run

1. Clone the repository.

```bash
git clone https://github.com/Jagriti-17/Student-Performance-Analyzer.git
```

2. Open the project in Eclipse.

3. Add the JavaFX SDK and MySQL Connector JAR to the project.

4. Configure the VM Arguments:

```
--module-path "path_to_javafx_sdk/lib" --add-modules javafx.controls,javafx.fxml
```

5. Run the application.

---

## 🎯 Learning Outcomes

This project helped me strengthen my understanding of:

- Object-Oriented Programming (OOP)
- JavaFX GUI Development
- JDBC Database Connectivity
- MySQL Database Design
- CRUD Operations
- Data Visualization using JavaFX Charts
- Desktop Application Development

---

## 🚀 Future Improvements

- User authentication
- Export reports as PDF
- Improved dashboard UI
- Search and filter students
- Performance analytics with advanced visualizations
- Dark/Light theme support

---

