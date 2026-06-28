# Vehicle Service Reminder System (Backend)

Welcome to the backend service of the **Vehicle Service Reminder System**. This application is built using Spring Boot, JPA, Hibernate, and supports PostgreSQL and H2 databases. It provides endpoints to manage vehicles, log service histories, calculate next service due dates/mileage, track overall service costs, and check metrics via a dashboard.

---

## Table of Contents
1. [Tech Stack](#tech-stack)
2. [Core Workflow & Business Logic](#core-workflow--business-logic)
3. [Database Configuration](#database-configuration)
4. [API Endpoints Reference](#api-endpoints-reference)
   - [Dashboard & Statistics](#1-dashboard--statistics)
   - [Vehicle Management](#2-vehicle-management)
   - [Service Record Management](#3-service-record-management)
5. [Error Handling](#error-handling)
6. [How to Run](#how-to-run)
   - [Prerequisites](#prerequisites)
   - [Configuration](#configuration)
   - [Build and Run Commands](#build-and-run-commands)

---

## Tech Stack

*   **Language:** Java 17
*   **Framework:** Spring Boot 3.3.0 (with Web, Data JPA, Validation starters)
*   **Database:** PostgreSQL (production-ready) / H2 (in-memory, for testing)
*   **Build Tool:** Maven 3+

---

## Core Workflow & Business Logic

The system automates the tracking of service intervals based on both **time (dates)** and **usage (mileage)**:

1.  **Vehicle Creation & First Service:**
    When adding a new vehicle, if `firstServiceCost` is provided (greater than `0.0`), the system automatically logs an initial `REGULAR` service record. 
    *   **Service Date:** Purchase date (or today if not specified).
    *   **Mileage at Service:** `0`.
    *   **Next Service Date:** Automatically scheduled for **6 months** after the service date.
    *   **Next Service Mileage:** Automatically set to **5,000 miles/km**.

2.  **Recording a Service History:**
    When you add a service record using `POST /api/vehicles/{vehicleId}/service`:
    *   The vehicle's `serviceInformed` flag is reset to `false`.
    *   If the mileage recorded in the service (`mileageAtService`) is higher than the vehicle's currently saved mileage, the vehicle's `currentMileage` is automatically updated to match it.

3.  **Quick Complete Service:**
    Allows completing the service cycle instantly. It creates a `REGULAR` service record for today with:
    *   **Service Cost:** `0.0`
    *   **Mileage at Service:** Vehicle's current mileage.
    *   **Next Service Date:** Today + **6 months**.
    *   **Next Service Mileage:** Vehicle's current mileage + **5,000**.
    *   Resets the `serviceInformed` flag to `false`.

4.  **Service Status States:**
    Each vehicle is evaluated dynamically and assigned one of the following statuses:
    *   `OVERDUE`: The next service date is in the past.
    *   `DUE_BY_MILEAGE`: The vehicle's `currentMileage` is greater than or equal to the scheduled `nextServiceMileage` from its latest service record.
    *   `DUE_THIS_WEEK`: The next service date falls between today and the next 7 days.
    *   `OK`: The next service date is in the future, current mileage is below the next service mileage, and it is not due within the current week.

---

## Database Configuration

The application profile configuration is located at [application.properties](file:///c:/Users/ashri/SpringNew/Service_Manager/Service_Manage_Backend/src/main/resources/application.properties). You can configure the system to use PostgreSQL or H2 Database.

### Option 1: PostgreSQL (Default)
By default, the application is set to connect to a PostgreSQL database named `vehicle_service_reminder`. Ensure PostgreSQL is running on `localhost:5432` with the credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/vehicle_service_reminder
spring.datasource.username=postgres
spring.datasource.password=1234
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### Option 2: In-Memory H2 Database
For testing without setting up PostgreSQL, edit `application.properties` to uncomment H2 configuration and comment out PostgreSQL configuration:
```properties
spring.datasource.url=jdbc:h2:mem:vehicle_service_reminder;DB_CLOSE_DELAY=-1
spring.datasource.username=sa
spring.datasource.password=
spring.datasource.driver-class-name=org.h2.Driver
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
```

---

## API Endpoints Reference

### 1. Dashboard & Statistics

#### Get Dashboard Metrics
*   **Endpoint:** `GET /api/dashboard`
*   **Description:** Fetch basic dashboard metrics.
*   **Response Sample:**
    ```json
    {
      "totalVehicles": 12,
      "dueThisWeek": 2,
      "overdue": 3,
      "recentlyServiced": 5,
      "totalServiceCost": 1540.50
    }
    ```

#### Get Most Serviced Vehicle
*   **Endpoint:** `GET /api/statistics/most-serviced` (also supports `/statistics/most-serviced`)
*   **Description:** Returns the vehicle details with the highest number of service records.
*   **Response:** `VehicleResponse` JSON (refer below).

#### Get Highest Cost Service
*   **Endpoint:** `GET /api/statistics/highest-cost` (also supports `/statistics/highest-cost`)
*   **Description:** Returns the single service record that cost the most.
*   **Response:** `ServiceResponse` JSON (refer below).

#### Get Average Service Cost
*   **Endpoint:** `GET /api/statistics/average-cost` (also supports `/statistics/average-cost`)
*   **Description:** Calculates and returns the average service cost across all records.
*   **Response:** `Double` (e.g. `245.50`)

#### Get Total Service Cost
*   **Endpoint:** `GET /api/statistics/total-cost` (also supports `/statistics/total-cost`)
*   **Description:** Returns the sum of all service records' costs.
*   **Response:** `Double` (e.g. `2946.00`)

---

### 2. Vehicle Management

#### Add a Vehicle
*   **Endpoint:** `POST /api/vehicles`
*   **Request Body:** `VehicleRequest` (JSON)
    ```json
    {
      "vehicleNumber": "KA-01-ME-1234",
      "ownerName": "John Doe",
      "ownerPhone": "+919876543210",
      "ownerEmail": "john.doe@example.com",
      "brand": "Toyota",
      "model": "Corolla",
      "fuelType": "PETROL", // PETROL, DIESEL, ELECTRIC, CNG
      "currentMileage": 15000,
      "garageName": "Downtown Motors",
      "purchaseDate": "2024-01-15",
      "firstServiceCost": 150.00
    }
    ```
*   **Response Sample (`201 Created`):** `VehicleResponse` JSON
    ```json
    {
      "id": 1,
      "vehicleNumber": "KA-01-ME-1234",
      "ownerName": "John Doe",
      "ownerPhone": "+919876543210",
      "ownerEmail": "john.doe@example.com",
      "brand": "Toyota",
      "model": "Corolla",
      "fuelType": "PETROL",
      "currentMileage": 15000,
      "garageName": "Downtown Motors",
      "purchaseDate": "2024-01-15",
      "createdAt": "2026-06-28T12:00:00",
      "lastServiceDate": "2024-01-15",
      "nextServiceDate": "2024-07-15",
      "nextServiceMileage": 5000,
      "serviceStatus": "OVERDUE",
      "serviceInformed": false,
      "firstServiceCost": 150.00
    }
    ```

#### Get All Vehicles (Paginated)
*   **Endpoint:** `GET /api/vehicles`
*   **Query Parameters:**
    *   `page`: Page index (default: `0`)
    *   `size`: Items per page (default: `10`)
    *   `sort`: Sort criteria (e.g. `nextServiceDate,asc` or `nextServiceDate,desc`)
*   **Response:** Spring `Page<VehicleResponse>` JSON.

#### Get Vehicle by ID
*   **Endpoint:** `GET /api/vehicles/{id}`
*   **Response:** `VehicleResponse` JSON.

#### Update a Vehicle
*   **Endpoint:** `PUT /api/vehicles/{id}`
*   **Request Body:** `VehicleRequest` (JSON)
*   **Response:** `VehicleResponse` JSON.

#### Delete a Vehicle
*   **Endpoint:** `DELETE /api/vehicles/{id}`
*   **Response:** `204 No Content`

#### Update Current Mileage
*   **Endpoint:** `PUT /api/vehicles/{id}/mileage`
*   **Request Body:**
    ```json
    {
      "currentMileage": 16500
    }
    ```
*   **Response:** `VehicleResponse` JSON.

#### Mark as Informed
*   **Endpoint:** `PUT /api/vehicles/{id}/informed`
*   **Description:** Flags that the owner has been notified of the service reminder (`serviceInformed = true`).
*   **Response:** `VehicleResponse` JSON.

#### Quick Complete Service
*   **Endpoint:** `POST /api/vehicles/{id}/quick-complete`
*   **Description:** Completes the service workflow immediately with a cost of 0.0, resetting due status for another 6 months / 5,000 miles.
*   **Response:** `VehicleResponse` JSON.

#### Get Vehicles Due This Week
*   **Endpoint:** `GET /api/vehicles/due-this-week`
*   **Response:** List of `VehicleResponse` JSON.

#### Get Overdue Vehicles
*   **Endpoint:** `GET /api/vehicles/overdue`
*   **Response:** List of `VehicleResponse` JSON.

#### Get Vehicles Due By Mileage
*   **Endpoint:** `GET /api/vehicles/due-by-mileage`
*   **Response:** List of `VehicleResponse` JSON.

#### Get Vehicles by Garage Name
*   **Endpoint:** `GET /api/vehicles/garage/{garageName}`
*   **Response:** List of `VehicleResponse` JSON.

#### Search Vehicles
*   **Endpoint:** `GET /api/vehicles/search`
*   **Query Parameters:** (At least one parameter is optional)
    *   `number` (e.g. `?number=KA-01`)
    *   `owner` (e.g. `?owner=John`)
*   **Response:** List of `VehicleResponse` JSON.

---

### 3. Service Record Management

#### Add a Service Record
*   **Endpoint:** `POST /api/vehicles/{vehicleId}/service`
*   **Request Body:** `ServiceRequest` (JSON)
    ```json
    {
      "serviceDate": "2026-06-28",
      "nextServiceDate": "2026-12-28",
      "mileageAtService": 16200,
      "nextServiceMileage": 21200,
      "serviceCost": 250.00,
      "serviceType": "FULL_SERVICE", // REGULAR, FULL_SERVICE, OIL_CHANGE, EMERGENCY_REPAIR
      "remarks": "Replaced brake pads and changed engine oil."
    }
    ```
*   **Response Sample (`201 Created`):** `ServiceResponse` JSON
    ```json
    {
      "id": 2,
      "vehicleId": 1,
      "serviceDate": "2026-06-28",
      "nextServiceDate": "2026-12-28",
      "mileageAtService": 16200,
      "nextServiceMileage": 21200,
      "serviceCost": 250.00,
      "serviceType": "FULL_SERVICE",
      "remarks": "Replaced brake pads and changed engine oil."
    }
    ```

#### Get Service History
*   **Endpoint:** `GET /api/vehicles/{vehicleId}/history`
*   **Description:** Get all service logs for a vehicle, sorted by service date descending.
*   **Response:** List of `ServiceResponse` JSON.

#### Get Last Service Record
*   **Endpoint:** `GET /api/vehicles/{vehicleId}/last-service`
*   **Response:** `ServiceResponse` JSON.

---

## Error Handling

Standardized API error responses are returned when operations fail.

### Structure of Error Response:
```json
{
  "timestamp": "2026-06-28T17:33:53.456",
  "status": 404,
  "error": "Not Found",
  "message": "Vehicle not found with id 99"
}
```

### Validation Error Details:
For `400 Bad Request` validation errors (e.g. missing required field), the response includes a `details` object mapping field names to errors:
```json
{
  "timestamp": "2026-06-28T17:33:53.456",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": {
    "vehicleNumber": "Vehicle number is required",
    "ownerEmail": "Invalid email format"
  }
}
```

---

## How to Run

### Prerequisites
1.  **Java JDK 17** installed and configured in your environment.
2.  **Maven** installed (or use the maven wrapper if available).
3.  **PostgreSQL** (if running the default database option). Make sure a database named `vehicle_service_reminder` exists.

### Configuration
1.  Open [application.properties](file:///c:/Users/ashri/SpringNew/Service_Manager/Service_Manage_Backend/src/main/resources/application.properties) and update your database credentials (`username`, `password`, `url`) if they differ from the defaults.
2.  Alternatively, uncomment the H2 setup in `application.properties` to run with an in-memory database.

### Build and Run Commands

Navigate to the project root directory where `pom.xml` is located:

#### 1. Running the App directly via Maven
```bash
mvn spring-boot:run
```

#### 2. Packaging and Running Jar
Build the package:
```bash
mvn clean package
```
This produces a jar in the `target` folder. Execute it:
```bash
java -jar target/service-manager-0.0.1-SNAPSHOT.jar
```

The application will start on port `8080`. You can verify it by sending a GET request to `http://localhost:8080/api/dashboard`.
