# Sistema Bancario - Módulo de Gestión de Clientes

Sistema de gestión de clientes para entidad bancaria desarrollado con Spring Boot 3.2, siguiendo arquitectura Clean Architecture en 3 capas.

## 🏗️ Arquitectura

```
com.banco.clientes/
├── controller/          # Capa de presentación (REST API)
├── service/             # Capa de lógica de negocio
├── repository/          # Capa de acceso a datos
├── model/               # Entidades JPA y Enums
├── dto/                 # Objetos de transferencia de datos
├── exception/           # Manejo de excepciones
└── config/              # Configuraciones (Swagger)
```

## 🚀 Stack Tecnológico

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Gradle 8.x**
- **SpringDoc OpenAPI 3** (Swagger)
- **Lombok**
- **JUnit 5 + Mockito**

## 📋 Características Principales

### Funcionalidades
- ✅ CRUD completo de clientes
- ✅ Validaciones de negocio (documento único, email único, mayor de edad)
- ✅ Paginación y ordenamiento
- ✅ Filtros por estado y tipo de documento
- ✅ Eliminación lógica
- ✅ Documentación automática con Swagger
- ✅ Manejo centralizado de excepciones
- ✅ Tests unitarios con Mockito

### Validaciones Implementadas
- Documento único por tipo (no duplicados)
- Email único en el sistema
- Cliente mayor de 18 años
- Teléfono formato colombiano: `+57 3XX XXX XXXX`
- Estados: ACTIVO, INACTIVO, BLOQUEADO

## 🛠️ Instalación y Ejecución

### Prerrequisitos
- Java 17 o superior
- Gradle 8.x (o usar wrapper incluido)

### Clonar y Ejecutar

```bash
# Clonar el repositorio
git clone <repository-url>
cd clase2-dev-microservicio-spring-boot

# Compilar el proyecto
./gradlew clean build

# Ejecutar la aplicación
./gradlew bootRun
```

La aplicación estará disponible en: `http://localhost:8080`

### Ejecutar Tests

```bash
# Ejecutar todos los tests
./gradlew test

# Ver reporte de cobertura
./gradlew test jacocoTestReport
```

## 📚 Documentación API

### Swagger UI
Acceder a la documentación interactiva:
- **URL**: http://localhost:8080/swagger-ui.html
- **API Docs JSON**: http://localhost:8080/api-docs

### Consola H2 Database
Acceder a la base de datos H2:
- **URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:bancodb`
- **Usuario**: `sa`
- **Password**: (vacío)

## 🔗 Endpoints API

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/api/clientes` | Crear nuevo cliente |
| GET | `/api/clientes` | Listar clientes (paginado) |
| GET | `/api/clientes/{id}` | Obtener cliente por ID |
| PUT | `/api/clientes/{id}` | Actualizar cliente |
| DELETE | `/api/clientes/{id}` | Eliminar cliente (lógico) |

### Parámetros de Paginación

- `page`: Número de página (default: 0)
- `size`: Tamaño de página (default: 10)
- `sort`: Campo de ordenamiento (default: id)
- `direction`: Dirección (asc/desc, default: asc)

### Filtros Opcionales

- `estado`: ACTIVO, INACTIVO, BLOQUEADO
- `tipoDocumento`: CC, CE, NIT, PASAPORTE

## 📝 Ejemplos de Uso

### 1. Crear Cliente

```bash
curl -X POST http://localhost:8080/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "1234567890",
    "tipoDocumento": "CC",
    "nombres": "Juan Carlos",
    "apellidos": "Pérez González",
    "email": "juan.perez@example.com",
    "telefono": "+57 310 123 4567",
    "fechaNacimiento": "1990-05-15",
    "estado": "ACTIVO"
  }'
```

