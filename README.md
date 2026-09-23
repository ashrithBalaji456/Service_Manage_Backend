<div align="center">

# 🚗 Service Manager

### Intelligent Vehicle Maintenance Tracking, Service Scheduling & Cost Analytics Platform

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&size=22&pause=1000&center=true&vCenter=true&width=1100&lines=Track+Vehicles.+Predict+Service+Needs.+Reduce+Breakdowns.;Date-Based+%2B+Mileage-Based+Maintenance+Intelligence;Spring+Boot+%2B+PostgreSQL+%2B+React+%2B+Vite;Service+History+%2B+Cost+Analytics+%2B+Smart+Status+Engine;From+Vehicle+Registration+to+Complete+Maintenance+History." alt="Typing SVG" />

<br/>

<img src="https://img.shields.io/badge/Java-17-orange?logo=openjdk" />
<img src="https://img.shields.io/badge/Spring_Boot-3.3.0-6DB33F?logo=springboot&logoColor=white" />
<img src="https://img.shields.io/badge/PostgreSQL-Production-4169E1?logo=postgresql&logoColor=white" />
<img src="https://img.shields.io/badge/H2-Testing-09476B" />
<img src="https://img.shields.io/badge/React-18.3-61DAFB?logo=react&logoColor=black" />
<img src="https://img.shields.io/badge/Vite-5-646CFF?logo=vite&logoColor=white" />
<img src="https://img.shields.io/badge/Maven-Build-C71A36?logo=apachemaven" />
<img src="https://img.shields.io/badge/API-RESTful-blue" />

<br/><br/>

<a href="https://github.com/ashrithBalaji456/Service_Manage_Backend">Backend Repository</a>
&nbsp;&nbsp;•&nbsp;&nbsp;
<a href="https://github.com/ashrithBalaji456/Service_Manage_Frontend">Frontend Repository</a>

</div>

---

## 📌 Project Overview

**Service Manager** is a full-stack vehicle maintenance and service reminder platform designed to help vehicle owners, garages and service centers track vehicles, maintenance history, mileage, upcoming service dates and service expenses.

Unlike a simple CRUD application, the system contains a **service-status decision engine** that evaluates maintenance urgency using both:

- 📅 **Time-based service intervals**
- 🛣️ **Mileage-based service intervals**

The platform automatically classifies vehicles as:

```text
OVERDUE
DUE_BY_MILEAGE
DUE_THIS_WEEK
OK
```

It also supports automatic first-service creation, complete maintenance timelines, quick service completion, owner notification tracking, dashboard KPIs and financial analytics.

---

## ✨ Key Features

- Vehicle registration and management
- Owner contact information management
- Fuel-type classification
- Current mileage tracking
- Garage/workshop association
- Automatic initial service record creation
- Complete vehicle service history
- Date-based maintenance detection
- Mileage-based maintenance detection
- Due-this-week monitoring
- Overdue vehicle monitoring
- Owner notification status tracking
- Quick-complete service workflow
- Service cost analytics
- Most-serviced vehicle analysis
- Highest-cost service detection
- Average and total service-cost metrics
- Search by registration number and owner
- Garage-based filtering
- Pagination and sorting
- Centralized validation and error handling
- Responsive glassmorphic dashboard
- Dark and light themes
- Interactive vehicle detail drawer
- Service-history timeline

---

## 🏗️ Complete System Architecture

```mermaid
flowchart LR
    USER[User / Garage Staff]

    subgraph FRONTEND[React + Vite Frontend]
        UI[Service Manager Dashboard]
        STATE[React Hooks State]
        CLIENT[Central API Client]
        DRAWER[Vehicle Detail Drawer]
        MODALS[Vehicle + Service Modals]
    end

    subgraph BACKEND[Spring Boot Backend]
        CTRL[REST Controllers]
        VALID[Bean Validation]
        SERVICE[Business Service Layer]
        ENGINE[Service Status Engine]
        REPO[Spring Data JPA]
        ERR[Global Error Handling]
    end

    DB[(PostgreSQL / H2)]

    USER --> UI
    UI --> STATE
    STATE --> CLIENT
    UI --> DRAWER
    UI --> MODALS

    CLIENT --> CTRL
    CTRL --> VALID
    VALID --> SERVICE
    SERVICE --> ENGINE
    SERVICE --> REPO
    REPO --> DB

    DB --> REPO
    REPO --> SERVICE
    SERVICE --> CTRL
    CTRL --> CLIENT

    CTRL -. exception .-> ERR
    ERR --> CLIENT
```

