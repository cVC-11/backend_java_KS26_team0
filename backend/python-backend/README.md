# People API - FastAPI Application

A CRUD REST API for managing people, built with FastAPI and SQLAlchemy.

## Prerequisites

- Python 3.9 or higher (Python 3.13+ may require PostgreSQL development libraries)
- PostgreSQL running on localhost:5432
- Database `dhbw` with `people` table created (see `database/aufgaben/day2-ex1.sql`)

### Troubleshooting Installation Issues

#### Python 3.13 Compatibility Issues

Python 3.13 is very new and some packages may not have pre-built wheels yet. If you encounter build errors:

1. **For pydantic-core requiring Rust:**
   - The package tries to build from source if no wheel is available
   - Install Rust: `curl --proto '=https' --tlsv1.2 -sSf https://sh.rustup.rs | sh`
   - Or use Python 3.11 or 3.12 which have better wheel support

2. **For psycopg2-binary issues:**
   You may need to install PostgreSQL development libraries:

   **macOS (using Homebrew):**
   ```bash
   brew install postgresql
   ```

   **Ubuntu/Debian:**
   ```bash
   sudo apt-get update
   sudo apt-get install libpq-dev python3-dev
   ```

   **Fedora/RHEL:**
   ```bash
   sudo dnf install postgresql-devel python3-devel
   ```

3. **Alternative: Use Python 3.11 or 3.12**
   ```bash
   # Using pyenv (recommended)
   pyenv install 3.12.0
   pyenv local 3.12.0
   make install
   ```

After installing dependencies, try installing again:
```bash
make install
```

## Database Configuration

The application is configured to connect to:
- Host: localhost
- Port: 5432
- Database: dhbw
- Username: admin
- Password: admin

You can override these settings by creating a `.env` file:
```
DATABASE_URL=postgresql://admin:admin@localhost:5432/dhbw
```

## Installation

### Using Makefile (Recommended)

The easiest way to set up and run the application is using the provided Makefile:

1. Install dependencies and create virtual environment:
```bash
make install
```

2. Run in development mode (with auto-reload):
```bash
make dev
```

3. Run in production mode:
```bash
make run
```

### Manual Installation

1. Create a virtual environment (recommended):
```bash
python -m venv venv
source venv/bin/activate  # On Windows: venv\Scripts\activate
```

2. Install dependencies:
```bash
pip install -r requirements.txt
```

3. Run the application:
```bash
uvicorn main:app --reload --host 0.0.0.0 --port 8000
```

## Makefile Commands

The Makefile provides several useful commands:

- `make help` - Show all available commands
- `make install` - Create virtual environment and install dependencies
- `make dev` - Run application in development mode (with auto-reload)
- `make run` - Run application in production mode
- `make clean` - Remove virtual environment and cache files
- `make update` - Update all dependencies
- `make install-dev` - Install development dependencies (black, flake8, pytest)
- `make lint` - Lint code with flake8 (if installed)
- `make format` - Format code with black (if installed)
- `make check-env` - Check if virtual environment is activated

The application will be available at `http://localhost:8000`

## API Documentation

### Swagger UI

FastAPI automatically provides Swagger UI at: `http://localhost:8000/docs`

### ReDoc

Alternative API documentation at: `http://localhost:8000/redoc`

### OpenAPI Schema

The OpenAPI JSON schema is available at: `http://localhost:8000/openapi.json`

## API Endpoints

- `GET /api/people` - Get all people
- `GET /api/people/{id}` - Get person by ID
- `POST /api/people` - Create a new person
- `PUT /api/people/{id}` - Update a person
- `DELETE /api/people/{id}` - Delete a person

## API Endpoints - cURL Examples

### 1. Get All People

```bash
curl -X GET http://localhost:8000/api/people \
  -H "Accept: application/json"
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "first_name": "Homer",
    "last_name": "Simpson",
    "birthday": "1959-04-20",
    "town": "Springfield",
    "country": "USA",
    "married": "Y"
  }
]
```

---

### 2. Get Person by ID

```bash
curl -X GET http://localhost:8000/api/people/1 \
  -H "Accept: application/json"
```

**Success Response (200 OK):**
```json
{
  "id": 1,
  "first_name": "Homer",
  "last_name": "Simpson",
  "birthday": "1959-04-20",
  "town": "Springfield",
  "country": "USA",
  "married": "Y"
}
```

**Error Response (404 Not Found):**
```bash
curl -X GET http://localhost:8000/api/people/999 \
  -H "Accept: application/json"
```

Response:
```json
{
  "detail": "Person with id 999 not found"
}
```

---

### 3. Create a New Person

```bash
curl -X POST http://localhost:8000/api/people \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "id": 21,
    "first_name": "John",
    "last_name": "Doe",
    "birthday": "1990-01-15",
    "town": "Berlin",
    "country": "Deutschland",
    "married": "N"
  }'
```

**Success Response (201 Created):**
```json
{
  "id": 21,
  "first_name": "John",
  "last_name": "Doe",
  "birthday": "1990-01-15",
  "town": "Berlin",
  "country": "Deutschland",
  "married": "N"
}
```

**Error Response - Person Already Exists (409 Conflict):**
```bash
curl -X POST http://localhost:8000/api/people \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "first_name": "John",
    "last_name": "Doe",
    "birthday": "1990-01-15",
    "town": "Berlin",
    "country": "Deutschland",
    "married": "N"
  }'
```

Response:
```json
{
  "detail": "Person with id 1 already exists"
}
```

---

### 4. Update a Person

```bash
curl -X PUT http://localhost:8000/api/people/1 \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "first_name": "Homer",
    "last_name": "Simpson",
    "birthday": "1959-04-20",
    "town": "Springfield",
    "country": "USA",
    "married": "Y"
  }'
```

**Success Response (200 OK):**
```json
{
  "id": 1,
  "first_name": "Homer",
  "last_name": "Simpson",
  "birthday": "1959-04-20",
  "town": "Springfield",
  "country": "USA",
  "married": "Y"
}
```

**Error Response (404 Not Found):**
```bash
curl -X PUT http://localhost:8000/api/people/999 \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "John",
    "last_name": "Doe"
  }'
```

Response:
```json
{
  "detail": "Person with id 999 not found"
}
```

---

### 5. Delete a Person

```bash
curl -X DELETE http://localhost:8000/api/people/21 \
  -H "Accept: application/json"
```

**Success Response (204 No Content):**
```
(No response body)
```

**Error Response (404 Not Found):**
```bash
curl -X DELETE http://localhost:8000/api/people/999 \
  -H "Accept: application/json"
```

Response:
```json
{
  "detail": "Person with id 999 not found"
}
```

---

## Project Structure

```
python-backend/
├── main.py           # FastAPI application and routes
├── models.py         # SQLAlchemy database models
├── schemas.py        # Pydantic schemas for request/response validation
├── database.py       # Database connection and session management
├── requirements.txt  # Python dependencies
├── .env              # Environment variables (not in git)
└── README.md         # This file
```

## Development

### Running Tests

You can test the API using the Swagger UI at `http://localhost:8000/docs` or use the cURL examples above.

### Code Style

This project follows PEP 8 style guidelines. You can use tools like `black` and `flake8` for code formatting and linting.

## Differences from Java Backend

- Port: Python backend runs on port 8000 (Java runs on 8080)
- Field naming: Uses snake_case (`first_name`) instead of camelCase (`firstName`)
- Framework: FastAPI instead of Quarkus
- ORM: SQLAlchemy instead of Hibernate Panache

