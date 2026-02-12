# Transport Management System

A RESTful API for managing buses, passengers, and transport services built with Spring Boot and MongoDB.

## Technologies Used
- Java 17
- Spring Boot 3.x
- Spring Web
- Spring Data MongoDB
- Maven
- Lombok

## Prerequisites
- Java 17 or higher
- MongoDB (running on localhost:27017)
- Maven 3.6+

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd transport-management-system
```

### 2. Start MongoDB
```bash
# macOS
brew services start mongodb-community

# Linux
sudo systemctl start mongodb

# Windows
# Start MongoDB service from Services
```

### 3. Build the Project
```bash
mvn clean install
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Buses
- `GET /api/v1/buses` - Get all buses
- `GET /api/v1/buses/{id}` - Get bus by ID
- `POST /api/v1/buses` - Create new bus
- `PUT /api/v1/buses/{id}` - Update bus
- `DELETE /api/v1/buses/{id}` - Delete bus
- `GET /api/v1/buses/active` - Get active buses
- `GET /api/v1/buses/search?driverName={name}` - Search by driver name

### Passengers
- `GET /api/v1/passengers` - Get all passengers
- `GET /api/v1/passengers/{id}` - Get passenger by ID
- `POST /api/v1/passengers` - Create new passenger
- `PUT /api/v1/passengers/{id}` - Update passenger
- `DELETE /api/v1/passengers/{id}` - Delete passenger
- `GET /api/v1/passengers/search/name?name={name}` - Search by name
- `GET /api/v1/passengers/filter/age?minAge=X&maxAge=Y` - Filter by age

### Transport Services
- `GET /api/v1/transport-services` - Get all services
- `GET /api/v1/transport-services/{id}` - Get service by ID
- `POST /api/v1/transport-services` - Create new service
- `PUT /api/v1/transport-services/{id}` - Update service
- `DELETE /api/v1/transport-services/{id}` - Delete service
- `GET /api/v1/transport-services/active` - Get active services
- `GET /api/v1/transport-services/search/route?source=X&destination=Y` - Search by route
- `POST /api/v1/transport-services/{serviceId}/book/{passengerId}` - Book ticket

## Web Interface
Access the web interface at: `http://localhost:8080/index.html`

## Testing
Use Postman, cURL, or the built-in web interface to test the API endpoints.

Example cURL request:
```bash
curl -X GET http://localhost:8080/api/v1/buses
```

## Project Structure
```
src/
├── main/
│   ├── java/com/transport/
│   │   ├── controller/      # REST controllers
│   │   ├── model/           # Entity classes
│   │   ├── repository/      # MongoDB repositories
│   │   ├── service/         # Business logic
│   │   ├── exception/       # Exception handling
│   │   └── config/          # Configuration classes
│   └── resources/
│       ├── application.properties
│       └── static/
│           └── index.html
└── test/
```

## License
MIT License
