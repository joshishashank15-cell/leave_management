# Employee Leave Management System

A REST API to manage employee leave requests.

## Tech stack
Java 21, Spring Boot, Spring Data JPA, MySQL, Maven

## Features
- Add and view employees (20 leave days each)
- Apply for leave
- Approve or reject requests
- Blocks overlapping leaves
- Checks leave balance, and deducts it on approval

## API
| Method | URL | Purpose |
|---|---|---|
| GET, POST | /employees | View or add employees |
| GET, POST | /leaves | View or apply for leave |
| PUT | /leaves/{id}/approve | Approve leave |
| PUT | /leaves/{id}/reject | Reject leave |

## How to run
1. Create a MySQL database: `leave_db`
2. Create `secret.properties` in the project folder with `DB_PASSWORD=your_password`
3. Run `LeaveApplication.java`
