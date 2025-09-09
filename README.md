# Food Ordering Backend

This is a Spring Boot backend for processing food delivery orders with async queue processing.

## Setup

1. Create MySQL DB:
   ```sql
   CREATE DATABASE orders_db;
   ```
2. Run DB query 
```sql
   use orders_db;
``` 
than run queries present in file db.sql to create tables.

2. Update `application.yml` with your DB username , password and URL.

3. Run the app:
   ```bash
   mvn spring-boot:run
   ```

## APIs

- `POST /api/v1/orders`
 - request
```json
{
    "customerName": "shiv",
    "items": [
        {
            "name": "Tofu",
            "quantity": 2,
            "price": 10
        },
        {
            "name": "Maggi",
            "quantity": 3,
            "price": 20
        }
    ]
}
```
 - response
```json
{
    "id": 11,
    "customerName": "shiv",
    "items": [
        {
            "name": "Tofu",
            "quantity": 2,
            "price": 10
        },
        {
            "name": "Maggi",
            "quantity": 3,
            "price": 20
        }
    ],
    "totalAmount": 80,
    "orderTime": "2025-09-09T14:17:58.2719759",
    "status": "PENDING"
}
```

- `GET /api/v1/orders?page=0&size=5`

```json
{
    "content": [
        {
            "id": 5,
            "customerName": "shiv",
           "items": [
                {
                    "name": "Maggi",
                    "quantity": 9,
                    "price": 10.00
                }
            ],
            "totalAmount": 90.00,
            "orderTime": "2025-09-09T11:58:10",
            "status": "Complete"
        },
        {
            "id": 7,
            "customerName": "shiv",
            "items": [
                {
                    "name": "Maggi",
                    "quantity": 9,
                    "price": 10.00
                }
            ],
            "totalAmount": 90.00,
            "orderTime": "2025-09-09T12:20:53",
            "status": "PENDING"
        },
        {
            "id": 8,
            "customerName": "shiv",
            "items": [
                {
                    "name": "Maggi",
                    "quantity": 9,
                    "price": 10.00
                }
            ],
            "totalAmount": 90.00,
            "orderTime": "2025-09-09T12:28:08",
            "status": "COMPLETE"
        },
        {
            "id": 9,
            "customerName": "shiv",
            "items": [
                {
                    "name": "Maggi",
                    "quantity": 9,
                    "price": 10.00
                }
            ],
            "totalAmount": 90.00,
            "orderTime": "2025-09-09T12:28:17",
            "status": "PENDING"
        },
        {
            "id": 10,
            "customerName": "shiv",
            "items": [
                {
                    "name": "Tofu",
                    "quantity": 2,
                    "price": 10.00
                },
                {
                    "name": "Maggi",
                    "quantity": 3,
                    "price": 20.00
                }
            ],
            "totalAmount": 80.00,
            "orderTime": "2025-09-09T12:37:19",
            "status": "PENDING"
        }
    ],
    "pageable": {
        "pageNumber": 0,
        "pageSize": 5,
        "sort": {
            "empty": true,
            "sorted": false,
            "unsorted": true
        },
        "offset": 0,
        "paged": true,
        "unpaged": false
    },
    "last": false,
    "totalElements": 7,
    "totalPages": 2,
    "numberOfElements": 5,
    "first": true,
    "size": 5,
    "number": 0,
    "sort": {
        "empty": true,
        "sorted": false,
        "unsorted": true
    },
    "empty": false
}
```
- `GET /api/v1/orders/{id}/status`
```json
{
    "id": 9,
    "status": "PENDING"
}
```

- `PATCH /api/v1/orders/{id}/status?status=PROCESSED`
```json
{
    "id": 9,
    "status": "PROCESSED"
}
```
