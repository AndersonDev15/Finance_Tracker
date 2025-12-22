← [Volver al API Guide General](API_GUIDE.md)

# Accounts

---

### Crear cuenta
`POST /api/accounts`

Crea una nueva cuenta financiera asociada al usuario autenticado.
#### Request body
```json
{
  "name": "Cuenta principal",
  "accountType": "CASH",
  "balance": 200000
}

```

#### Ejemplo de uso (Curl)
```bash
curl -X POST http://localhost:8080/api/accounts \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
  "name": "Cuenta principal",
  "accountType": "CASH",
  "balance": 200000
}

```

#### Respuesta exitosa (200 OK)
```json
{
  "id": 1,
  "name": "Cuenta principal",
  "accountType": "CASH",
  "balance": 200000,
  "createAt": "2025-12-21T14:24:03.077Z"
}

```

#### Errores
**400 - Datos Invalidos**
```json
{
  "status": 400,
  "error": "BAD_REQUEST",
  "message": "Error de validación",
  "path": "/api/accounts",
  "errors": [
    {
      "error": "VALIDATION_ERROR",
      "message": "Los datos de entrada son inválidos",
      "details": [
        "name: El nombre de la cuenta es obligatorio"
      ]
    }
  ],
  "timestamp": "2025-12-21T09:28:05.4500684"
}
```

---

### Actualizar cuenta
`PUT /api/accounts/{id}`

Actualiza la información de una cuenta existente del usuario autenticado.
>Solo el propietario de la cuenta puede modificarla.
#### Request body
```json
{
  "name": "Cuenta actualizada",
  "accountType": "CASH",
  "balance": 50000
}

```
#### Ejemplo de uso (Curl)
```bash
curl -X PUT http://localhost:8080/api/accounts/1 \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
    "name": "Cuenta actualizada",
    "accountType": "CASH",
    "balance": 50000
  }'

```
#### Respuesta exitosa (200 OK)
```json
{
  "id": 1,
  "name": "Cuenta actualizada",
  "accountType": "CASH",
  "balance": 50000,
  "createAt": "2025-12-21T14:31:40.454Z"
}

```
#### Errores
**404 - Cuenta no encontrada**
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Cuenta no encontrada",
  "path": "/api/accounts/8",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Cuenta no encontrada"
      ]
    }
  ],
  "timestamp": "2025-12-21T09:40:20.6093525"
}
```

---

### Listar cuentas del usuario
`GET /api/accounts`

Obtiene todas las cuentas asociadas al usuario autenticado.

#### Ejemplo de uso (Curl)
```bash
curl -X GET http://localhost:8080/api/accounts \
  -H "Authorization: Bearer {token}"

```
#### Respuesta exitosa (200 OK)
```json
[
  {
    "id": 6,
    "name": "Cuenta principal",
    "accountType": "CASH",
    "balance": 500000,
    "createAt": "2025-12-21T09:39:01"
  }
]

```

---

### Eliminar cuenta
`DELETE /api/accounts/{id}`

Elimina una cuenta específica del usuario autenticado.
>Solo se pueden eliminar cuentas propiedad del usuario
La cuenta debe tener balance = 0

#### Ejemplo de uso (Curl)
```bash
curl -X DELETE http://localhost:8080/api/accounts/6 \
  -H "Authorization: Bearer {token}"

```
#### Respuesta exitosa (204 OK)
No retorna cuerpo.
>La cuenta fue eliminada correctamente.
#### Errores
**403 – Regla de negocio**
```json
{
  "status": 403,
  "error": "Forbidden",
  "message": "No se puede eliminar una cuenta con saldo distinto de 0",
  "path": "/api/accounts/6",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "No se puede eliminar una cuenta con saldo distinto de 0"
      ]
    }
  ],
  "timestamp": "2025-12-21T09:45:34.9533932"
}

```
**404 – Cuenta no encontrada**
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Cuenta no encontrada",
  "path": "/api/accounts/8",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Cuenta no encontrada"
      ]
    }
  ],
  "timestamp": "2025-12-21T09:44:18.4269723"
}

```

