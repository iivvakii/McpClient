# MCP Client — Spring Boot + DeepSeek + MCP Protocol

**MCP Client** is the client-side component that connects to the **MCP Server** via the **Model Context Protocol (MCP)**
and integrates with an **LLM** (such as DeepSeek or OpenAI).

It enables the LLM to automatically invoke **tools** registered on the MCP Server
through an HTTP-streamable transport layer.

---

## 🧠 Architecture

* **LLM** sends messages to the MCP Client.
* **MCP Client** decides which tool should be invoked on the server.
* **MCP Server** executes the requested action (e.g., creating a book or an author).
* **The result** is returned to the LLM through the MCP Client.

---

## ⚙️ Technology Stack

| Component       | Technology             |
| --------------- | ---------------------- |
| Language        | Java 21                |
| Framework       | Spring Boot 3.5.x      |
| MCP Integration | Spring AI MCP Client   |
| LLM             | DeepSeek (via API key) |
| Transport       | Streamable HTTP        |
| REST API        | Spring WebFlux         |
| Build Tool      | Maven                  |

---

## 📦 Clone the Project

```bash
git clone https://github.com/your-username/mcp-client.git
cd mcp-client
```

---

## 🚀 Running the MCP Client

### 1️⃣ Requirements

* **Java 21+**
* **Maven 3.9+**
* **MCP Server** must be running (at `http://localhost:8080` or via Docker)

---

### 2️⃣ Configure `application.properties`

`src/main/resources/application.properties`:

```properties
spring.application.name=McpClient

server.port=8081

# MCP client configuration
spring.ai.mcp.client.enabled=true
spring.ai.mcp.client.name=my-mcp-client
spring.ai.mcp.client.version=1.0.0
spring.ai.mcp.client.request-timeout=30s
spring.ai.mcp.client.type=SYNC
spring.ai.mcp.client.toolcallback.enabled=true

# MCP server connection
spring.ai.mcp.client.streamable-http.connections.server1.url=http://localhost:8080/api

# DeepSeek (or another LLM)
spring.ai.deepseek.api-key=YOUR_DEEPSEEK_API_KEY
```

> 🔐 Replace `YOUR_DEEPSEEK_API_KEY` with your actual DeepSeek API key.

---

### 3️⃣ Build and Run

```bash
mvn clean package
java -jar target/McpClient-0.0.1-SNAPSHOT.jar
```

After starting, the client will be available on port **8081**.

---

## 🧠 Connecting the LLM

The LLM (e.g., DeepSeek) should be configured to send requests to the MCP Client.

In most cases, the endpoint is:

```
MCP endpoint: http://localhost:8081/chat/ask
```

---

## 💬 Using the REST API

### 🔹 Endpoint

```
POST http://localhost:8081/chat/ask
Content-Type: application/json
```

### 🔹 Example Request

```json
"Create a new book titled 'Dune' and link it to author ID 1"
```

---

## 🔗 Connecting to MCP Server

The client is already configured to communicate with the MCP Server:

```properties
spring.ai.mcp.client.streamable-http.connections.server1.url=http://localhost:8080/api
```

---

## ⚙️ MCP Client Tools

The MCP Client automatically invokes the **tools** exposed by the MCP Server.
Typical operations include:

* `createBook`, `updateBook`, `deleteBook`
* `createAuthor`, `updateAuthor`, `addBooksToAuthor`
* `executeGraphQLQuery` — for querying via the GraphQL API

Each tool is defined on the MCP Server using the `@Tool` annotation.

---

## 🧾 Interactive LLM Query Examples

| LLM Query                                   | Action Triggered           |
| ------------------------------------------- | -------------------------- |
| “Create a new author named ‘Isaac Asimov’”  | Invokes `createAuthor`     |
| “Add author ID 3 to book ID 2”              | Invokes `addAuthorsToBook` |
| “Get me the title and authors of book ID 1” | Uses `executeGraphQLQuery` |

---

## 📚 Useful Links

* 🔗 [Spring AI Documentation](https://docs.spring.io/spring-ai/reference/)
* 🔗 [MCP Specification](https://modelcontextprotocol.io/)
* 🔗 [GraphQL Playground (Server)](http://localhost:8080/graphiql)

---