---

## 🔄 Complete Application Workflow

```mermaid
flowchart TD
    START[Open Service Manager] --> DASH[Load Dashboard]
    DASH --> METRICS[Fetch Vehicle + Cost Metrics]

    METRICS --> ACTION{User Action}

    ACTION -->|Add Vehicle| ADD[Create Vehicle]
    ADD --> COST{First Service Cost > 0?}
    COST -->|Yes| FIRST[Auto-create REGULAR Service]
    FIRST --> SCHEDULE[Next Date = +6 Months]
    SCHEDULE --> MILEAGE[Next Mileage = 5000]
    COST -->|No| SAVE[Save Vehicle]
    MILEAGE --> SAVE

    ACTION -->|View Vehicles| LIST[Paginated Vehicle Grid]
    LIST --> FILTER[Search / Filter / Sort]
    FILTER --> DETAIL[Open Detail Drawer]

    DETAIL --> UPDATE[Update Mileage]
    DETAIL --> INFORM[Mark Owner Informed]
    DETAIL --> LOG[Log Service]
    DETAIL --> QUICK[Quick Complete]
    DETAIL --> HISTORY[View Service Timeline]

    LOG --> RECALC[Update Mileage if Higher]
    RECALC --> RESET[Reset serviceInformed]
    QUICK --> NEWDATE[Today + 6 Months]
    NEWDATE --> NEWMILES[Current Mileage + 5000]
    NEWMILES --> RESET

    RESET --> STATUS[Recalculate Service Status]
    UPDATE --> STATUS
    STATUS --> RESULT{Status Engine}
    RESULT --> OVER[OVERDUE]
    RESULT --> DUEKM[DUE_BY_MILEAGE]
    RESULT --> WEEK[DUE_THIS_WEEK]
    RESULT --> OK[OK]

    OVER --> REFRESH[Refresh Dashboard]
    DUEKM --> REFRESH
    WEEK --> REFRESH
    OK --> REFRESH
```

---

## 🧠 Service Status Decision Engine

One of the strongest parts of the project is the dynamic service-status calculation.

```mermaid
flowchart TD
    V[Vehicle] --> LAST[Get Latest Service Record]
    LAST --> DATE{Next Service Date < Today?}

    DATE -->|Yes| OVERDUE[🔴 OVERDUE]
    DATE -->|No| KM{Current Mileage >= Next Service Mileage?}

    KM -->|Yes| MILEAGE[🟠 DUE_BY_MILEAGE]
    KM -->|No| WEEK{Next Service Date within 7 Days?}

    WEEK -->|Yes| DUE[🟡 DUE_THIS_WEEK]
    WEEK -->|No| OK[🟢 OK]
```

### Status Rules

| Status | Rule |
|---|---|
| `OVERDUE` | Next service date is before today |
| `DUE_BY_MILEAGE` | Current mileage reached/exceeded next service mileage |
| `DUE_THIS_WEEK` | Next service falls within the next seven days |
| `OK` | Vehicle is not due by date or mileage |

This gives the project real business logic beyond ordinary entity CRUD operations.

---

## 🚘 Vehicle Registration Workflow

When a vehicle is added, the backend can automatically initialize its maintenance lifecycle.

