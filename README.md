# SkillConnect – Online Training Course Registration Platform

A moderate-level full-stack capstone built to match the supplied Wipro project brief.

## Technology
- Frontend: React + Vite
- Backend: Java 17, Spring Boot 3, Spring Data JPA
- Microservices: Auth Service (supporting service), Course Service, Enrollment Service
- Database: MySQL
- Service-to-service communication: REST
- Authentication: JWT with STUDENT and ADMIN roles

## Project structure
```
SkillConnect/
├── frontend/                 React application
├── backend/
│   ├── auth-service/         Registration, login, JWT
│   ├── course-service/       Course CRUD and search
│   └── enrollment-service/   Enrollments and student history
├── database/schema.sql
├── docs/API_DOCUMENTATION.md
└── docs/TEST_PLAN.md
```

## Prerequisites
- Java 17+
- Maven 3.9+
- Node.js 18+
- MySQL 8+

## 1. Create the database
Run `database/schema.sql` in MySQL Workbench or the MySQL command line.

The application uses three schemas: `skillconnect_auth`, `skillconnect_courses`, and `skillconnect_enrollments`.

## 2. Configure backend database credentials
The defaults are:
- host: `localhost:3306`
- username: `root`
- password: `root`

Change these values in each service's `src/main/resources/application.yml` or set environment variables:
- `DB_USERNAME`
- `DB_PASSWORD`

## 3. Start the backend services
Open three terminals from the `backend` folder:

Terminal 1:
```
cd auth-service
mvn spring-boot:run
```
Auth service: http://localhost:8081

Terminal 2:
```
cd course-service
mvn spring-boot:run
```
Course service: http://localhost:8082

Terminal 3:
```
cd enrollment-service
mvn spring-boot:run
```
Enrollment service: http://localhost:8083

## 4. Start the frontend
```
cd frontend
npm install
npm run dev
```
Open http://localhost:5173

## Demo accounts
Create an account using the Register screen. The first account is a STUDENT.
To create an ADMIN account for a local classroom demo, set `ALLOW_ADMIN_REGISTRATION=true` in the Auth Service environment and choose ADMIN on registration. Keep this disabled in a public deployment. Alternatively, update a user's role directly in the `skillconnect_auth.users` table after registering.

Default demo configuration is intentionally local-development only. Change JWT secrets and database credentials before deployment.

## Main user flow
Student: Register/Login → Browse Courses → Search → Course Details → Enroll → My Enrollments

Admin: Login → Admin Dashboard → Add/Update/Delete Course → View Courses

## Notes
- Enrollment Service calls Course Service to verify that a course exists before saving an enrollment.
- Course management endpoints require an ADMIN token.
- Student enrollment endpoints require a STUDENT token.
- The project intentionally avoids Kafka, Kubernetes, service discovery, payment gateways, and other advanced patterns excluded by the brief.
