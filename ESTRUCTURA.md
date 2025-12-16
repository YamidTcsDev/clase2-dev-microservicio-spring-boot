# 📁 Estructura del Proyecto

```
clase2-dev-microservicio-spring-boot/
│
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 java/
│   │   │   └── 📁 com/banco/clientes/
│   │   │       ├── 📁 config/
│   │   │       │   └── SwaggerConfig.java
│   │   │       │
│   │   │       ├── 📁 controller/
│   │   │       │   └── ClienteController.java
│   │   │       │
│   │   │       ├── 📁 dto/
│   │   │       │   ├── ClienteRequestDTO.java
│   │   │       │   └── ClienteResponseDTO.java
│   │   │       │
│   │   │       ├── 📁 exception/
│   │   │       │   ├── ClienteNotFoundException.java
│   │   │       │   ├── DocumentoDuplicadoException.java
│   │   │       │   ├── EmailDuplicadoException.java
│   │   │       │   ├── MenorDeEdadException.java
│   │   │       │   ├── ErrorResponse.java
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       │
│   │   │       ├── 📁 model/
│   │   │       │   ├── Cliente.java
│   │   │       │   ├── TipoDocumento.java (enum)
│   │   │       │   └── EstadoCliente.java (enum)
│   │   │       │
│   │   │       ├── 📁 repository/
│   │   │       │   └── ClienteRepository.java
│   │   │       │
│   │   │       ├── 📁 service/
│   │   │       │   ├── ClienteService.java (interface)
│   │   │       │   └── ClienteServiceImpl.java
│   │   │       │
│   │   │       └── SistemaBancoClientesApplication.java (Main)
│   │   │
│   │   └── 📁 resources/
│   │       ├── application.yml
│   │       └── data.sql
│   │
│   └── 📁 test/
│       └── 📁 java/
│           └── 📁 com/banco/clientes/
│               └── 📁 service/
│                   └── ClienteServiceImplTest.java
│
├── 📁 gradle/
│   └── 📁 wrapper/
│       └── gradle-wrapper.properties
│
├── .gitignore
├── build.gradle
├── settings.gradle
├── gradlew.bat (Windows)
├── README.md
└── CURL_COLLECTION.md

```

## 🎯 Componentes Principales

### 🌐 Controller Layer
- **ClienteController**: Endpoints REST API
  - POST /api/clientes (Crear)
  - GET /api/clientes (Listar)
  - GET /api/clientes/{id} (Obtener)
  - PUT /api/clientes/{id} (Actualizar)
  - DELETE /api/clientes/{id} (Eliminar)

### 💼 Service Layer
- **ClienteService**: Interface con contratos
- **ClienteServiceImpl**: Lógica de negocio
  - Validaciones (documento único, email único, mayor edad)
  - Transformación Entity ↔ DTO
  - Transacciones

### 🗄️ Repository Layer
- **ClienteRepository**: JpaRepository con queries personalizadas
  - findByDocumentoIdentidadAndTipoDocumento
  - findByEmail
  - findByFilters (estado, tipoDocumento)

### 📦 Model Layer
- **Cliente**: Entidad JPA con anotaciones
- **TipoDocumento**: Enum (CC, CE, NIT, PASAPORTE)
- **EstadoCliente**: Enum (ACTIVO, INACTIVO, BLOQUEADO)

### 📝 DTO Layer
- **ClienteRequestDTO**: Input con validaciones
- **ClienteResponseDTO**: Output con datos completos

### ⚠️ Exception Layer
- **GlobalExceptionHandler**: Manejo centralizado
- Excepciones personalizadas por caso de uso

### ⚙️ Config Layer
- **SwaggerConfig**: Configuración OpenAPI

## 📊 Tecnologías por Capa

| Capa | Tecnologías |
|------|-------------|
| **Controller** | Spring Web, Validation, Swagger |
| **Service** | Spring Transaction, Lombok, SLF4J |
| **Repository** | Spring Data JPA, H2 Database |
| **Model** | JPA, Hibernate, Jakarta Persistence |
| **Testing** | JUnit 5, Mockito, Spring Test |

## 🔄 Flujo de Datos

```
HTTP Request
    ↓
Controller (REST API)
    ↓
Service (Validaciones de Negocio)
    ↓
Repository (Acceso a Datos)
    ↓
H2 Database (In-Memory)
    ↓
Repository
    ↓
Service (Transformación DTO)
    ↓
Controller
    ↓
HTTP Response (JSON)
```

## 📈 Dependencias Principales

```gradle
✓ Spring Boot 3.2.0
✓ Spring Data JPA
✓ Spring Validation
✓ H2 Database
✓ SpringDoc OpenAPI 2.3.0
✓ Lombok
✓ JUnit 5
✓ Mockito
```

## 🧪 Tests

```
ClienteServiceImplTest
├── testCrearCliente_Success ✓
├── testCrearCliente_DocumentoDuplicado ✓
├── testCrearCliente_EmailDuplicado ✓
├── testCrearCliente_MenorDeEdad ✓
├── testObtenerCliente_Existe ✓
├── testObtenerCliente_NoExiste ✓
├── testActualizarCliente_Success ✓
├── testEliminarCliente ✓
└── testListarClientes ✓
```

Cobertura: **>80%**

## 🚀 Comandos Rápidos

```bash
# Compilar
gradlew.bat build

# Ejecutar
gradlew.bat bootRun

# Tests
gradlew.bat test

# Limpiar
gradlew.bat clean
```
