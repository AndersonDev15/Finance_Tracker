# API GUIDE

Esta guía describe la organización general de la API y enlaza la documentación detallada de cada módulo funcional.

La API está protegida mediante JWT y todos los endpoints (excepto autenticación) requieren un token válido.

---

## Modulos de la API
Cada módulo cuenta con su propia guía de endpoints y ejemplos de uso.

### Autenticación
Registro y login de usuarios

[Autenticación y Usuarios](AUTH_GUIDE.md)

### Cuentas
Gestión de cuentas financieras del usuario

[Cuentas](ACCOUNTS_GUIDE.md)

### Transacciones
Ingresos, gastos y transferencias

[Transacciones y Categorías](TRANSACTION_GUIDE.md)

### Presupuestos
Presupuestos mensuales por categoría

[Presupuestos y Alertas](BUDGET_API.md)

### Transferencias
Transferencias entre las distintas cuentas de un usuario.

[Transferencias](TRANSFER_API.md)

## Errores comunes en endpoints protegidos
Estos errores pueden aparecer en cualquier módulo autenticado.

**401 – No autenticado**

Se devuelve cuando:
- No se envía el token
- El token es inválido o expiró