```mermaid
sequenceDiagram
    actor User
    participant UI as Add Vehicle Modal
    participant API as Vehicle Controller
    participant Service as Vehicle Service
    participant DB as Database

    User->>UI: Enter vehicle + owner information
    UI->>API: POST /api/vehicles
    API->>Service: Validate and create vehicle
    Service->>DB: Save vehicle

    alt firstServiceCost > 0
        Service->>Service: Create REGULAR service record
        Service->>Service: serviceDate = purchaseDate or today
        Service->>Service: mileageAtService = 0
        Service->>Service: nextServiceDate = +6 months
        Service->>Service: nextServiceMileage = 5000
        Service->>DB: Save initial service record
    end

    DB-->>Service: Saved data
    Service-->>API: VehicleResponse
    API-->>UI: 201 Created
    UI->>UI: Refresh dashboard and vehicle grid
```

---

## 🔧 Service Logging Workflow

```mermaid
sequenceDiagram
    actor User
    participant Drawer as Vehicle Detail Drawer
    participant API
    participant Service
    participant VehicleRepo
    participant ServiceRepo
    participant DB

    User->>Drawer: Open Log Service form
    User->>Drawer: Enter date, mileage, cost, type, remarks
    Drawer->>API: POST /api/vehicles/{id}/service
    API->>Service: Add service record
    Service->>VehicleRepo: Load vehicle
    VehicleRepo->>DB: SELECT vehicle

    Service->>Service: Reset serviceInformed = false

    alt Service mileage > current vehicle mileage
        Service->>Service: Update currentMileage
    end

    Service->>ServiceRepo: Save service history
    ServiceRepo->>DB: INSERT service record
    DB-->>Service: Saved record
    Service-->>Drawer: ServiceResponse
    Drawer->>Drawer: Refresh history + status + metrics
```

Supported service types:

```text
REGULAR
FULL_SERVICE
OIL_CHANGE
EMERGENCY_REPAIR
```

---

## ⚡ Quick Complete Workflow

The **Quick Complete** action closes a maintenance cycle without requiring a full service form.

```mermaid
flowchart LR
    CLICK[Quick Complete] --> LOAD[Load Vehicle]
    LOAD --> RECORD[Create REGULAR Service]
    RECORD --> TODAY[Service Date = Today]
    TODAY --> COST[Cost = 0.0]
    COST --> KM[Mileage = Current Mileage]
    KM --> DATE[Next Date = Today + 6 Months]
    DATE --> NEXTKM[Next Mileage = Current + 5000]
    NEXTKM --> RESET[serviceInformed = false]
    RESET --> SAVE[(Save Service)]
    SAVE --> REFRESH[Refresh Status]
```

---

## 📞 Owner Notification Workflow

The system tracks whether a vehicle owner has already been informed about maintenance.

```mermaid
stateDiagram-v2
    [*] --> Due
    Due --> OwnerContacted: Mark as Informed
    OwnerContacted --> ServiceLogged: Maintenance performed
    ServiceLogged --> FutureCycle: serviceInformed reset to false
    FutureCycle --> Due: next threshold reached
```

This supports a realistic garage workflow:

```text
Vehicle becomes due
        ↓
Garage identifies vehicle
        ↓
Owner contacted by phone/email
        ↓
Mark as informed
        ↓
Vehicle serviced
        ↓
Record service
        ↓
Notification flag resets for next cycle
```

---

## 📊 Dashboard & Analytics

```mermaid
sequenceDiagram
    participant UI as Overview Dashboard
    participant API
    participant Service
    participant Repo
    participant DB

    UI->>API: GET /api/dashboard
    API->>Service: Build metrics
    Service->>Repo: Total vehicles
    Service->>Repo: Due this week
    Service->>Repo: Overdue
    Service->>Repo: Recently serviced
    Service->>Repo: Total service cost
    Repo->>DB: Aggregate queries
    DB-->>Repo: Results
    Repo-->>Service: Metrics
    Service-->>UI: Dashboard JSON
```

Example:

```json
{
  "totalVehicles": 12,
  "dueThisWeek": 2,
  "overdue": 3,
  "recentlyServiced": 5,
  "totalServiceCost": 1540.50
}
```

### Financial & Operational Analytics

