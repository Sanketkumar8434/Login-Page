# 👗 Cloth Shop — Home Page with Authentication

A simple web application for a cloth shop featuring a home page with user **registration** and **login** functionality. The frontend is built with HTML & CSS, and the backend is powered by Java Servlets, JDBC, and MySQL.

---

## 🛠️ Tech Stack

| Layer      | Technology              |
|------------|-------------------------|
| Frontend   | HTML, CSS               |
| Backend    | Java Servlets           |
| Database   | MySQL                   |
| Connector  | JDBC                    |

---

## 📁 Project Structure

```
├── src/
│   └── main/
│       ├── java/
│       │   └── LoginServlet.java
│       │   └── RegisterServlet.java
│       └── webapp/
│           ├── homepage.html        # Home page
│           ├── login.html        # Login page
│           ├── register.html     # Registration page
└── README.md
```

---

## ✨ Features

- **Home Page** — Landing page for the cloth shop with navigation links to Login and Register.
- **User Registration** — Accepts first name, last name, username, and password, and stores the details in a MySQL database.
- **User Login** — Authenticates users by verifying the entered username and password against the database.

---

## ⚙️ Prerequisites

Before running this project, make sure you have the following installed:

- [Java JDK 8+](https://www.oracle.com/java/technologies/downloads/)
- [Apache Tomcat](https://tomcat.apache.org/) (or any Servlet container)
- [MySQL Server](https://dev.mysql.com/downloads/)
- [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) (JDBC driver)
- An IDE like [Eclipse](https://www.eclipse.org/) or [IntelliJ IDEA](https://www.jetbrains.com/idea/)

---

## 🗄️ Database Setup

1. Open your MySQL client and create a database:

```sql
CREATE DATABASE clothshop;
USE clothshop;
```

2. Create the users table:

```sql
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name  VARCHAR(50) NOT NULL,
    username   VARCHAR(50) UNIQUE NOT NULL,
    password   VARCHAR(255) NOT NULL
);
```

---

## 🚀 Getting Started

1. **Clone the repository**

```bash
git clone https://github.com/your-username/cloth-shop.git
cd cloth-shop
```

2. **Configure the database connection**

   In your Servlet files (`LoginServlet.java` and `RegisterServlet.java`), update the JDBC connection details:

```java
String url      = "jdbc:mysql://localhost:3306/clothshop";
String dbUser   = "your_mysql_username";
String dbPass   = "your_mysql_password";
```

3. **Add the MySQL JDBC driver**

   Place the `mysql-connector-java-x.x.x.jar` file in the `WEB-INF/lib/` directory of your project.

4. **Deploy to Tomcat**

   - Import the project into your IDE.
   - Configure Apache Tomcat as the server.
   - Build and run the project.

5. **Open in browser**

```
http://localhost:8080/homepage.html/
```

---

## 📸 Pages Overview

- **`/index.html`** — Home page with links to Login and Register.
- **`/login.html`** — Login form (username + password).
- **`/register.html`** — Registration form (first name, last name, username, password).

---

## 🤝 Contributing

Contributions are welcome! Feel free to fork this repository, make changes, and submit a pull request.

---
