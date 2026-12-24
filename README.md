# Gym App

A web app for planning gym workouts. Build a program, add exercises with sets, reps and rest time, and use the built-in rest timer while you train.

![List of programs](docs/list.png)
![One program with the rest timer](docs/timer.png)
![Form with error messages](docs/form.png)

## Features

- Create, view, duplicate and delete workout programs
- Search programs by name
- Rest timer for each exercise, with pause and +15 seconds
- Input rules checked by the backend, with each message shown under the right field
- Data saved in a database, so it survives a restart

## Built with

| Part | Technology |
|---|---|
| Backend | Java 25, Spring Boot 4, Spring Data JPA, Hibernate |
| Database | H2 (file-based) |
| Frontend | React, Vite, JavaScript |
| Tests | JUnit |

## How it works

```mermaid
flowchart LR
    A[React page] -->|HTTP and JSON| B[Controller]
    B --> C[Service]
    C --> D[Repository]
    D --> E[(H2 database)]
```

- **Controller**: receives requests and sends back JSON
- **Service**: holds the rules, for example "answer 404 if the program does not exist"
- **Repository**: reads and writes the database
- **DTOs**: request data is kept separate from the database entities, so a client can never choose an id

## Run it on your computer

You need **Java 25** and **Node.js** (20.19 or newer in version 20, or 22.12 and above).

**1. Start the backend** on http://localhost:8080

```bash
cd backend
./mvnw spring-boot:run
```

On Windows, use `.\mvnw.cmd spring-boot:run`. Two sample programs are added on the first start.

**2. Start the frontend** in a second terminal

```bash
cd frontend
npm install
npm run dev
```

Then open http://localhost:5173.

## API

| Method | Path | What it does | Success |
|---|---|---|---|
| GET | `/programs` | All programs | 200 |
| GET | `/programs/{id}` | One program | 200 |
| GET | `/programs/search?name=push` | Search by name | 200 |
| GET | `/programs/count` | Number of programs | 200 |
| POST | `/programs` | Create a program | 201 |
| POST | `/programs/{id}/exercises` | Add one exercise | 201 |
| PUT | `/programs/{id}` | Replace a program | 200 |
| DELETE | `/programs/{id}` | Delete a program | 204 |

Errors come back as JSON:

```json
{
  "status": 400,
  "message": "Validation failed",
  "errors": { "exercises[0].sets": "Sets must be at least 1" }
}
```

Example requests are in [`backend/requests.http`](backend/requests.http).

## Tests

```bash
cd backend
./mvnw test
```

## What I plan to add

- User accounts and login
- Friends
- Public programs that other people can rate and copy

## Author

Waranyu Chunhachatcharachai, Computer Science student at Mahidol University International College