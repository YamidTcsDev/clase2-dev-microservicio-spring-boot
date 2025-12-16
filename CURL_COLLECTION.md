# 🏦 Sistema Bancario - Módulo de Clientes

## Colección de Pruebas (cURL)

### 📝 Variables
```bash
BASE_URL=http://localhost:8080
```

---

## 1️⃣ Crear Cliente - Exitoso

```bash
curl -X POST ${BASE_URL}/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "5566778899",
    "tipoDocumento": "CC",
    "nombres": "Carlos Alberto",
    "apellidos": "Gómez Ramírez",
    "email": "carlos.gomez@newbank.com",
    "telefono": "+57 311 222 3333",
    "fechaNacimiento": "1995-07-10",
    "estado": "ACTIVO"
  }'
```

---

## 2️⃣ Crear Cliente - Documento Duplicado (Error 409)

```bash
curl -X POST ${BASE_URL}/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "1234567890",
    "tipoDocumento": "CC",
    "nombres": "Otro Nombre",
    "apellidos": "Otro Apellido",
    "email": "otro@example.com",
    "telefono": "+57 315 444 5555",
    "fechaNacimiento": "1992-03-15"
  }'
```

---

## 3️⃣ Crear Cliente - Email Duplicado (Error 409)

```bash
curl -X POST ${BASE_URL}/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "9999888877",
    "tipoDocumento": "CE",
    "nombres": "Test",
    "apellidos": "Usuario",
    "email": "juan.perez@banco.com",
    "telefono": "+57 318 666 7777",
    "fechaNacimiento": "1988-11-20"
  }'
```

---

## 4️⃣ Crear Cliente - Menor de Edad (Error 412)

```bash
curl -X POST ${BASE_URL}/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "1111222233",
    "tipoDocumento": "CC",
    "nombres": "Menor",
    "apellidos": "De Edad",
    "email": "menor@example.com",
    "telefono": "+57 310 000 1111",
    "fechaNacimiento": "2010-05-15"
  }'
```

---

## 5️⃣ Crear Cliente - Datos Inválidos (Error 400)

```bash
curl -X POST ${BASE_URL}/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "123",
    "tipoDocumento": "CC",
    "nombres": "A",
    "apellidos": "B",
    "email": "email-invalido",
    "telefono": "123456",
    "fechaNacimiento": "2030-01-01"
  }'
```

---

## 6️⃣ Listar Todos los Clientes (Paginado)

```bash
curl -X GET "${BASE_URL}/api/clientes?page=0&size=10&sort=id&direction=asc"
```

---

## 7️⃣ Listar Clientes Activos

```bash
curl -X GET "${BASE_URL}/api/clientes?estado=ACTIVO&page=0&size=10"
```

---

## 8️⃣ Listar Clientes por Tipo de Documento

```bash
curl -X GET "${BASE_URL}/api/clientes?tipoDocumento=CC&page=0&size=10"
```

---

## 9️⃣ Listar Clientes con Filtros Múltiples

```bash
curl -X GET "${BASE_URL}/api/clientes?estado=ACTIVO&tipoDocumento=CC&page=0&size=5&sort=nombres&direction=asc"
```

---

## 🔟 Obtener Cliente por ID - Existente

```bash
curl -X GET ${BASE_URL}/api/clientes/1
```

---

## 1️⃣1️⃣ Obtener Cliente por ID - No Existe (Error 404)

```bash
curl -X GET ${BASE_URL}/api/clientes/999
```

---

## 1️⃣2️⃣ Actualizar Cliente - Exitoso

```bash
curl -X PUT ${BASE_URL}/api/clientes/1 \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "1234567890",
    "tipoDocumento": "CC",
    "nombres": "Juan Pablo",
    "apellidos": "Pérez González",
    "email": "juan.perez@banco.com",
    "telefono": "+57 320 999 8888",
    "fechaNacimiento": "1990-05-15",
    "estado": "ACTIVO"
  }'
```

---

## 1️⃣3️⃣ Actualizar Cliente - Cambiar Estado a BLOQUEADO

```bash
curl -X PUT ${BASE_URL}/api/clientes/2 \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "9876543210",
    "tipoDocumento": "CE",
    "nombres": "María Fernanda",
    "apellidos": "García López",
    "email": "maria.garcia@banco.com",
    "telefono": "+57 315 555 6666",
    "fechaNacimiento": "1985-08-20",
    "estado": "BLOQUEADO"
  }'
```

---

## 1️⃣4️⃣ Actualizar Cliente - Intentar Cambiar Documento (Error)

```bash
curl -X PUT ${BASE_URL}/api/clientes/1 \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "9999999999",
    "tipoDocumento": "CC",
    "nombres": "Juan Carlos",
    "apellidos": "Pérez González",
    "email": "juan.perez@banco.com",
    "telefono": "+57 310 123 4567",
    "fechaNacimiento": "1990-05-15",
    "estado": "ACTIVO"
  }'
```

---

## 1️⃣5️⃣ Eliminar Cliente (Lógico) - Exitoso

```bash
curl -X DELETE ${BASE_URL}/api/clientes/3
```

---

## 1️⃣6️⃣ Eliminar Cliente - No Existe (Error 404)

```bash
curl -X DELETE ${BASE_URL}/api/clientes/999
```

---

## 📊 Verificar Cliente Eliminado (Estado INACTIVO)

```bash
curl -X GET ${BASE_URL}/api/clientes/3
```

---

## 🔍 Búsqueda de Clientes Inactivos

```bash
curl -X GET "${BASE_URL}/api/clientes?estado=INACTIVO&page=0&size=10"
```

---

## 🔍 Búsqueda de Clientes Bloqueados

```bash
curl -X GET "${BASE_URL}/api/clientes?estado=BLOQUEADO&page=0&size=10"
```

---

## 📝 Notas

- Todos los ejemplos asumen que el servidor está corriendo en `http://localhost:8080`
- Los IDs en los ejemplos pueden variar según el orden de creación
- Para Windows PowerShell, usa `$BASE_URL` en lugar de `${BASE_URL}`
- Los clientes creados en `data.sql` tienen IDs del 1 al 5

## 🎯 Respuestas Esperadas

### Exitosas
- **201 Created**: Cliente creado
- **200 OK**: Consulta exitosa o actualización
- **204 No Content**: Eliminación exitosa

### Errores
- **400 Bad Request**: Validación de campos
- **404 Not Found**: Cliente no encontrado
- **409 Conflict**: Documento o email duplicado
- **412 Precondition Failed**: Menor de edad
