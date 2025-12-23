# Sample API Requests

This document contains sample cURL commands and request/response examples for testing the Transaction System API.

## Base URL
```
http://localhost:8080/api
```

---

## Authentication Endpoints

### 1. Register New User

**Request:**
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "testuser@example.com",
    "password": "SecurePass123"
  }'
```

**Response (200 OK):**
```json
{
  "message": "User registered successfully"
}
```

**Error Response (409 Conflict):**
```json
{
  "error": "Username already exists: testuser",
  "timestamp": "2025-12-23T10:30:00"
}
```

---

### 2. Login

**Request:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "SecurePass123"
  }'
```

**Response (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxIiwidXNlcm5hbWUiOiJ0ZXN0dXNlciIsImlhdCI6MTYzMjQwMDAwMCwiZXhwIjoxNjMyNDg2NDAwfQ.signature",
  "userId": 1,
  "username": "testuser",
  "balance": 1000.00
}
```

**Error Response (401 Unauthorized):**
```json
{
  "error": "Invalid credentials",
  "timestamp": "2025-12-23T10:30:00"
}
```

---

## Transaction Endpoints

### 3. Transfer Funds

**Request:**
```bash
curl -X POST http://localhost:8080/api/transfer \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..." \
  -d '{
    "receiverId": 2,
    "amount": 250.50
  }'
```

**Response (200 OK):**
```json
{
  "transactionId": 1,
  "senderId": 1,
  "receiverId": 2,
  "amount": 250.50,
  "timestamp": "2025-12-23T10:30:00",
  "status": "SUCCESS",
  "senderBalance": 749.50,
  "receiverBalance": 1750.50
}
```

**Error Responses:**

**Insufficient Balance (400 Bad Request):**
```json
{
  "error": "Insufficient balance. Current: 100.00, Required: 250.50",
  "timestamp": "2025-12-23T10:30:00"
}
```

**Invalid Amount (400 Bad Request):**
```json
{
  "error": "Transfer amount must be positive",
  "timestamp": "2025-12-23T10:30:00"
}
```

**Same Sender/Receiver (400 Bad Request):**
```json
{
  "error": "Cannot transfer to yourself",
  "timestamp": "2025-12-23T10:30:00"
}
```

**User Not Found (404 Not Found):**
```json
{
  "error": "Receiver not found with ID: 999",
  "timestamp": "2025-12-23T10:30:00"
}
```

**Validation Error (400 Bad Request):**
```json
{
  "receiverId": "Receiver ID must be positive",
  "amount": "Amount must be greater than 0"
}
```

---

### 4. Get Transaction History

**Request:**
```bash
curl -X GET http://localhost:8080/api/transactions/1 \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

**Response (200 OK):**
```json
[
  {
    "transactionId": 3,
    "senderId": 2,
    "senderUsername": "bob",
    "receiverId": 1,
    "receiverUsername": "testuser",
    "amount": 100.00,
    "timestamp": "2025-12-23T12:00:00",
    "status": "SUCCESS"
  },
  {
    "transactionId": 2,
    "senderId": 1,
    "senderUsername": "testuser",
    "receiverId": 3,
    "receiverUsername": "charlie",
    "amount": 50.25,
    "timestamp": "2025-12-23T11:30:00",
    "status": "SUCCESS"
  },
  {
    "transactionId": 1,
    "senderId": 1,
    "senderUsername": "testuser",
    "receiverId": 2,
    "receiverUsername": "bob",
    "amount": 250.50,
    "timestamp": "2025-12-23T10:30:00",
    "status": "SUCCESS"
  }
]
```

**Error Response (403 Forbidden):**
```json
{
  "error": "Access denied",
  "timestamp": "2025-12-23T10:30:00"
}
```

---

### 5. Get User Balance

**Request:**
```bash
curl -X GET http://localhost:8080/api/users/1/balance \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

**Response (200 OK):**
```json
{
  "userId": 1,
  "username": "testuser",
  "balance": 749.50
}
```

---

## Testing Workflow

### Complete User Journey

```bash
# 1. Register a new user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "alice",
    "email": "alice@example.com",
    "password": "password123"
  }'

# 2. Login and save token
TOKEN=$(curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "alice",
    "password": "password123"
  }' | jq -r '.token')

echo "Token: $TOKEN"

# 3. Check balance
curl -X GET http://localhost:8080/api/users/1/balance \
  -H "Authorization: Bearer $TOKEN"

# 4. Transfer funds
curl -X POST http://localhost:8080/api/transfer \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "receiverId": 2,
    "amount": 100.00
  }'

# 5. Check transaction history
curl -X GET http://localhost:8080/api/transactions/1 \
  -H "Authorization: Bearer $TOKEN"

# 6. Check updated balance
curl -X GET http://localhost:8080/api/users/1/balance \
  -H "Authorization: Bearer $TOKEN"
```

---

## Postman Collection

Import this JSON into Postman for easy testing:

```json
{
  "info": {
    "name": "Transaction System API",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Auth",
      "item": [
        {
          "name": "Register",
          "request": {
            "method": "POST",
            "header": [{"key": "Content-Type", "value": "application/json"}],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"username\": \"testuser\",\n  \"email\": \"test@example.com\",\n  \"password\": \"password123\"\n}"
            },
            "url": {"raw": "http://localhost:8080/api/auth/register"}
          }
        },
        {
          "name": "Login",
          "request": {
            "method": "POST",
            "header": [{"key": "Content-Type", "value": "application/json"}],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"username\": \"testuser\",\n  \"password\": \"password123\"\n}"
            },
            "url": {"raw": "http://localhost:8080/api/auth/login"}
          }
        }
      ]
    },
    {
      "name": "Transactions",
      "item": [
        {
          "name": "Transfer Funds",
          "request": {
            "method": "POST",
            "header": [
              {"key": "Content-Type", "value": "application/json"},
              {"key": "Authorization", "value": "Bearer {{token}}"}
            ],
            "body": {
              "mode": "raw",
              "raw": "{\n  \"receiverId\": 2,\n  \"amount\": 100.00\n}"
            },
            "url": {"raw": "http://localhost:8080/api/transfer"}
          }
        },
        {
          "name": "Get Transaction History",
          "request": {
            "method": "GET",
            "header": [{"key": "Authorization", "value": "Bearer {{token}}"}],
            "url": {"raw": "http://localhost:8080/api/transactions/{{userId}}"}
          }
        },
        {
          "name": "Get Balance",
          "request": {
            "method": "GET",
            "header": [{"key": "Authorization", "value": "Bearer {{token}}"}],
            "url": {"raw": "http://localhost:8080/api/users/{{userId}}/balance"}
          }
        }
      ]
    }
  ]
}
```

---

## Load Testing

### Using Apache Bench

```bash
# Test transfer endpoint (requires valid token)
ab -n 100 -c 10 \
  -H "Authorization: Bearer YOUR_TOKEN_HERE" \
  -p transfer.json \
  -T application/json \
  http://localhost:8080/api/transfer
```

**transfer.json:**
```json
{
  "receiverId": 2,
  "amount": 10.00
}
```

---

## Common Issues

### Issue: 401 Unauthorized
**Solution:** Ensure JWT token is included in Authorization header with "Bearer " prefix

### Issue: 403 Forbidden
**Solution:** User can only access their own resources (balance, transaction history)

### Issue: 400 Bad Request
**Solution:** Check request body format and validation constraints

### Issue: Connection Refused
**Solution:** Ensure backend is running on port 8080
