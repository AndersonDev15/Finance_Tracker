← [Volver al API Guide General](API_GUIDE.md)


## Auth

---


### Registro de usuario
`POST /api/auth/register`

Registra un nuevo usuario en el sistema.

#### Request body
```json
{
  "email": "usuario@ejemplo.com",
  "password": "password123",
  "firstName": "Juan",
  "lastName": "Pérez"
}

```

#### Ejemplo de uso (Curl)
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "usuario@ejemplo.com",
    "password": "password123",
    "firstName": "Juan",
    "lastName": "Pérez"
  }'

```

#### Respuesta exitosa (200 OK)
```json
{
  "message": "Usuario registrado correctamente"
}

```

#### Errores
**400- Datos invalidos**
```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "El email ya esta registrado",
  "path": "/api/auth/register",
  "errors": [
    {
      "error": "BUSINESS_ERROR",
      "message": "Error en la lógica de negocio",
      "details": [
        "El email ya esta registrado"
      ]
    }
  ],
  "timestamp": "2025-12-21T09:09:06.4535979"
}
```

---

### Login de usuario
`POST /api/auth/login`

Autentica al usuario y devuelve un JWT para acceder a los endpoints protegidos.
#### Request body
```json
{
  "email": "usuario@ejemplo.com",
  "password": "password123"
}

```

#### Ejemplo de uso (Curl)
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "usuario@ejemplo.com",
    "password": "password123"
  }'

```

#### Respuesta exitosa (200 OK)
```json
"eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c3Vhcmlv..."
```

#### Errores
**500 – Error interno (credenciales incorrectas)**
```json
{
  "status": 500,
  "error": "Internal Server Error",
  "message": "Bad credentials",
  "path": "uri=/api/auth/login",
  "errors": null,
  "timestamp": "2025-12-21T09:13:59.1466864"
}
```

---

### Obtener perfil 
`GET /api/users/me`

Obtener perfil del usuario autenticado

#### Ejemplo de uso (Curl)
```bash
curl -X GET \
  'http://localhost:8080/api/users/me' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}'

```

#### Respuesta exitosa (200 OK)
```json
{
  "email": "usuario@ejemplo.com",
  "firstName": "Juan",
  "lastName": "Pérez",
  "createdAt": "2025-12-21T17:04:58.860"
}

```

---

---

### Actualizar perfil
`PUT /api/users/me`

Obtener perfil del usuario autenticado

#### Request body
```json
{
  "firstName": "Juan",
  "lastName": "Pérez"
}

```

#### Ejemplo de uso (Curl)
```bash
curl -X PUT \
  'http://localhost:8080/api/users/me' \
  -H 'accept: */*' \
  -H 'Authorization: Bearer {token}' \
  -H 'Content-Type: application/json' \
  -d '{
    "firstName": "Juan",
    "lastName": "Pérez"
  }'

```

#### Respuesta exitosa (200 OK)
```json
{
  "email": "usuario@ejemplo.com",
  "firstName": "Juan",
  "lastName": "Pérez",
  "createdAt": "2025-12-21T17:05:28.072"
}

```