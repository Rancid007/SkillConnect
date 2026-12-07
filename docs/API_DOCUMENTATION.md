# SkillConnect API Documentation

Base URLs:
- Auth: `http://localhost:8081`
- Courses: `http://localhost:8082`
- Enrollments: `http://localhost:8083`

Send the JWT returned by login in this header for protected endpoints:
`Authorization: Bearer <token>`

## Auth Service
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Register a STUDENT (ADMIN only when local admin registration is enabled) |
| POST | `/api/auth/login` | Login and receive JWT |
| GET | `/api/auth/me` | Read current authenticated user |

Register body:
```json
{"name":"Asha Sharma","email":"asha@example.com","password":"Pass1234"}
```
Login body:
```json
{"email":"asha@example.com","password":"Pass1234"}
```

## Course Service
| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| GET | `/api/courses` | Public | List courses |
| GET | `/api/courses/{id}` | Public | Course details |
| GET | `/api/courses/search?keyword=java` | Public | Search title/category |
| POST | `/api/courses` | ADMIN | Add course |
| PUT | `/api/courses/{id}` | ADMIN | Update course |
| DELETE | `/api/courses/{id}` | ADMIN | Delete course |

Course body:
```json
{
  "title":"Java Full Stack",
  "category":"Programming",
  "description":"Core Java, Spring Boot and REST API development.",
  "duration":"8 weeks",
  "trainer":"Rahul Verma",
  "fee":4500.00
}
```

## Enrollment Service
| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/enrollments` | STUDENT | Enroll in a course |
| GET | `/api/enrollments/student/{studentId}` | Same student or ADMIN | View a student's enrollments |

Enroll body:
```json
{"courseId":1}
```

## Standard errors
- `400 Bad Request`: invalid input or duplicate enrollment
- `401 Unauthorized`: missing/invalid token
- `403 Forbidden`: role not permitted
- `404 Not Found`: course/enrollment not found