| Metric | Endpoint |
|---|---|
| Dashboard KPIs | `GET /api/dashboard` |
| Most serviced vehicle | `GET /api/statistics/most-serviced` |
| Highest cost service | `GET /api/statistics/highest-cost` |
| Average service cost | `GET /api/statistics/average-cost` |
| Total service cost | `GET /api/statistics/total-cost` |

---

## 🎨 Frontend Architecture

```mermaid
flowchart TD
    APP[App.jsx Main Container]
    APP --> HEADER[Header + Theme Toggle]
    APP --> TABS[Tab State]

    TABS -->|dashboard| OVERVIEW[Overview Dashboard]
    TABS -->|vehicles| VEHICLES[Vehicle Grid]
    TABS -->|statistics| ANALYTICS[Analytics View]

    VEHICLES --> FILTERS[Status Filters]
    VEHICLES --> SEARCH[Unified Search]
    VEHICLES --> SORT[Sorting]
    VEHICLES --> PAGING[Pagination]
    VEHICLES --> DRAWER[Detail Drawer]

    DRAWER --> MILEAGE[Inline Mileage Update]
    DRAWER --> INFORM[Mark Informed]
    DRAWER --> QUICK[Quick Complete]
    DRAWER --> HISTORY[Service Timeline]
    DRAWER --> SERVICE[Log Service Modal]

    APP --> VEHICLEMODAL[Add Vehicle Modal]
```

### Frontend Views

**Overview Dashboard** provides KPI cards, due/overdue alerts and expenditure summaries.

**Vehicle Records** provides filters for all vehicles, due within seven days, overdue and mileage-due records, along with search and sorting.

**Detail Drawer** provides vehicle specs, owner contact information, garage, purchase date, fuel type, mileage updates, notification actions, quick completion and service history.

**Statistics View** provides financial and operational analytics.

---

## 🎭 UI Design System

The frontend uses:

- React 18.3
- Vite 5
- Vanilla CSS
- CSS custom properties
- Glassmorphism
- Dark/light themes
- Responsive layouts
- Micro-animations
- Outfit typography
- Fira Code for technical data such as vehicle plates, dates and currency logs
- Status badges for maintenance urgency

```text
🔴 OVERDUE
🟠 DUE BY MILEAGE
🟡 DUE SOON
🟢 OK
```

---

## 🔎 Search, Filter, Sort & Pagination

```mermaid
flowchart LR
    USER[User Controls] --> NUMBER[Registration Search]
    USER --> OWNER[Owner Search]
    USER --> GARAGE[Garage Filter]
    USER --> STATUS[Status Filter]
    USER --> SORT[Sort]
    USER --> PAGE[Pagination]

    NUMBER --> API[REST API]
    OWNER --> API
    GARAGE --> API
    STATUS --> API
    SORT --> API
    PAGE --> API

    API --> JPA[Spring Data JPA]
    JPA --> DB[(Database)]
    DB --> RESULT[Vehicle Results]
    RESULT --> GRID[Responsive Vehicle Grid]
```

Sorting options documented by the frontend include next-service date and odometer mileage ordering.

---

## 🗄️ Database Relationship

```mermaid
erDiagram
    VEHICLE ||--o{ SERVICE_RECORD : has

    VEHICLE {
        long id PK
        string vehicleNumber
        string ownerName
        string ownerPhone
        string ownerEmail
        string brand
        string model
        enum fuelType
        long currentMileage
        string garageName
        date purchaseDate
        boolean serviceInformed
        datetime createdAt
    }

    SERVICE_RECORD {
        long id PK
        long vehicleId FK
        date serviceDate
        date nextServiceDate
        long mileageAtService
        long nextServiceMileage
        double serviceCost
        enum serviceType
        string remarks
    }
```

The service history enables the application to derive:

- last service date,
- next service date,
- next service mileage,
- current maintenance status,
- total maintenance cost,
- average cost,
- most serviced vehicle,
- highest-cost service.

---

## 📡 REST API Reference

