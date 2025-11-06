# Sequence Stream Application

A Spring Boot onboarding project demonstrating WebSocket streaming and REST API concepts.

## Overview

This application provides:
- **WebSocket Streaming**: Continuously streams sequence numbers with unique random strings to connected clients
- **REST API**: Query endpoints to retrieve sequence data

## Features

### WebSocket Endpoint
- **URL**: `ws://localhost:8080/ws/sequences`
- Automatically streams a new sequence every second
- Each sequence contains:
  - Sequence number (incrementing)
  - Unique random string
  - Timestamp

### REST API Endpoints

1. **Get All Sequences**
   ```
   GET http://localhost:8080/api/sequences
   ```

2. **Get Specific Sequence**
   ```
   GET http://localhost:8080/api/sequences/{sequenceNumber}
   ```

3. **Get Sequence Range**
   ```
   GET http://localhost:8080/api/sequences/range?start={start}&end={end}
   ```

4. **Get Sequence Count**
   ```
   GET http://localhost:8080/api/sequences/count
   ```

## Project Structure

```
src/main/java/com/onboarding/sequencestream/
├── SequenceStreamApplication.java      # Main application class
├── config/
│   └── WebSocketConfig.java           # WebSocket configuration
├── controller/
│   └── SequenceController.java        # REST API controller
├── model/
│   └── SequenceData.java              # Data model
├── service/
│   └── SequenceService.java           # Business logic layer
└── websocket/
    └── SequenceWebSocketHandler.java  # WebSocket handler
```

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Running the Application

### Option 1: Using Maven
```bash
mvn clean install
mvn spring-boot:run
```

### Option 2: Using Java
```bash
mvn clean package
java -jar target/sequence-stream-1.0.0.jar
```

The application will start on `http://localhost:8080`

## Testing the Application

### Test WebSocket Streaming

**Using JavaScript in Browser Console:**
```javascript
const ws = new WebSocket('ws://localhost:8080/ws/sequences');

ws.onopen = () => {
    console.log('Connected to WebSocket');
};

ws.onmessage = (event) => {
    const data = JSON.parse(event.data);
    console.log('Received:', data);
};

ws.onerror = (error) => {
    console.error('WebSocket error:', error);
};

ws.onclose = () => {
    console.log('Disconnected from WebSocket');
};
```

**Using a WebSocket Client Tool:**
- Use tools like [WebSocket King](https://websocketking.com/) or [Postman](https://www.postman.com/)
- Connect to: `ws://localhost:8080/ws/sequences`

### Test REST API

**Using curl:**
```bash
# Get all sequences
curl http://localhost:8080/api/sequences

# Get specific sequence
curl http://localhost:8080/api/sequences/5

# Get sequence range
curl "http://localhost:8080/api/sequences/range?start=1&end=10"

# Get sequence count
curl http://localhost:8080/api/sequences/count
```

**Using a browser:**
- Simply navigate to: `http://localhost:8080/api/sequences`

## Key Concepts Demonstrated

### 1. **Spring Boot Framework**
   - Auto-configuration
   - Dependency injection
   - Component scanning

### 2. **WebSocket Communication**
   - Real-time bidirectional communication
   - Session management
   - Message broadcasting

### 3. **REST API Design**
   - RESTful endpoints
   - HTTP methods (GET)
   - Path variables and query parameters
   - Response entities

### 4. **Service Layer Pattern**
   - Separation of concerns
   - Business logic encapsulation
   - Thread-safe operations

### 5. **Concurrency**
   - Thread-safe data structures (ConcurrentHashMap, AtomicLong)
   - Scheduled task execution
   - WebSocket session management

### 6. **Clean Code Practices**
   - Clear separation of layers
   - Meaningful naming
   - Comprehensive documentation
   - Immutable data models

## Architecture

The application follows a layered architecture:

1. **Presentation Layer**: Controllers and WebSocket handlers
2. **Service Layer**: Business logic and data management
3. **Model Layer**: Data structures and entities

## Thread Safety

The application handles concurrent access through:
- `ConcurrentHashMap` for storing sequences
- `AtomicLong` for sequence counter
- `ConcurrentHashMap.newKeySet()` for WebSocket sessions
- Immutable `SequenceData` model

## Future Enhancements

Potential improvements for learning:
- Add database persistence (JPA/Hibernate)
- Implement authentication/authorization
- Add WebSocket STOMP protocol
- Create a frontend UI
- Add more sophisticated error handling
- Implement REST API pagination
- Add unit and integration tests

## Learning Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring WebSocket Guide](https://spring.io/guides/gs/messaging-stomp-websocket/)
- [Spring REST API Tutorial](https://spring.io/guides/gs/rest-service/)

## License

This is an educational project for onboarding purposes.

