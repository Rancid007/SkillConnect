# Project Summary – SkillConnect

## Project title
SkillConnect – Online Training Course Registration Platform

## Objective
Build a moderate-level full-stack application where students can browse available training courses, search by name or category, view course details, register/enroll, and review their enrollments. Administrators can manage the course catalogue.

## Technology stack
- React JS frontend
- Java 17 and Spring Boot backend
- Spring Data JPA
- MySQL
- REST API integration
- JWT-based authentication with STUDENT and ADMIN roles

## Main modules
1. **Auth Service:** student/admin registration for local demonstration, login, password hashing and JWT generation.
2. **Course Service:** add, update, delete, list, retrieve and search courses.
3. **Enrollment Service:** validate a course through a REST call to Course Service, prevent duplicate enrollments, and list a student's enrollments.
4. **React Frontend:** login/register, course listing, search, course details, enrollment, My Enrollments and Admin Dashboard.

## Database
Three MySQL schemas are used:
- `skillconnect_auth` – users
- `skillconnect_courses` – courses
- `skillconnect_enrollments` – enrollments

Spring Data JPA creates/updates the tables at service startup.

## Security
Passwords are stored using BCrypt. Login returns a JWT. Course creation, update and deletion require ADMIN. Enrollment creation requires STUDENT. Students can retrieve only their own enrollment history; ADMIN can view any student's history.

## Expected demonstration
Register/login as a student, browse and search courses, enroll in a course, and show the saved record in My Enrollments. Then log in as an administrator and demonstrate course creation, update and deletion.

## Scope
The solution follows the spreadsheet's moderate scope. Kafka, Kubernetes, distributed tracing, complex service discovery, payment gateway integration and real email/SMS are not included.