> [!NOTE]
> The backend supports **API Versioning**. The primary recommended base path is `/api/v1/...`. For backward compatibility, legacy unversioned `/api/...` endpoints remain supported.

### Vehicle Management

| Method | Endpoint (v1) | Legacy Endpoint | Description |
|---|---|---|---|
| `POST` | `/api/v1/vehicles` | `/api/vehicles` | Add vehicle |
| `GET` | `/api/v1/vehicles` | `/api/vehicles` | Paginated vehicle list |
| `GET` | `/api/v1/vehicles/{id}` | `/api/vehicles/{id}` | Get vehicle details |
| `PUT` | `/api/v1/vehicles/{id}` | `/api/vehicles/{id}` | Update vehicle |
| `DELETE` | `/api/v1/vehicles/{id}` | `/api/vehicles/{id}` | Delete vehicle |
| `PUT` | `/api/v1/vehicles/{id}/mileage` | `/api/vehicles/{id}/mileage` | Update odometer |
| `PUT` | `/api/v1/vehicles/{id}/informed` | `/api/vehicles/{id}/informed` | Mark owner informed |
| `POST` | `/api/v1/vehicles/{id}/quick-complete` | `/api/vehicles/{id}/quick-complete` | Quick complete service |
| `GET` | `/api/v1/vehicles/due-this-week` | `/api/vehicles/due-this-week` | Vehicles due soon |
| `GET` | `/api/v1/vehicles/overdue` | `/api/vehicles/overdue` | Overdue vehicles |
| `GET` | `/api/v1/vehicles/due-by-mileage` | `/api/vehicles/due-by-mileage` | Mileage-due vehicles |
| `GET` | `/api/v1/vehicles/garage/{garageName}` | `/api/vehicles/garage/{garageName}` | Filter by garage |
| `GET` | `/api/v1/vehicles/search` | `/api/vehicles/search` | Search number/owner |

### Service Records

| Method | Endpoint (v1) | Legacy Endpoint | Description |
|---|---|---|---|
| `POST` | `/api/v1/vehicles/{vehicleId}/service` | `/api/vehicles/{vehicleId}/service` | Log service |
| `GET` | `/api/v1/vehicles/{vehicleId}/history` | `/api/vehicles/{vehicleId}/history` | Complete service timeline |
| `GET` | `/api/v1/vehicles/{vehicleId}/last-service` | `/api/vehicles/{vehicleId}/last-service` | Latest service |

### Service Categories

| Method | Endpoint (v1) | Legacy Endpoint | Description |
|---|---|---|---|
| `GET` | `/api/v1/categories` | `/api/categories` | Get categories (filter with `?vehicleType=CAR` or `BIKE`) |
| `GET` | `/api/v1/categories/{id}` | `/api/categories/{id}` | Get category by ID |
| `POST` | `/api/v1/categories` | `/api/categories` | Add custom category |
| `DELETE` | `/api/v1/categories/{id}` | `/api/categories/{id}` | Delete custom category (defaults protected) |

### Analytics

| Method | Endpoint (v1) | Legacy Endpoint | Description |
|---|---|---|---|
| `GET` | `/api/v1/dashboard` | `/api/dashboard` | Dashboard KPIs |
| `GET` | `/api/v1/statistics/most-serviced` | `/api/statistics/most-serviced` | Most serviced vehicle |
| `GET` | `/api/v1/statistics/highest-cost` | `/api/statistics/highest-cost` | Most expensive service |
| `GET` | `/api/v1/statistics/average-cost` | `/api/statistics/average-cost` | Average service cost |
| `GET` | `/api/v1/statistics/total-cost` | `/api/statistics/total-cost` | Total service expenditure |

---

## 🧾 Example Vehicle Request

```json
{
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
  "firstServiceCost": 150.00
}
```

---

## 🔧 Example Service Request (with Itemized Category Parts)

