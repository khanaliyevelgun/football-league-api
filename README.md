# Football League API

A production-grade RESTful backend API for managing football leagues, teams and players.
Built with Spring Boot and secured with JWT authentication.

## Tech Stack

- Java 21
- Spring Boot 4.0
- Spring Security + JWT
- PostgreSQL
- Hibernate JPA
- Liquibase
- Docker

## Features

- JWT Authentication & Role-based Authorization (ADMIN/USER)
- League, Team and Player CRUD operations
- Pagination on all list endpoints
- Input validation with Jakarta annotations
- Global exception handling with structured error responses
- Database migrations with Liquibase
- Fully containerized with Docker and Docker Compose

## Getting Started

### Prerequisites
- Docker Desktop installed and running

### Run with Docker
git clone https://github.com/yourusername/football-league-api
cd football-league-api
cp application-example.yaml src/main/resources/application.yaml
docker compose up --build

App runs on: http://localhost:8080

## API Endpoints

### Auth
| Method | Endpoint | Access |
|--------|----------|--------|
| POST | /api/auth/register | Public |
| POST | /api/auth/login | Public |

### Leagues
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /api/leagues | Public |
| GET | /api/leagues/{id} | Public |
| POST | /api/leagues | ADMIN |
| PUT | /api/leagues/{id} | ADMIN |
| DELETE | /api/leagues/{id} | ADMIN |

### Teams
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /api/teams | Public |
| GET | /api/teams/{id} | Public |
| GET | /api/teams/leagues/{leagueId} | Public |
| POST | /api/teams | ADMIN |
| PUT | /api/teams/{id} | ADMIN |
| DELETE | /api/teams/{id} | ADMIN |

### Players
| Method | Endpoint | Access |
|--------|----------|--------|
| GET | /api/players | Public |
| GET | /api/players/{id} | Public |
| GET | /api/players/teams/{teamId} | Public |
| POST | /api/players | ADMIN |
| PUT | /api/players/{id} | ADMIN |
| DELETE | /api/players/{id} | ADMIN |

## Authentication

Register and login to get a JWT token, then include it in requests:
Authorization: Bearer <your_token>

Only ADMIN users can create, update or delete data.