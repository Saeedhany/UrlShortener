# URL Shortener API

A RESTful URL Shortener API built with **Java and Spring Boot**. It allows users to create short links, retrieve and delete them, search through existing links, and track the number of visits for each link.

## Features

- **Create Short Links:** Generate short codes for long URLs.
- **Custom Short Codes:** Allow users to provide their own short codes.
- **Retrieve Links:** Retrieve a link using its unique short code.
- **Delete Links:** Delete an existing shortened link.
- **Search Links:** Search for links using partial matches of their short codes.
- **Pagination:** Retrieve links in paginated responses.
- **Sorting:** Display the newest links first.
- **Visit Tracking:** Record visits and increment the click count.
- **Health Check:** Check whether the API is running.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- REST API
- Maven

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/links` | Create a short link |
| `GET` | `/links/{code}` | Retrieve a link by its code |
| `DELETE` | `/links/{code}` | Delete a link |
| `GET` | `/links` | Search and retrieve links with pagination |
| `POST` | `/links/{code}/visits` | Record a visit |
| `GET` | `/health` | Check API health |

## API Documentation

### 1. Create a Short Link

**Endpoint:** `POST /links`

Creates a shortened URL with an automatically generated code or a custom code.

### 2. Retrieve a Link

**Endpoint:** `GET /links/{code}`

Retrieves the details of a shortened URL using its unique code.

**Possible responses:**
- `200 OK` — Link found.
- `404 Not Found` — Link does not exist.

### 3. Delete a Link

**Endpoint:** `DELETE /links/{code}`

Deletes a shortened URL using its code.

**Possible responses:**
- `204 No Content` — Link successfully deleted.
- `404 Not Found` — Link does not exist.

### 4. Search and Pagination

**Endpoint:** `GET /links`

Retrieves all links or searches for links by their short codes.

**Query Parameters:**

| Parameter | Description | Default / Constraint |
|---|---|---|
| `code` | Partial short-code search | Optional |
| `page` | Page number | Starts from 1 |
| `pageSize` | Number of links per page | Maximum 100 |

**Example Request:**

`GET /links?code=docs&page=1&pageSize=10`

**Example Response Structure:**

```json
{
  "links": [
    {
      "id": 1,
      "url": "https://example.com/documentation",
      "code": "docs",
      "clicks": 5,
      "createdAt": "2026-12-08T10:00:00",
      "updatedAt": "2026-12-08T11:00:00"
    }
  ],
  "page": 1,
  "pageSize": 10,
  "total": 1,
  "totalPages": 1
}
```

**Search and Pagination Behavior:**
- If no code is provided, all links are returned.
- Search supports partial matches against the short code.
- Results are sorted by creation date in descending order.
- Page numbering starts from 1.
- Page size must be between 1 and 100.

### 5. Record a Visit

**Endpoint:** `POST /links/{code}/visits`

Records a visit to a shortened link by incrementing its click count by exactly one.

This endpoint records the visit but does not perform a redirect.

**Possible responses:**
- `200 OK` — Visit successfully recorded.
- `404 Not Found` — Link does not exist.

### 6. Health Check

**Endpoint:** `GET /health`

Checks whether the application is running.

**Example Response:**

```json
{
  "status": "ok"
}
```

## Error Handling

The API handles common error scenarios, including:

- Invalid URL input.
- Duplicate short codes.
- Non-existing links.
- Invalid pagination parameters.

Appropriate HTTP status codes are returned to indicate the result of each operation.

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java
- Maven
- A configured database

### Installation

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Navigate to the project directory:

```bash
cd <project-directory>
```

3. Configure your database connection in `application.properties`.

4. Run the application:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The API will be available at:

`http://localhost:8080`

## Project Status

The core URL management functionality, visit tracking, health check, search, and pagination have been implemented.

More improvements and features may be added in future updates.

---

**Built with Java & Spring Boot.**