```json
{
  "serviceDate": "2026-06-28",
  "nextServiceDate": "2026-12-28",
  "mileageAtService": 16200,
  "nextServiceMileage": 21200,
  "serviceCost": 8500.00,
  "serviceType": "FULL_SERVICE",
  "remarks": "Replaced brake pads and changed engine oil.",
  "items": [
    {
      "categoryName": "Engine",
      "partsUpdated": "Synthetic oil change and new oil filter",
      "cost": 2500.00
    },
    {
      "categoryName": "Tires & Wheels",
      "partsUpdated": "Front dual tire replacement and wheel balancing",
      "cost": 6000.00
    }
  ]
}
```

---

## ⚠️ Error Handling

The backend returns structured API errors.

```json
{
  "timestamp": "2026-06-28T17:33:53.456",
  "status": 404,
  "error": "Not Found",
  "message": "Vehicle not found with id 99"
}
```

Validation errors can include field-specific details:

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

## 🛠️ Technology Stack

### Backend

| Technology | Purpose |
|---|---|
| Java 17 | Backend language |
| Spring Boot 3.3.0 | Application framework |
| Spring Web | REST APIs |
| Spring Data JPA | Persistence abstraction |
| Hibernate | ORM |
| Bean Validation | Request validation |
| PostgreSQL | Primary relational database |
| H2 | Lightweight testing database |
| Maven | Dependency and build management |

### Frontend

| Technology | Purpose |
|---|---|
| React 18.3 | Component-based UI |
| React Hooks | State and lifecycle management |
| Vite 5 | Development and build tooling |
| Vanilla CSS | Custom design system |
| CSS Variables | Theme tokens |
| Fetch API Client | Backend communication |

---

## 📂 Project Structure

```text
Service Manager Ecosystem
│
├── Service_Manage_Backend/
│   ├── src/main/java/
│   │   └── .../
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── exception/
│   │       ├── repository/
│   │       └── service/
│   ├── src/main/resources/
│   │   └── application.properties
│   └── pom.xml
│
└── Service_Manage_Frontend/
    ├── src/
    │   ├── components/
    │   ├── App.jsx
    │   ├── api.js
    │   ├── index.css
    │   └── main.jsx
    ├── package.json
    └── vite.config.js
```

---

## 🚀 Running Locally

### 1. Clone Backend

```bash
git clone https://github.com/ashrithBalaji456/Service_Manage_Backend.git
cd Service_Manage_Backend
```

### 2. Create PostgreSQL Database

```sql
CREATE DATABASE vehicle_service_reminder;
```

### 3. Configure Database

For a portfolio-ready setup, prefer environment variables:

```properties
spring.datasource.url=jdbc:postgresql://${DB_HOST:localhost}:${DB_PORT:5432}/${DB_NAME:vehicle_service_reminder}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}
```

### 4. Run Backend

```bash
mvn spring-boot:run
```

Backend:

```text
http://localhost:8080
```

### 5. Clone Frontend

```bash
git clone https://github.com/ashrithBalaji456/Service_Manage_Frontend.git
cd Service_Manage_Frontend
```

### 6. Run Frontend

```bash
npm install
npm run dev
```

Frontend:

```text
http://localhost:5173
```

---

## 🧪 End-to-End Testing Workflow

1. Start PostgreSQL.
2. Start the Spring Boot backend.
3. Start the React frontend.
4. Create a vehicle with an initial service cost.
5. Verify that the first service record is created.
6. Open the vehicle detail drawer.
7. Update current mileage.
8. Test due-by-mileage calculation.
9. Add a full service record.
10. Confirm mileage synchronization.
11. Verify `serviceInformed` resets.
12. Mark an owner as informed.
13. Test Quick Complete.
14. Verify next date advances by six months.
15. Verify next mileage advances by 5,000.
16. Test overdue and due-this-week lists.
17. Search by registration number.
18. Search by owner.
19. Filter by garage.
20. Verify dashboard and cost analytics.

---

## 🔒 Production Improvements

Before production deployment:

