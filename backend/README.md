# LOS · Customer ID Creation — Backend

Spring Boot REST API for the Customer ID Creation use case of the Loan
Origination System (LOS). Captures Personal, Communication, Employment, and
Income & Expenses details and issues a Customer ID.

## Structure

```
backend/
├── pom.xml
└── src/main/
    ├── java/com/bank/los/
    │   ├── LosApplication.java
    │   ├── controller/
    │   │   ├── CustomerController.java        # REST endpoints
    │   │   └── GlobalExceptionHandler.java
    │   ├── dto/
    │   │   ├── CustomerRequest.java             # request payload (4 nested sections)
    │   │   └── CustomerResponse.java
    │   ├── entity/
    │   │   ├── Customer.java                     # root aggregate
    │   │   ├── PersonalDetails.java
    │   │   ├── CommunicationDetails.java
    │   │   ├── EmploymentDetails.java
    │   │   └── IncomeExpenseDetails.java
    │   ├── repository/
    │   │   └── CustomerRepository.java
    │   └── service/
    │       └── CustomerService.java              # business logic, Customer ID generation
    └── resources/
        ├── application.properties               # PostgreSQL connection config
        └── db/schema.sql                          # DDL — run against your database
```

## Prerequisites

- Java 21+
- Maven 3.9+
- PostgreSQL 14+ running locally (or update `application.properties`)

## Database setup

Create the database and apply the schema:

```bash
createdb los_db
psql -d los_db -f src/main/resources/db/schema.sql
```

Update credentials in `src/main/resources/application.properties` if they
differ from the defaults (`los_user` / `change_me` / `los_db`). For anything
beyond local dev, move credentials out of the file — e.g. environment
variables or a secrets manager — rather than committing them.

## Run

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:9878`.

## Endpoints

| Method | Path                             | Purpose                                  |
|--------|-----------------------------------|-------------------------------------------|
| POST   | `/api/customers`                   | Create a Customer ID from captured details |
| GET    | `/api/customers/{customerId}`       | Fetch a customer by internal ID            |
| GET    | `/api/customers/code/{customerCode}` | Fetch a customer by Customer ID (mirrors the CBS lookup note in the use case) |

### Example request

```bash
curl -X POST http://localhost:9878/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "createdBy": "BO-1042",
    "personalDetails": {
      "firstName": "Asha",
      "lastName": "Rao",
      "dateOfBirth": "1990-04-12"
    },
    "communicationDetails": {
      "mobileNo": "9876543210",
      "currentAddressLine1": "12 MG Road"
    },
    "incomeExpenseDetails": {
      "monthlyIncome": 75000
    }
  }'
```

## Notes

- `spring.jpa.hibernate.ddl-auto=validate` — the schema is applied via
  `db/schema.sql`, not auto-generated, which is the safer pattern for a
  banking system where schema changes should be reviewed and versioned
  (consider Flyway/Liquibase as the project grows).
- `@CrossOrigin(origins = "*")` on `CustomerController` is for local dev
  convenience — restrict it to the actual frontend origin before deploying.
- Pairs with the standalone `los-frontend-react` project, which proxies
  `/api/*` calls to this service during development.
