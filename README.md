# Auth App — Registration & Login

A simple registration and signup system built with **HTML, CSS, PHP, MySQL, and Docker**.

## Tech stack

- **Frontend:** HTML5, CSS3, Vanilla JavaScript
- **Backend:** PHP (plain, no framework)
- **Database:** MySQL 8.0
- **Containerization:** Docker + Docker Compose

## Pages

- `index.html` — Login page
- `register.html` — Registration / signup page

## API

- `POST /api/register.php` — creates a new user (username, email, password)
- `POST /api/login.php` — authenticates a user (email, password)

## Run with Docker

```bash
# Start MySQL + PHP/Apache
docker compose up -d --build

# Open in browser
# Login:     http://localhost:8081/index.html
# Register:  http://localhost:8081/register.html
# API:       http://localhost:8081/api/register.php
#            http://localhost:8081/api/login.php

# Stop
docker compose down
```

## MySQL credentials (docker-compose)

- Host: `localhost` (mapped `3307` → container `3306`)
- Database: `authdb`
- User: `authuser` / `authpass`
- Root: `rootpass`

The database and `users` table are auto-created from `db/init.sql` on first startup.

## Project structure

```
index.html            # Login page
register.html         # Registration page
style.css             # Shared styles
script.js             # Frontend API calls
api/register.php      # Register endpoint
api/login.php         # Login endpoint
db/init.sql           # MySQL schema (auto-run)
Dockerfile            # PHP + Apache image
docker-compose.yml    # MySQL + App services
```

## Notes

- Passwords are hashed with `password_hash()` / `password_verify()`.
- CORS headers allow local frontend → API calls.
- Duplicate username/email and invalid credentials are handled with JSON errors.
