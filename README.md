# Account Service

Account Management Service with H2 Database

## Port
8082

## Database
H2 (in-memory) - accountdb
Console: http://localhost:8082/h2-console

## Endpoints

### GET /api/accounts
Get all active accounts for the authenticated user

Headers:
```
X-User-Id: <userId from auth token>
```

Response:
```json
[
  {
    "id": 1,
    "accountNumber": "ACC1001",
    "accountType": "SAVINGS",
    "balance": 15000.00,
    "currency": "USD",
    "active": true,
    "createdAt": "2024-02-08T10:30:00"
  }
]
```

## Account Types
- SAVINGS
- CURRENT
- FIXED_DEPOSIT
- RECURRING_DEPOSIT

## Sample Data

The service comes with sample accounts in `data.sql` for testing.

## Running

```bash
mvn spring-boot:run
```

## H2 Console Access

URL: http://localhost:8082/h2-console
JDBC URL: jdbc:h2:mem:accountdb
Username: sa
Password: (leave empty)
