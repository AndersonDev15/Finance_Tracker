← [Volver al API Guide General](API_GUIDE.md)

# Transactions

---

## Categorias
Las categorías permiten clasificar las transacciones de ingresos y gastos.
Pueden ser por defecto o personalizadas por el usuario.

### Crear categoría
`POST /api/categories`

Crea una nueva categoría personalizada para el usuario autenticado.

#### Request body
```json
{
  "name": "Supermercado",
  "type": "EXPENSE",
  "color": "#FF5733",
  "icon": "shopping-cart"
}

```
#### Ejemplo de uso (Curl)
```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
    "name": "Supermercado",
    "type": "EXPENSE",
    "color": "#FF5733",
    "icon": "shopping-cart"
  }'

```
#### Respuesta exitosa (200 OK)
```json
{
  "id": 1,
  "name": "Supermercado",
  "type": "EXPENSE",
  "color": "#FF5733",
  "icon": "shopping-cart",
  "default": false
}
```
#### Errores
**400 - Datos invalidos**
```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Ya tienes una categoría con ese nombre o ya existe como predeterminada",
  "path": "/api/categories",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Ya tienes una categoría con ese nombre o ya existe como predeterminada"
      ]
    }
  ],
  "timestamp": "2025-12-21T10:04:53.0220259"
}
```

---

### Actualizar categoria
`PUT /api/categories/{id}`

Actualiza una categoría propia del usuario autenticado.
>No se pueden modificar categorías por defecto ni de otros usuarios
#### Request body
```json
{
  "name": "Supermercado",
  "type": "EXPENSE",
  "color": "#FF5733",
  "icon": "shopping-cart"
}

```
#### Ejemplo de uso (Curl)
```bash
curl -X 'PUT' \
  'http://localhost:8080/api/categories/26' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}' \
  -H 'Content-Type: application/json' \
  -d '{
 "name": "Supermercado",
    "type": "EXPENSE",
    "color": "#FF5733",
    "icon": "shopping-cart"
}'
```
#### Respuesta exitosa (200 OK)
```json
{
  "id": 26,
  "name": "Supermercado",
  "type": "EXPENSE",
  "color": "#FF5733",
  "icon": "shopping-cart",
  "default": false
}

```

---

### Listar categorías
`GET /api/categories`

Actualiza una categoría propia del usuario autenticado.
>No se pueden modificar categorías por defecto ni de otros usuarios


#### Ejemplo de uso (Curl)
```bash
curl -X GET http://localhost:8080/api/categories \
  -H "Authorization: Bearer {token}"

```
#### Respuesta exitosa (200 OK)
```json
[
  {
    "id": 12,
    "name": "Salario",
    "type": "INCOME",
    "color": "#4CAF50",
    "icon": "bi-cash-stack",
    "default": true
  },
  {
    "id": 26,
    "name": "Inconvenientes",
    "type": "EXPENSE",
    "color": "Gris",
    "icon": "Desventaja",
    "default": false
  }
]


```

---

### Eliminar categorías
`DELETE /api/categories/{id}`

Elimina una categoría propia del usuario.
>No se pueden eliminar categorías por defecto
>No se pueden eliminar categorías por defecto 


#### Ejemplo de uso (Curl)
```bash
curl -X GET http://localhost:8080/api/categories \
  -H "Authorization: Bearer {token}"

```
#### Respuesta exitosa (204)
```json
"sin contenido"

```

#### Errores
**403 - Acceso negado**
```json
{ "status": 403, 
  "error": "Forbidden", 
  "message": "No puedes modificar una categoría que no te pertenece", 
  "path": "/api/categories/21", 
  "errors": 
    [ 
      { "error": "BUSINESS_ERROR",
        "message": "Error en la lógica de negocio", 
        "details": [ "No puedes modificar una categoría que no te pertenece" ] } 
    ], 
  "timestamp": "2025-12-21T10:10:44.1110727" }
```

---

## Transacciones

### Crear transaccion
`POST /api/transactions`

Registra una nueva transacción de tipo INGRESO o GASTO y actualiza el balance de la cuenta correspondiente.

#### Request body
```json
{
  "amount": 150000,
  "description": "Pago de salario",
  "date": "2025-12-21",
  "transactionType": "INCOME",
  "categoryId": 1,
  "accountId": 2
}

```

#### Ejemplo de uso (Curl)
```bash
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
    "amount": 150000,
    "description": "Pago de salario",
    "date": "2025-12-21",
    "transactionType": "INCOME",
    "categoryId": 1,
    "accountId": 2
  }'
```

