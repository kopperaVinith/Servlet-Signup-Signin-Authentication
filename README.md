# Servlet Signup and Signin Application

A Java Web Application that implements user registration (Signup) and authentication (Signin) using **Java Servlets, JSP, MySQL, and jBCrypt**. The application securely stores user passwords by hashing them with jBCrypt instead of storing plain-text passwords.

## 🚀 Features

- **User Signup:** Allows new users to create an account.
- **User Signin:** Authenticates registered users using their email/username and password.
- **Form Validation:** Validates user input during signup and signin.
- **MySQL Database Integration:** Stores user details in a MySQL database.
- **Password Hashing:** Uses the jBCrypt dependency to securely hash passwords.
- **Password Verification:** Compares entered passwords with stored BCrypt hashes during signin.
- **Session Management:** Uses HTTP sessions to manage authenticated users.
- **Logout:** Allows users to securely log out of their accounts.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend development |
| Java Servlets | Request handling and application logic |
| JSP | Frontend development |
| HTML & CSS | User interface |
| MySQL | Database management |
| JDBC | Database connectivity |
| jBCrypt | Password hashing |
| Apache Tomcat | Web application server |
| Maven | Dependency management |

## 📦 Maven Dependency

This project uses the jBCrypt dependency for password hashing.

Add the following dependency to your `pom.xml`:

```xml
<dependency>
    <groupId>org.mindrot</groupId>
    <artifactId>jbcrypt</artifactId>
    <version>0.4</version>
</dependency>
```

## 🗄️ Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE signup_signin_db;

USE signup_signin_db;
```

Create a table to store user details:

```sql
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL
);
```

**Note:** The password column stores BCrypt hashed passwords, not plain-text passwords.

Configure your MySQL database connection in your JDBC connection class with the appropriate database URL, username, and password.

## 🔐 Password Hashing Using jBCrypt

During signup, the entered password is hashed using jBCrypt before storing it in the database.

Example:

```java
String hashedPassword = BCrypt.hashpw(
    password,
    BCrypt.gensalt(12)
);
```

During signin, the entered password is verified against the stored hashed password:

```java
boolean isValid = BCrypt.checkpw(
    enteredPassword,
    storedPassword
);
```

This ensures that plain-text passwords are never stored in the database.

## ⚙️ Application Workflow

### 1. Signup Process

1. User opens the Signup page.
2. Enters username, email, and password.
3. Application validates the submitted form data.
4. Password is hashed using jBCrypt.
5. User details are stored in the MySQL database.
6. A success or error message is displayed.

### 2. Signin Process

1. User opens the Signin page.
2. Enters registered email and password.
3. Application retrieves the user's details from MySQL.
4. jBCrypt verifies the entered password against the stored hash.
5. If credentials are valid, the user is redirected to the home/dashboard page.
6. Otherwise, an appropriate error message is displayed.

## ▶️ How to Run the Project

1. Clone or download this repository.
2. Import the project into Eclipse or IntelliJ IDEA as a Maven project.
3. Configure MySQL and create the database and users table.
4. Update the database connection credentials in your JDBC connection class.
5. Ensure the jBCrypt dependency is added to `pom.xml`.
6. Configure Apache Tomcat in your IDE.
7. Build and deploy the project on the Tomcat server.
8. Open the application in your browser.

Example:

```text
http://localhost:8080/YourProjectName/
```

## 🔒 Security Considerations

- Passwords are hashed using jBCrypt before database storage.
- Password verification is performed using `BCrypt.checkpw()`.
- Use PreparedStatements to prevent SQL injection.
- Validate user inputs on the server side.
- Store database credentials securely rather than hardcoding them in production.
- Use HTTPS in production environments.
- Invalidate the HTTP session during logout.

## 🎯 Learning Objectives

This project demonstrates practical implementation of:

- Java Servlet-based web application development.
- Signup and signin authentication.
- Server-side form validation.
- MySQL database connectivity using JDBC.
- Secure password hashing using jBCrypt.
- HTTP session management.
- Basic authentication and database operations.

## 👨‍💻 Author
Vinith Koppera

Developed as a Java Web Development project to understand user authentication, database integration, and secure password handling.

---

**If you find this project useful, feel free to fork the repository and explore the implementation!**