- Move PostgreSQL credentials to environment variables.
- Add Spring Security.
- Add JWT or OAuth2/OIDC authentication.
- Add role-based access for admins, garages and vehicle owners.
- Add database migrations with Flyway.
- Add rate limiting.
- Add API documentation with OpenAPI/Swagger.
- Add integration tests with Testcontainers.
- Add observability with Actuator, Prometheus and Grafana.
- Add centralized structured logging.
- Add CI/CD using GitHub Actions.
- Add notification delivery status and retry handling.

---

## 🔔 Recommended Reminder Architecture

A strong next version can evolve the existing `serviceInformed` workflow into automated reminders:

```mermaid
flowchart TD
    SCHEDULER[Daily Spring Scheduler] --> QUERY[Find Due / Overdue Vehicles]
    QUERY --> PREF{Already Informed?}
    PREF -->|Yes| SKIP[Skip Duplicate Reminder]
    PREF -->|No| CHANNEL[Notification Service]
    CHANNEL --> EMAIL[Email]
    CHANNEL --> SMS[SMS / WhatsApp Future]
    EMAIL --> RESULT{Delivery Result}
    RESULT -->|Success| MARK[Mark serviceInformed = true]
    RESULT -->|Failure| RETRY[Retry / Failure Log]
```

This would be a natural extension of the project's existing maintenance status and notification-state model.

---

## 🧠 Engineering Concepts Demonstrated

- Layered Spring Boot architecture
- RESTful API design
- DTO-based request/response handling
- Bean Validation
- Global exception handling
- JPA entity relationships
- Business-rule-driven status calculation
- Date-based scheduling logic
- Mileage-threshold logic
- Aggregate analytics
- Pagination and sorting
- Search and filtering
- React state management
- Component-driven frontend architecture
- API client abstraction
- Responsive design
- Theme management
- Maintenance history modeling

---

## 🗺️ Future Roadmap

- [ ] Spring Scheduler for automatic daily due checks
- [ ] Email reminders
- [ ] SMS/WhatsApp notifications
- [ ] Garage login and owner login
- [ ] JWT authentication
- [ ] Google OAuth2
- [ ] Role-based authorization
- [ ] Notification delivery logs
- [ ] Reminder retry mechanism
- [ ] Service invoice PDF generation
- [ ] Invoice upload and object storage
- [ ] Vehicle document reminders
- [ ] Insurance renewal tracking
- [ ] Pollution certificate expiry reminders
- [ ] Multi-garage tenancy
- [ ] Appointment booking
- [ ] Mechanic assignment
- [ ] Parts inventory
- [ ] Revenue analytics
- [ ] CSV/PDF reports
- [ ] Redis caching
- [ ] Docker deployment
- [ ] Cloud deployment
- [ ] CI/CD pipeline

---

## 📦 Repositories

| Component | Repository |
|---|---|
| ⚙️ Backend API | [Service_Manage_Backend](https://github.com/ashrithBalaji456/Service_Manage_Backend) |
| 🎨 React Frontend | [Service_Manage_Frontend](https://github.com/ashrithBalaji456/Service_Manage_Frontend) |

> The separately provided `Email-Google-Extention` repository is part of the AI Email Reply Generator ecosystem. It is not included in the Service Manager runtime architecture because the inspected repositories do not demonstrate an integration between that Gmail extension and this vehicle-service platform.

---

## 👨‍💻 Author

**Ashrith Balaji Gudla**

Java Backend • Spring Boot • REST APIs • PostgreSQL • React

- GitHub: https://github.com/ashrithBalaji456
- LinkedIn: https://www.linkedin.com/in/ashrith-balaji-gudla-5768302a8/

---

## ⭐ Support

If this project helps you understand vehicle-maintenance automation, date and mileage based service logic, Spring Boot REST architecture or React dashboard development, consider starring the repositories.

<div align="center">

### Built with ☕ Java • 🌱 Spring Boot • 🐘 PostgreSQL • ⚛️ React • ⚡ Vite

**Maintain smarter. Service on time. Keep every vehicle road-ready.**

</div>
