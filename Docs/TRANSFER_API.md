← [Volver al API Guide General](API_GUIDE.md)

# Transferencia

---

### Transferir entre cuentas
`POST /api/transfers`

Hacer tranferencias de dinero entre cuentas del mismo usuario
#### Request body
```json
{
  "sourceAccountId": 1,
  "destinationAccountId": 2,
  "amount": 50000
}

```

#### Ejemplo de uso (Curl)
```bash
curl -X POST \
  'http://localhost:8080/api/transfers' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}' \
  -H 'Content-Type: application/json' \
  -d '{
    "sourceAccountId": 1,
    "destinationAccountId": 2,
    "amount": 50000
  }'

```

#### Respuesta exitosa (200 OK)
```json
{
  "id": 10,
  "sourceAccountName": "Cuenta principal",
  "destinationAccountName": "Cuenta ahorros",
  "amount": 50000,
  "createdAt": "2025-12-21T16:56:13.197"
}

```

#### Errores
**400 - Fondos insuficientes**
```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Fondos insuficientes en la cuenta origen",
  "path": "/api/transfers",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "Fondos insuficientes en la cuenta origen"
      ]
    }
  ],
  "timestamp": "2025-12-21T16:58:40.123"
}

```