#### Respuesta exitosa (200 OK)
```bash
{
  "id": 10,
  "amount": 150000,
  "description": "Pago de salario",
  "date": "2025-12-21",
  "transactionType": "INCOME",
  "categoryName": "Salario",
  "accountName": "Cuenta principal"
}

```

#### Errores
**400 – Datos inválidos**
```json
{
  "status": 400,
  "error": "BAD_REQUEST",
  "message": "Error de validación",
  "path": "/api/transactions",
  "errors": [
    {
      "error": "VALIDATION_ERROR",
      "message": "Los datos de entrada son inválidos",
      "details": [
        "amount: El monto es obligatorio"
      ]
    }
  ],
  "timestamp": "2025-12-21T11:03:35.4922956"
}
```
**404 – Recurso no encontrado**
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Categoria no encontrada",
  "path": "/api/transactions",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Categoria no encontrada"
      ]
    }
  ],
  "timestamp": "2025-12-21T11:01:49.9093825"
}
```

---

### Actualizar transacción
`PUT /api/transactions/{id}`

Actualizar una transaccion existente

#### Request body
```json
{
  "amount": 50000,
  "description": "Compra supermercado",
  "date": "2025-12-21",
  "transactionType": "EXPENSE",
  "categoryId": 14,
  "accountId": 6
}

```
#### Ejemplo de uso (Curl)
```bash
curl -X PUT \
  'http://localhost:8080/api/transactions/10' \
  -H 'Content-Type: application/json' \
  -H 'Authorization: Bearer {token}' \
  -d '{
    "amount": 50000,
    "description": "Compra supermercado",
    "date": "2025-12-21",
    "transactionType": "EXPENSE",
    "categoryId": 14,
    "accountId": 6
  }'

```

#### Respuesta exitosa (200 OK)
```json
{
  "id": 10,
  "amount": 50000,
  "description": "Compra supermercado",
  "date": "2025-12-21",
  "transactionType": "EXPENSE",
  "categoryName": "Comida",
  "accountName": "Cuenta principal"
}

```

#### Errores
**404 -  Datos invalidos**
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Transacción no encontrada",
  "path": "/api/transactions/10",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Transacción no encontrada"
      ]
    }
  ],
  "timestamp": "2025-12-21T15:20:10.123"
}

```

---

### Listar transacciones
`GET /api/transactions`

Listar las transacciones de un usuario autenticado
#### Ejemplo de uso (Curl)
```bash
curl -X GET \
  'http://localhost:8080/api/transactions' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}'

```

#### Respuesta exitosa (200 OK)
```json
[
  {
    "id": 10,
    "amount": 50000,
    "description": "Compra supermercado",
    "date": "2025-12-21",
    "transactionType": "EXPENSE",
    "categoryName": "Comida",
    "accountName": "Cuenta principal"
  },
  {
    "id": 11,
    "amount": 1500000,
    "description": "Pago salario",
    "date": "2025-12-20",
    "transactionType": "INCOME",
    "categoryName": "Salario",
    "accountName": "Cuenta nómina"
  }
]

```

---

### Eliminar transacción
`DELETE /api/transactions/{id}`

Eliminar una transaccion existente

#### Ejemplo de uso (Curl)
```bash
curl -X DELETE \
  'http://localhost:8080/api/transactions/4' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}'

```

#### Respuesta exitosa (204)
No content

#### Errores
**404 -  Datos invalidos**
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Transacción no encontrada",
  "path": "/api/transactions/4",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Transacción no encontrada"
      ]
    }
  ],
  "timestamp": "2025-12-21T11:13:04.5466796"
}

```

---

### Obtener resumen financiero mensual
`GET /api/summary`
Devuelve un resumen financiero del usuario para un mes y año específicos.
Si no se envían parámetros, el sistema puede usar el mes y año actual.
#### Ejemplo de uso (Curl)
```bash
```

#### Respuesta exitosa (200 OK)
```bash
{
  "month": "Octubre 2025",
  "totalIncome": 3500000,
  "totalExpense": 2200000,
  "balance": 1300000,
  "savingRate": 0.37,
  "financialHealth": "Buena",
  "budgets": [
    {
      "id": 4,
      "year": 2025,
      "month": 1,
      "categoryName": "Comida",
      "amount": 800000,
      "spent": 620000,
      "progess": 77,
      "status": "En_curso"
    },
    {
      "id": 5,
      "year": 2025,
      "month": 2,
      "categoryName": "Transporte",
      "amount": 400000,
      "spent": 390000,
      "progess": 97,
      "status": "Casi completo"
    }
  ]
}

```



