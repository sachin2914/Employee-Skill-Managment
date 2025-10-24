# Employee Skill Microservices (Local Dev)

This is a lightweight scaffold of microservices for local development.

Services:
- gateway-service (port 8085)
- auth-service (port 8081)
- profile-service (port 8082)
- skill-service (port 8083)
- PostgreSQL (port 5432)

Run:
```
docker-compose up --build
```

Auth endpoints (through gateway):
- POST http://localhost:8085/api/auth/register
- POST http://localhost:8085/api/auth/login

Skill endpoints:
- GET http://localhost:8085/api/skill
- POST http://localhost:8085/api/skill

Profile endpoints:
- GET http://localhost:8085/api/profile
- POST http://localhost:8085/api/profile
