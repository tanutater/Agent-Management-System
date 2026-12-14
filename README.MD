
# 🕵️ Agent Management System

A web-based Agent Management System developed using Java Servlets, JDBC, HTML, CSS and MySQL. The application provides separate interfaces for Agents, Heads and Admins to manage missions and access agent information according to their responsibilities.

## 🚀 Features

### 1. Agent Dashboard
- Agent login.
- View assigned missions.
- View mission descriptions and current status.
- Mark assigned missions as completed.
- Access mission information through the agent dashboard.

### 2. Head Dashboard
- View agent code names.
- Add new agents.
- Assign agent details during registration.
- Remove agents from the system.

### 3. Admin Dashboard
- Search for agents using their code names.
- View confidential agent information.
- Access real names, regions and agent status.

## 🛠️ Technologies Used

- **Backend:** Java, Java Servlets
- **Frontend:** HTML5, CSS3
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **IDE:** NetBeans
- **Build Tool:** Apache Ant
- **Server:** GlassFish

## 📂 Project Structure

```text
agentsWeb/
│
├── src/
│   ├── conf/
│   └── java/
│       ├── login.java
│       ├── NewServlet.java
│       ├── NewServlet1.java
│       └── NewServlet2.java
│
├── web/
│   ├── WEB-INF/
│   │   └── web.xml
│   ├── bg.jpg
│   ├── dashboard.css
│   ├── index.html
│   ├── indexcss.css
│   └── logincss.css
│
├── nbproject/
├── build.xml
├── .gitignore
└── README.md
```

## 🗄️ Database

The application uses a MySQL database named `agents`.

The database includes the following tables:

| Table | Purpose |
|---|---|
| agent_users | Stores user login credentials |
| agent_profiles | Stores agent identities and details |
| agent_missions | Stores assigned missions and their status |
| agent_logs | Records user activities |
| agent_admin_security | Tracks admin login attempts |

**Note:** The current Java login and agent-registration code expects a `role` column in `agent_users`. The database schema must be aligned with the application before running it.

## ⚙️ Setup and Installation

1. Clone or download this repository.
2. Open NetBeans IDE.
3. Select File → Open Project.
4. Choose the `agentsWeb` folder.
5. Create the MySQL database named `agents`.
6. Import or create the required database tables.
7. Configure your local MySQL connection credentials.
8. Configure the MySQL Connector/J library.
9. Configure GlassFish Server in NetBeans.
10. Build and run the project.

## 🔐 Security

- Database credentials should be configured locally.
- Do not commit passwords or confidential information.
- Access to agent information is separated through different application interfaces.

## 📌 Project Status

This project is currently under development. Additional functionality, database integration improvements and security enhancements are planned.

## 👩‍💻 Author

**Tanu Tater**

B.Tech Computer Science and Engineering

GitHub: [tanutater](https://github.com/tanutater)
