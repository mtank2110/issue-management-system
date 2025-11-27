# Issue Management System

A Full Stack Issue Management application, where users can Create, Track, Update and Delete issues.

## Technologies

- **Backend:** Java Spring Boot, H2 Database.
- **Frontend:** Angular, Bootstrap

## Setup Instructions

### Prerequisites

- Java JDK 17 or higher.
- Node.js and npm.

### 1. Backend Setup (Spring Boot)

The backend runs on port `8080` and uses an H2 file based database.

1.  Open a terminal in the `issue-tracker` folder.
2.  Run the application:
    ```bash
    ./mvnw spring-boot:run
    ```
    _(This will automatically download dependencies and start the server)_

### 2. Frontend Setup (Angular)

The frontend runs on port `4200`.

1.  Open a new terminal in the `issue-frontend` folder.
2.  Install the dependencies (Required):
    ```bash
    npm install
    ```
3.  Start the application:
    ```bash
    ng serve
    ```
4.  Open browser to: `http://localhost:4200`

## Database Access

To view the raw database tables:

- **URL:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:file:./data/issue_db`
- **User:** `sa`
- **Password:** `password`

## Screenshots

Please check the **Growvenus Assingment.pdf** file in the root directory for UI and API verification.

## API Endpoints

| Method   | Endpoint           | Description               |
| :------- | :----------------- | :------------------------ |
| `POST`   | `/api/issues`      | Create a new issue        |
| `GET`    | `/api/issues`      | Retrieve all issues       |
| `GET`    | `/api/issues/{id}` | Retrieve a specific issue |
| `PUT`    | `/api/issues/{id}` | Update an existing issue  |
| `DELETE` | `/api/issues/{id}` | Delete an issue           |

