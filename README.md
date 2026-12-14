# Student Management System

A Jakarta EE 10 Java Web Application (Servlets + JDBC + MySQL) for managing student records with user authentication and full CRUD operations.

## Live Demo
- **Public URL:** https://student-web-app-production-124a898b.up.railway.app/
- New visitors can click **Create an account** on the login page to register their own username and password.

## Features
- **User Registration & Login Authentication** (`RegisterServlet`, `LoginServlet`)
- **Add Student** (`AddStudentServlet`)
- **View All Students** (`viewStudentsServlet`)
- **Search Student by ID** (`SearchStudentServlet`)
- **Update Student** (`UpdateStudentServlet`)
- **Delete Student** (`DeleteStudentServlet`)
- **Responsive Dashboard & Styled Views** (`index.html`, `register.html`, `student.html`, `style.css`, `HtmlTemplate.java`)

## Tech Stack
- **Backend:** Java 11+, Jakarta EE 10 (Servlets 6.0)
- **Database:** MySQL 8.0 (`mysql-connector-j`)
- **Server:** Apache Tomcat 10.1+
- **Frontend:** HTML5, CSS3

## Setup Instructions
1. **Database Setup:**
   Run [`database_setup.sql`](database_setup.sql) in MySQL to create the `studentdb` database, `users` table, and `student` table.
   Update database credentials in `src/main/java/com/mycompany/studentcrud/DBConnection.java` if needed.

2. **Build & Deploy:**
   - Build a WAR file using Maven (`mvn clean package`) or NetBeans IDE.
   - Deploy `studmanagementapp.war` to Apache Tomcat 10.1+ `webapps/` directory.
   - Open `http://localhost:8080/studmanagementapp/` in your browser.
