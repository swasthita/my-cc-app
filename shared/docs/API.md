# API Documentation

## Base URL

```
http://localhost:8080/api
```

## Products API

### Get All Products

**Endpoint:** `GET /products`

**Response:**
```json
[
  {
    "id": 1,
    "name": "Product Name",
    "description": "Product description",
    "price": 29.99,
    "stock": 100
  }
]
```

### Get Product by ID

**Endpoint:** `GET /products/{id}`

**Response:**
```json
{
  "id": 1,
  "name": "Product Name",
  "description": "Product description",
  "price": 29.99,
  "stock": 100
}
```

### Create Product

**Endpoint:** `POST /products`

**Request Body:**
```json
{
  "name": "Product Name",
  "description": "Product description",
  "price": 29.99,
  "stock": 100
}
```

**Response:**
```json
{
  "id": 1,
  "name": "Product Name",
  "description": "Product description",
  "price": 29.99,
  "stock": 100
}
```

### Update Product

**Endpoint:** `PUT /products/{id}`

**Request Body:**
```json
{
  "name": "Updated Product Name",
  "description": "Updated description",
  "price": 39.99,
  "stock": 150
}
```

### Delete Product

**Endpoint:** `DELETE /products/{id}`

**Response:** `204 No Content`
