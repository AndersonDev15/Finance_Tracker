← [Volver al API Guide General](API_GUIDE.md)

# Presupuestos

### Crear presupuesto
`POST /api/budgets`

Crear un prusupuesto a una categoria especifica mensual
#### Request body
```json
{
  "categoryId": 1,
  "year": 2025,
  "month": 12,
  "amount": 500.00
}

```

#### Ejemplo de uso (Curl)
```bash
curl -X POST \
  'http://localhost:8080/api/budgets' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer {token}' \
  -d '{
    "categoryId": 1,
    "year": 2025,
    "month": 12,
    "amount": 500.00
  }'

```

#### Respuesta exitosa (200 OK)
```bash
{
  "id": 1,
  "year": 2025,
  "month": 12,
  "categoryName": "Comida",
  "amount": 50000.0,
  "spent": 12000.0,
  "progess": 24,
  "status": "En curso"
}


```

#### Errores
**403 - Acceso negado**
```json
{
  "status": 403,
  "error": "Forbidden",
  "message": "Ya existe un presupuesto para esta categoría en el periodo especificado",
  "path": "/api/budgets",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Ya existe un presupuesto para esta categoría en el periodo especificado"
      ]
    }
  ],
  "timestamp": "2025-12-21T11:29:20.7143973"
}
```
**404 - Datos invalidos**
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Categoria no encontrada",
  "path": "/api/budgets",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Categoria no encontrada"
      ]
    }
  ],
  "timestamp": "2025-12-21T11:29:20.7143973"
}
```

---

### Actualizar presupuesto
`PUT /api/budgets/{id}`

Actualizar presupuesto de uno existente

#### Request body
```json
{
  "categoryId": 1,
  "year": 2025,
  "month": 12,
  "amount": 70000.00
}

```
#### Ejemplo de uso (Curl)
```bash
curl -X PUT \
  'http://localhost:8080/api/budgets/1' \
  -H 'accept: */*' \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer {token}' \
  -d '{
    "categoryId": 1,
    "year": 2025,
    "month": 12,
    "amount": 70000.00
  }'

```

#### Respuesta exitosa (200 OK)
```bash
{
  "id": 1,
  "year": 2025,
  "month": 12,
  "categoryName": "Comida",
  "amount": 70000.0,
  "spent": 12000.0,
  "progess": 17,
  "status": "En curso"
}

```

---

### Listar presupuestos
`GET /api/budgets`

Listar los presupuestos del usuario
#### Ejemplo de uso (Curl)
```bash
curl -X GET \
  'http://localhost:8080/api/budgets' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}'

```

#### Respuesta exitosa (200 OK)
```bash
[
  {
    "id": 1,
    "year": 2025,
    "month": 12,
    "categoryName": "Comida",
    "amount": 70000.0,
    "spent": 12000.0,
    "progess": 17,
    "status": "En curso"
  }
]

```

---

### Eliminar presupuesto
`DELETE /api/budgets/{id}`

Eliminar un presupuesto existente

#### Ejemplo de uso (Curl)
```bash
curl -X DELETE \
  'http://localhost:8080/api/budgets/1' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}'

```

#### Respuesta exitosa (204)
No content

---

### Listar alertas
`GET /api/alerts`

Listar las alertas de presupuesto

#### Ejemplo de uso (Curl)
```bash
curl -X GET \
  'http://localhost:8080/api/alerts' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}'

```

#### Respuesta exitosa (200 OK)
```json
[
  {
    "id": 1,
    "message": "Has superado el 80% del presupuesto en la categoría Comida",
    "createdAt": "2025-12-21T16:50:45.968Z",
    "read": false
  },
  {
    "id": 2,
    "message": "Nuevo presupuesto creado para la categoría Transporte",
    "createdAt": "2025-12-20T10:15:12.123Z",
    "read": true
  }
]

```
