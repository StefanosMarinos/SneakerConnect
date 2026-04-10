# Sneaker Store - Spring Boot

A full-stack sneaker store management application built with **Spring Boot**. The project features a complete user authentication system, database integration, and is fully containerized using **Docker** for "plug-and-play" execution.

---

##  Features
* **User Authentication:** Secure Login and Register system using **BCrypt** password hashing.
* **Database Integration:** Persistent storage with **PostgreSQL** for users and product data.
* **MVC Architecture:** Clean separation of concerns (Models, Controllers, Repositories).
* **Dockerized Environment:** One-command setup for both the application and the database.

##  Tech Stack
* **Backend:** Java 21, Spring Boot 3.x, Spring Security, Spring Data JPA.
* **Frontend:** Thymeleaf, HTML5, CSS3.
* **Database:** PostgreSQL.
* **DevOps:** Docker, Docker Compose.

---

##  Getting Started

The project is fully automated. The only prerequisite is having **Docker Desktop** installed.

### 1. Clone the Repository
```bash
git clone [https://github.com/StefanosMarinos/SpringBoot.git](https://github.com/StefanosMarinos/SpringBoot.git)
cd SpringBoot
```
### 2. Simply execute the following command in your terminal inside the project:

docker-compose up --build (Docker Desktop is required to be open)

This command will automatically download the JDK, build the application, and start the PostgreSQL database.

### 3.Access the Application

Once the terminal shows the message Started ShopApplication, open your browser at:
http://localhost:8080

---

## 📂 Project Structure

```text
SpringBoot/
├── .mvn/                      # Maven Wrapper files
├── src/
│   ├── main/
│   │   ├── java/com/example/  # Root package
│   │   │   ├── controller/    # Web Controllers (Routes)
│   │   │   ├── model/         # Entity classes (Database tables)
│   │   │   ├── repository/    # JPA Repositories (Database queries)
│   │   │   └── service/       # Business logic (Optional)
│   │   └── resources/
│   │       ├── static/        # CSS, Images, JS
│   │       ├── templates/     # Thymeleaf HTML files (login, shop, etc.)
│   │       └── application.properties # App configurations
│   └── test/                  # Unit and Integration tests
├── .gitignore                 # Files excluded from Git
├── Dockerfile                 # Docker build instructions
├── docker-compose.yml         # Container orchestration
├── mvnw                       # Maven Wrapper script (Linux/Mac)
├── mvnw.cmd                   # Maven Wrapper script (Windows)
└── pom.xml                    # Maven dependencies and project config
```
---

##  License
This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

### Author: Stefanos Marinos
