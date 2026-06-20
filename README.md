# Banking App

A RESTful Banking Application built with **Spring Boot**, supporting account management, fund transfers, exception handling, and transaction history tracking.

## Features

- **Account Management** — create, retrieve, update (deposit/withdraw), and delete bank accounts
- **Fund Transfers** — transfer money between two accounts atomically
- **Transaction History** — log and retrieve all deposit, withdrawal, and transfer operations
- **Exception Handling** — consistent, structured error responses across all endpoints

## Tech Stack

- Java
- Spring Boot
- Spring Web (REST APIs)
- Spring Data JPA
- Database: MySQL / PostgreSQL (configurable)
- Maven

## REST API Endpoints

### Account Management

| HTTP Method | URL Path | Description |
|---|---|---|
| POST | `/api/accounts` | Create a new bank account |
| GET | `/api/accounts/{id}` | Get account details by ID |
| GET | `/api/accounts` | Retrieve all bank accounts |
| PUT | `/api/accounts/{id}/deposit` | Deposit money into account |
| PUT | `/api/accounts/{id}/withdraw` | Withdraw money from account |
| DELETE | `/api/accounts/{id}` | Delete a bank account by ID |

### Fund Transfer

| HTTP Method | URL Path | Description |
|---|---|---|
| POST | `/api/accounts/transfer` | Transfer funds between accounts |

### Transaction History

| HTTP Method | URL Path | Description |
|---|---|---|
| GET | `/api/accounts/{id}/transactions` | Fetch all transactions for an account |

## Request / Response Examples

**Create Account**
```
POST /api/accounts
Request:  { "accountHolderName": "Ramesh", "balance": 5000.0 }
Response: { "id": 1, "accountHolderName": "Ramesh", "balance": 5000.0 }
Status:   201 Created
```

**Deposit**
```
PUT /api/accounts/{id}/deposit
Request:  { "amount": 1000.0 }
Response: { "id": 1, "accountHolderName": "Ramesh", "balance": 6000.0 }
Status:   200 OK
```

**Withdraw**
```
PUT /api/accounts/{id}/withdraw
Request:  { "amount": 500.0 }
Response: { "id": 1, "accountHolderName": "Ramesh", "balance": 5500.0 }
Status:   200 OK
```

**Transfer Funds**
```
POST /api/accounts/transfer
Request:  { "fromAccountId": 1, "toAccountId": 2, "amount": 1000.0 }
Response: "Transfer Successful"
Status:   200 OK
```

**Transaction History**
```
GET /api/accounts/{id}/transactions
Response: [ { "id": 1, "type": "DEPOSIT", "amount": 1000.0, "timestamp": "2025-10-20" } ]
Status:   200 OK
```

## Exception Handling

All errors return a consistent structure:

```json
{
  "timestamp": "2024-03-06T20:37:34.448725",
  "message": "Account does not exists",
  "details": "uri=/api/accounts/3/deposit",
  "errorCode": "ACCOUNT_NOT_FOUND"
}
```

## Getting Started

### Prerequisites
- JDK 17+
- Maven
- MySQL/PostgreSQL running locally

### Run the App
```bash
git clone https://github.com/elja9y/banking-app.git
cd banking-app
mvn clean install
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`.

### Configuration

Update `src/main/resources/application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

## Project Structure

```
banking-app/
├── src/main/java/com/example/banking/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── entity/
│   ├── dto/
│   └── exception/
├── src/main/resources/
│   └── application.properties
└── pom.xml
```
