# URL Shortener MCP Server

A **Model Context Protocol (MCP)** server for URL shortening, built with **Java, Spring Boot, and Spring AI**. It exposes URL management capabilities as MCP tools so AI assistants (such as Claude Desktop) can create short links, retrieve and delete them, search existing links, and track visits over `STDIO`.

## Features

- **Create Short Links:** Generate short codes for long URLs (with deduplication if the URL already exists).
- **Custom Short Codes:** Allow providing custom short codes (`3–20` lowercase alphanumeric characters or hyphens).
- **Retrieve Links:** Fetch link details using its unique short code.
- **Delete Links:** Delete an existing shortened link by its short code.
- **Search Links:** Search for links using partial matches on their short codes.
- **Pagination:** Retrieve links in paginated responses.
- **Sorting:** Display the newest links first (`createdAt` descending).
- **Visit Tracking:** Record visits and increment the click count.
- **Health Check:** Verify that the MCP server is running.

## Tech Stack

- Java 21+
- Spring Boot 4.2.0
- Spring AI MCP Server (`2.1.0`, `STDIO` transport)
- Spring Data JPA & Hibernate
- MySQL (with Docker Compose support)
- Maven

## MCP Tools

**Server Name:** `saeedMCP` (`v1.0.0`)

| Tool Name | Parameters | Description |
|---|---|---|
| `createLink` | `request` (`url`, optional `code`) | Create a short link |
| `retrieveLink` | `code` | Retrieve a link by its code |
| `DeleteLink` | `code` | Delete a link by its code |
| `searchLinks` | `code` (optional), `page`, `pageSize` | Search and retrieve links with pagination |
| `recordVisit` | `code` | Increment the visit count for a link |
| `checkHealth` | — | Check server health |

## Tool Documentation

### 1. Create a Short Link

**Tool:** `createLink`

Creates a shortened URL with an automatically generated code or an optional custom code. If the same URL already exists, the existing link record is returned.

**Input Parameters (`CreateLinkRequest`):**

| Field | Type | Required | Constraints |
|---|---|---|---|
| `url` | `String` | Yes | Valid URL, non-blank, max 2048 characters |
| `code` | `String` | No | 3–20 characters, lowercase letters, numbers, and hyphens (`^[a-z0-9]+(-[a-z0-9]+)*$`) |

### 2. Retrieve a Link

**Tool:** `retrieveLink`

Retrieves the details of a shortened URL using its unique `code`.

**Possible outcomes:**
- Returns the link details (`RetrieveLinkResponse`) if found.
- Fails with `UrlNotFoundException` if the code does not exist.

### 3. Delete a Link

**Tool:** `DeleteLink`

Deletes a shortened URL using its `code`.

**Possible outcomes:**
- Deletes the link if it exists.
- Fails with `UrlNotFoundException` if the code does not exist.

### 4. Search and Pagination

**Tool:** `searchLinks`

Retrieves all links or searches for links by partial match on their short codes.

**Parameters:**

| Parameter | Type | Description | Default / Constraint |
|---|---|---|---|
| `code` | `String` | Partial short-code search | Optional |
| `page` | `int` | Page number | Starts from `1` |
| `pageSize` | `int` | Number of links per page | `1` to `100` |

**Example Response Structure:**

```json
{
  "links": [
    {
      "id": "550e8400-e29b-41d4-a716-446655440000",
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
- If no `code` is provided (or it is blank), all links are returned.
- Search supports partial matches against the short code.
- Results are sorted by `createdAt` in descending order.
- Page numbering starts from `1`.
- Page size must be between `1` and `100`.

### 5. Record a Visit

**Tool:** `recordVisit`

Records a visit to a shortened link by incrementing its `clicks` count by exactly one.

**Possible outcomes:**
- Returns the updated `VisitsDto` with the new click count.
- Fails with `UrlNotFoundException` if the code does not exist.

### 6. Health Check

**Tool:** `checkHealth`

Checks whether the MCP server is running and responsive.

**Example Response:**

```json
{
  "status": "ok"
}
```

## Error Handling

The service layer handles common error scenarios, including:

- Duplicate custom short codes (`SlugIsAlreadyInUse`).
- Non-existing short codes (`UrlNotFoundException`).
- Short code generation exhaustion (`CodeGenerationFailedException`).
- Invalid URLs and pagination constraints.

## Getting Started

### Prerequisites

Make sure you have the following installed:

- Java 21 or higher
- Maven
- MySQL 8.4 (or Docker / Docker Compose using the included `compose.yaml`)

### Installation & Build

1. Clone the repository and switch to the MCP branch:

```bash
git clone <repository-url>
cd <project-directory>
git checkout <mcp-branch>
```

2. Start the MySQL database:

```bash
docker compose up -d
```

3. Verify your database and MCP settings in `src/main/resources/application.properties`:

```properties
spring.main.web-application-type=none
spring.main.banner-mode=off
spring.ai.mcp.server.stdio=true
spring.ai.mcp.server.name=saeedMCP
spring.ai.mcp.server.version=1.0.0

# Keep stdout clean for MCP JSON-RPC communication
logging.pattern.console=
logging.file.name=logs/mcp.log
```

4. Build the executable JAR:

```bash
./mvnw clean package -DskipTests
```

On Windows:

```bash
mvnw.cmd clean package -DskipTests
```

### Connecting to Claude Desktop

Add the server to your `claude_desktop_config.json` (ensure MySQL is running first):

```json
{
  "mcpServers": {
    "saeedMCP": {
      "command": "java",
      "args": [
        "-jar",
        "/absolute/path/to/UrlShortener/target/UrlShortener-0.0.1-SNAPSHOT.jar"
      ]
    }
  }
}
```

> **Note:** On Windows, if your default `java` in `PATH` points to an older version, use the full path to your JDK 21+ `java.exe`. Restart Claude Desktop after saving the config.

## Project Status

The MCP server exposes URL creation, retrieval, deletion, visit tracking, health check, search, and pagination tools over `STDIO`.

More improvements and features may be added in future updates.

---

**Built with Java, Spring Boot & Spring AI MCP.**