**Respuesta (201 Created):**
```json
{
  "id": 1,
  "documentoIdentidad": "1234567890",
  "tipoDocumento": "CC",
  "nombres": "Juan Carlos",
  "apellidos": "Pérez González",
  "email": "juan.perez@example.com",
  "telefono": "+57 310 123 4567",
  "fechaNacimiento": "1990-05-15",
  "estado": "ACTIVO",
  "fechaCreacion": "2025-12-16T10:30:00",
  "fechaActualizacion": "2025-12-16T10:30:00"
}
```

### 2. Listar Clientes (con paginación y filtros)

```bash
curl "http://localhost:8080/api/clientes?page=0&size=10&sort=nombres&direction=asc&estado=ACTIVO"
```

**Respuesta (200 OK):**
```json
{
  "content": [
    {
      "id": 1,
      "documentoIdentidad": "1234567890",
      "tipoDocumento": "CC",
      "nombres": "Juan Carlos",
      "apellidos": "Pérez González",
      "email": "juan.perez@example.com",
      "telefono": "+57 310 123 4567",
      "fechaNacimiento": "1990-05-15",
      "estado": "ACTIVO",
      "fechaCreacion": "2025-12-16T10:30:00",
      "fechaActualizacion": "2025-12-16T10:30:00"
    }
  ],
  "pageable": {
    "pageNumber": 0,
    "pageSize": 10
  },
  "totalElements": 1,
  "totalPages": 1
}
```

### 3. Obtener Cliente por ID

```bash
curl http://localhost:8080/api/clientes/1
```

### 4. Actualizar Cliente

```bash
curl -X PUT http://localhost:8080/api/clientes/1 \
  -H "Content-Type: application/json" \
  -d '{
    "documentoIdentidad": "1234567890",
    "tipoDocumento": "CC",
    "nombres": "Juan Pablo",
    "apellidos": "Pérez González",
    "email": "juan.perez@example.com",
    "telefono": "+57 320 999 8888",
    "fechaNacimiento": "1990-05-15",
    "estado": "ACTIVO"
  }'
```

### 5. Eliminar Cliente (lógico)

```bash
curl -X DELETE http://localhost:8080/api/clientes/1
```

**Respuesta (204 No Content)**

## 🧪 Tests Unitarios

Los tests implementados incluyen:

- ✅ `testCrearCliente_Success`
- ✅ `testCrearCliente_DocumentoDuplicado_ThrowsException`
- ✅ `testCrearCliente_EmailDuplicado_ThrowsException`
- ✅ `testCrearCliente_MenorDeEdad_ThrowsException`
- ✅ `testObtenerCliente_Existe_RetornaCliente`
- ✅ `testObtenerCliente_NoExiste_ThrowsException`
- ✅ `testActualizarCliente_Success`
- ✅ `testEliminarCliente_CambiaEstadoInactivo`
- ✅ `testListarClientes_RetornaPagina`

**Cobertura**: >80%

## 🔒 Códigos de Respuesta HTTP

| Código | Descripción |
|--------|-------------|
| 200 | OK - Operación exitosa |
| 201 | Created - Cliente creado |
| 204 | No Content - Eliminación exitosa |
| 400 | Bad Request - Validación fallida |
| 404 | Not Found - Cliente no encontrado |
| 409 | Conflict - Documento/Email duplicado |
| 412 | Precondition Failed - Menor de edad |
| 500 | Internal Server Error |

## 📊 Datos Iniciales

El sistema incluye 5 clientes de prueba:
1. Juan Carlos Pérez (CC - ACTIVO)
2. María Fernanda García (CE - ACTIVO)
3. Tecnología Avanzada S.A.S. (NIT - ACTIVO)
4. John Michael Smith (PASAPORTE - INACTIVO)
5. Ana Patricia Rodríguez (CC - BLOQUEADO)

## 🤝 Contribución

1. Fork el proyecto
2. Crea tu rama de feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Apache 2.0 - Ver archivo LICENSE para más detalles

## 👥 Autores

Equipo de Desarrollo - Banco Sistema

## 📞 Contacto

- Email: desarrollo@banco.com
- Web: https://www.banco.com

---

**Nota**: Este es un proyecto educativo para demostrar arquitectura limpia con Spring Boot.
