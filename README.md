#  Personal Finance Tracker API
API RESTful  para gestión 
de finanzas personales desarrollada con Spring Boot
que permite a los usuarios controlar sus ingresos, 
gastos, presupuestos y transferencias entre cuentas.

## Características

###  Autenticación y Seguridad
- **Registro y Login** con JWT
- **Spring Security** con filtros de autenticación
- **Validación de propiedad** de recursos por usuario

### Gestión de Cuentas
- **Múltiples cuentas** (Efectivo, Banco, Tarjeta de Crédito)
- **Balance automático** actualizado en tiempo real
- **CRUD completo** de cuentas

### Transacciones y Análisis
- **Transacciones** de ingreso, gasto y transferencia
- **Categorización flexible** (categorías por defecto + personalizadas)
- **Dashboard financiero** con métricas clave:
    - Total ingresos, gastos y balance
    - Tasa de ahorro y salud financiera
    - Progreso de presupuestos

###  Sistema de Presupuestos
- **Presupuestos mensuales** por categoría
- **Alertas automáticas** al superar el 80%
- **Seguimiento** del progreso

### Transferencias entre Cuentas
- **Transferencias seguras** entre cuentas del mismo usuario
- **Validación de fondos** y propiedad
- **Historial completo** de movimientos

## Arquitectura
### Diagrama del sistema.

```plaintext
┌─────────────────┐    ┌──────────────────┐    ┌─────────────────┐
│   Client        │    │   Spring Boot    │    │   MySQL         │
│ (Postman/       │<-->│   Backend        │<-->│   Database      │
│  Frontend)      │    │   REST API       │    │                 │
└─────────────────┘    └──────────────────┘    └─────────────────┘
                              │
                      ┌───────v────────┐
                      │  Spring        │
                      │  Security + JWT│
                      └────────────────┘
```


### Tecnologías Utilizadas
- **Backend**: Spring Boot 3, Spring Security, Spring Data JPA
- **Base de Datos**: MySQL 8.0
- **Autenticación**: JWT (JSON Web Tokens)
- **Validación**: Bean Validation API
- **Herramientas**: Maven, Git

## Estructura del Proyecto.
```plaintext
finance-tracker/
├── src/main/java/com/name/finance/
│   ├── config/          # Configuraciones (Security, Web)
│   ├── controller/      # Controladores REST
│   ├── dto/             # Objetos de Transferencia de Datos
│   ├── entity/          # Entidades JPA
│   ├── repository/      # Repositorios Spring Data
│   ├── service/         # Lógica de negocio
│   └── exception/       # Excepciones personalizadas
├── src/main/resources/
│   ├── application.properties
│
├── pom.xml
└── README.md
```



## Documentacion API

### Endpoints Principales

| Método | Endpoint           | Descripción                |
|--------|--------------------|----------------------------|
| POST   | /api/auth/register | Registro de usuario        |
| POST   | /api/auth/login    | Login y obtención de JWT   |
| GET    | /api/accounts      | Listar cuentas del usuario |
| POST   | /api/accounts      | Crear nueva cuenta         |
| GET    | /api/transactions  | Listar transacciones       |
| POST   | /api/transactions  | Crear transacción          |
| POST   | /api/transfers     | Transferir entre cuentas   |
| GET    | /api/budgets       | Listar presupuestos        |
| POST   | /api/budgets       | Crear presupuesto          |
| GET    | /api/summary       | Resumen financiero         |

### Ejemplos de Uso

**1.  Registro de Usuario**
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

**2.  Login**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "usuario@ejemplo.com",
    "password": "password123"
  }'
```

**3. Crear Transacción (Autenticado)**
```bash
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer {token}" \
  -d '{
    "amount": 150000.00,
    "description": "Compra supermercado",
    "date": "2025-01-15",
    "type": "EXPENSE",
    "categoryId": 1,
    "accountId": 1
  }'
```

**4. Obtener Resumen Financiero**
```bash
curl -X GET "http://localhost:8080/api/summary?month=1&year=2025" \
  -H "Authorization: Bearer {token}"
```

## Caracteristicas Tecnicas

### Implementadas

| Característica               | Descripción                                                |
|------------------------------|------------------------------------------------------------|
| Arquitectura en capas        | Separación clara Controller-Service-Repository             |
| Seguridad JWT                | Autenticación con Spring Security                          |
| Validación de datos          | Bean Validation con mensajes personalizados                |
| Manejo global de excepciones | @ControllerAdvice con respuestas estandarizadas            |
| Transacciones atómicas       | Consistencia de datos en operaciones críticas              |
| Balance automático           | Actualización en tiempo real de saldos                     |
| Cálculos financieros         | Tasa de ahorro, salud financiera, progreso de presupuestos |
| Swagger                      | Implementacion de la documentación Swagger                  |

### Flujos implementados
1. Transacciones con reversión automática de balances
2. Transferencias entre cuentas con validación de fondos
3. Sistema de presupuestos con alertas al 80 gastado%
4. Categorías por defecto + personalizadas por usuario
5. Validación de propiedad en todos los recursos


### Manejo de Excepciones
El sistema incluye excepciones personalizadas para casos específicos:

| Excepción                    | Código HTTP | Descripción            |
|------------------------------|-------------|------------------------|
| InsufficientBalanceException | 400         | Fondos insuficientes   |
| ResourceNotFoundException    | 404         | Recurso no encontrado  |
| UnauthorizedAccessException  | 403         | Acceso no autorizado   |
| DuplicateResourceException   | 409         | Recurso duplicado      |
| IllegalOperationException    | 400         | Operación no permitida |

## Autor
Anderson Diaz. <br/>
Proyecto Personal - 2025


