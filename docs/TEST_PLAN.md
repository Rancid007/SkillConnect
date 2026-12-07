# SkillConnect Test Plan

## Backend API checks
1. Course API: GET `/api/courses` returns a list (empty list is valid initially).
2. Course API: POST `/api/courses` without an ADMIN token is rejected with 401/403.
3. Enrollment API: POST `/api/enrollments` for a nonexistent course returns a client error.
4. Auth API: register a new user, then login with the same credentials and verify a JWT is returned.
5. Enrollment API: enroll a student in a valid course and verify it appears in My Enrollments.

## Frontend validation
- Name is required during registration.
- Email must be valid.
- Password must contain at least 6 characters.
- Course title, category and fee are required for course creation.
- Forms display success and error messages.

## Suggested demonstration
1. Register as a student and log in.
2. Browse and search courses.
3. Log out, register/login as ADMIN in local demo mode.
4. Add a course.
5. Log in as student and enroll.
6. Open My Enrollments and show the saved enrollment.
