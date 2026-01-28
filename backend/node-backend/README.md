# People API - Express.js Application

A CRUD REST API for managing people, built with Express.js and PostgreSQL.

## Prerequisites

- Node.js 18 or higher
- npm or yarn
- PostgreSQL running on localhost:5432
- Database `dhbw` with `people` table created (see `database/aufgaben/day2-ex1.sql`)

## Database Configuration

The application is configured to connect to:
- Host: localhost
- Port: 5432
- Database: dhbw
- Username: admin
- Password: admin

You can override these settings by creating a `.env` file:
```
DB_USER=admin
DB_PASSWORD=admin
DB_HOST=localhost
DB_PORT=5432
DB_NAME=dhbw
PORT=3000
```

## Installation

1. Install dependencies:
```bash
npm install
```

## Running the Application

### Development Mode (with auto-reload)

```bash
npm run dev
```

The application will be available at `http://localhost:3000`

### Production Mode

```bash
npm start
```

## API Endpoints

- `GET /api/people` - Get all people
- `GET /api/people/{id}` - Get person by ID
- `POST /api/people` - Create a new person
- `PUT /api/people/{id}` - Update a person
- `DELETE /api/people/{id}` - Delete a person

### Swagger UI

Access the Swagger UI at: `http://localhost:3000/docs`

The OpenAPI specification is available at: `http://localhost:3000/openapi.json`

## Health Check Endpoints

- `GET /health` - Basic health check
- `GET /db-health` - Database connection check

## API Endpoints - cURL Examples

### 1. Get All People

Retrieves a list of all people from the database.

```bash
curl -X GET http://localhost:3000/api/people \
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
  },
  {
    "id": 2,
    "first_name": "Peter",
    "last_name": "Parker",
    "birthday": "1994-01-31",
    "town": "New York",
    "country": "USA",
    "married": "N"
  }
]
```

---

### 2. Get Person by ID

Retrieves a specific person by their ID.

```bash
curl -X GET http://localhost:3000/api/people/1 \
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
curl -X GET http://localhost:3000/api/people/999 \
  -H "Accept: application/json"
```

Response:
```json
{
  "error": "Person with id 999 not found"
}
```

---

### 3. Create a New Person

Creates a new person. The `id` field is required and must be unique.

```bash
curl -X POST http://localhost:3000/api/people \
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

**Error Response - Missing ID (400 Bad Request):**
```bash
curl -X POST http://localhost:3000/api/people \
  -H "Content-Type: application/json" \
  -d '{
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
  "error": "Validation error: \"id\" is required"
}
```

**Error Response - Person Already Exists (409 Conflict):**
```bash
curl -X POST http://localhost:3000/api/people \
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
  "error": "Person with id 1 already exists"
}
```

---

### 4. Update a Person

Updates an existing person. The ID in the URL path identifies the person to update. The request body should not include the `id` field.

```bash
curl -X PUT http://localhost:3000/api/people/1 \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "first_name": "Bart",
    "last_name": "Simpson",
    "birthday": "1979-04-20",
    "town": "Springfield",
    "country": "USA",
    "married": "N"
  }'
```

**Success Response (200 OK):**
```json
{
  "id": 1,
  "first_name": "Bart",
  "last_name": "Simpson",
  "birthday": "1979-04-20",
  "town": "Springfield",
  "country": "USA",
  "married": "N"
}
```

**Error Response (404 Not Found):**
```bash
curl -X PUT http://localhost:3000/api/people/999 \
  -H "Content-Type: application/json" \
  -d '{
    "first_name": "John",
    "last_name": "Doe"
  }'
```

Response:
```json
{
  "error": "Person with id 999 not found"
}
```

---

### 5. Delete a Person

Deletes a person by ID.

```bash
curl -X DELETE http://localhost:3000/api/people/1 \
  -H "Accept: application/json"
```

**Success Response (204 No Content):**
```
(No response body)
```

**Error Response (404 Not Found):**
```bash
curl -X DELETE http://localhost:3000/api/people/999 \
  -H "Accept: application/json"
```

Response:
```json
{
  "error": "Person with id 999 not found"
}
```

---

## Project Structure

```
node-backend/
├── index.js                 # Main application entry point
├── package.json            # Project dependencies and scripts
├── README.md               # This file
├── .env                    # Environment configuration (not committed)
└── src/
    ├── db.js              # Database pool configuration
    ├── models.js          # Person model with database operations
    ├── schemas.js         # Validation schemas using Joi
    └── routes/
        └── people.js      # People API endpoints
```

## Development

### Scripts

- `npm start` - Run the application in production mode
- `npm run dev` - Run the application in development mode with auto-reload
- `npm test` - Run tests (not configured yet)

## Error Handling

All errors are returned in JSON format:

```json
{
  "error": "Error message describing what went wrong"
}
```

Common HTTP status codes used:
- `200 OK` - Successful GET, PUT request
- `201 Created` - Successful POST request
- `204 No Content` - Successful DELETE request
- `400 Bad Request` - Validation error
- `404 Not Found` - Resource not found
- `409 Conflict` - Resource already exists (duplicate ID)
- `500 Internal Server Error` - Unexpected server error
