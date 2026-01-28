# People API - Quarkus Application

A CRUD REST API for managing people, built with Quarkus and Hibernate Panache.

## Prerequisites

- Java 17 or higher
- Maven 3.8+
- PostgreSQL running on localhost:5432
- Database `dhbw` with `people` table created (see `database/aufgaben/day2-ex1.sql`)

## Database Configuration

The application is configured to connect to:
- Host: localhost
- Port: 5432
- Database: dhbw
- Username: admin
- Password: admin

## Running the Application

### Development Mode

```bash
./mvnw quarkus:dev
```

Or with Maven:

```bash
mvn quarkus:dev
```

The application will be available at `http://localhost:8080`

## API Endpoints

### Swagger UI

Access the Swagger UI at: `http://localhost:8080/q/swagger-ui`

The OpenAPI specification is available at: `http://localhost:8080/openapi`

### REST Endpoints

- `GET /api/people` - Get all people
- `GET /api/people/{id}` - Get person by ID
- `POST /api/people` - Create a new person
- `PUT /api/people/{id}` - Update a person
- `DELETE /api/people/{id}` - Delete a person

## API Endpoints - cURL Examples

### 1. Get All People

Retrieves a list of all people from the database.

```bash
curl -X GET http://localhost:8080/api/people \
  -H "Accept: application/json"
```

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "firstName": "Homer",
    "lastName": "Simpson",
    "birthday": "1959-04-20",
    "town": "Springfield",
    "country": "USA",
    "married": "Y"
  },
  {
    "id": 2,
    "firstName": "Peter",
    "lastName": "Parker",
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
curl -X GET http://localhost:8080/api/people/1 \
  -H "Accept: application/json"
```

**Success Response (200 OK):**
```json
{
  "id": 1,
  "firstName": "Homer",
  "lastName": "Simpson",
  "birthday": "1959-04-20",
  "town": "Springfield",
  "country": "USA",
  "married": "Y"
}
```

**Error Response (404 Not Found):**
```bash
curl -X GET http://localhost:8080/api/people/999 \
  -H "Accept: application/json"
```

Response:
```
Person with id 999 not found
```

---

### 3. Create a New Person

Creates a new person. The `id` field is required and must be unique.

```bash
curl -X POST http://localhost:8080/api/people \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "id": 21,
    "firstName": "John",
    "lastName": "Doe",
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
  "firstName": "John",
  "lastName": "Doe",
  "birthday": "1990-01-15",
  "town": "Berlin",
  "country": "Deutschland",
  "married": "N"
}
```

**Error Response - Missing ID (400 Bad Request):**
```bash
curl -X POST http://localhost:8080/api/people \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "birthday": "1990-01-15",
    "town": "Berlin",
    "country": "Deutschland",
    "married": "N"
  }'
```

Response:
```
ID is required
```

**Error Response - Person Already Exists (409 Conflict):**
```bash
curl -X POST http://localhost:8080/api/people \
  -H "Content-Type: application/json" \
  -d '{
    "id": 1,
    "firstName": "John",
    "lastName": "Doe",
    "birthday": "1990-01-15",
    "town": "Berlin",
    "country": "Deutschland",
    "married": "N"
  }'
```

Response:
```
Person with id 1 already exists
```

---

### 4. Update a Person

Updates an existing person. The ID in the URL path identifies the person to update. The request body should not include the `id` field.

```bash
curl -X PUT http://localhost:8080/api/people/1 \
  -H "Content-Type: application/json" \
  -H "Accept: application/json" \
  -d '{
    "firstName": "Homer",
    "lastName": "Simpson",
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
  "firstName": "Homer",
  "lastName": "Simpson",
  "birthday": "1959-04-20",
  "town": "Springfield",
  "country": "USA",
  "married": "Y"
}
```

**Error Response (404 Not Found):**
```bash
curl -X PUT http://localhost:8080/api/people/999 \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "birthday": "1990-01-15",
    "town": "Berlin",
    "country": "Deutschland",
    "married": "N"
  }'
```

Response:
```
Person with id 999 not found
```

---

### 5. Delete a Person

Deletes a person by their ID. Returns 204 No Content on success.

```bash
curl -X DELETE http://localhost:8080/api/people/21 \
  -H "Accept: application/json"
```

**Success Response (204 No Content):**
```
(No response body)
```

**Error Response (404 Not Found):**
```bash
curl -X DELETE http://localhost:8080/api/people/999 \
  -H "Accept: application/json"
```

Response:
```
Person with id 999 not found
```

---

## cURL Examples with Verbose Output

To see detailed request/response information, use the `-v` flag:

```bash
curl -v -X GET http://localhost:8080/api/people
```

To see only the response headers:

```bash
curl -i -X GET http://localhost:8080/api/people
```

To pretty-print JSON responses (requires `jq`):

```bash
curl -X GET http://localhost:8080/api/people | jq
```

