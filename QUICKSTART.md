# 🚀 Guía de Inicio Rápido

## ⚡ Iniciar el Proyecto en 3 Pasos

### Paso 1: Compilar
```bash
gradlew.bat clean build
```

### Paso 2: Ejecutar
```bash
gradlew.bat bootRun
```

### Paso 3: Probar
Abre tu navegador en:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **H2 Console**: http://localhost:8080/h2-console

---

## 🧪 Probar los Endpoints

### Método 1: Swagger UI (Recomendado)
1. Ir a: http://localhost:8080/swagger-ui.html
2. Expandir el endpoint deseado
3. Click en "Try it out"
4. Llenar los datos
5. Click en "Execute"

### Método 2: cURL
Ver archivo `CURL_COLLECTION.md` con todos los ejemplos

### Método 3: Postman/Insomnia
Importar la URL de OpenAPI:
```
http://localhost:8080/api-docs
```

---

## 📊 Verificar Datos Iniciales

### Opción 1: API
```bash
curl http://localhost:8080/api/clientes
```

### Opción 2: H2 Console
1. Ir a: http://localhost:8080/h2-console
2. **JDBC URL**: `jdbc:h2:mem:bancodb`
3. **Usuario**: `sa`
4. **Password**: (dejar vacío)
5. Click "Connect"
6. Ejecutar query:
```sql
SELECT * FROM clientes;
```

---

## 🎯 Pruebas Rápidas

### 1. Crear un cliente
```bash
curl -X POST http://localhost:8080/api/clientes ^
  -H "Content-Type: application/json" ^
  -d "{\"documentoIdentidad\":\"5566778899\",\"tipoDocumento\":\"CC\",\"nombres\":\"Test\",\"apellidos\":\"Usuario\",\"email\":\"test@example.com\",\"telefono\":\"+57 310 111 2222\",\"fechaNacimiento\":\"1995-01-15\"}"
```

### 2. Listar clientes
```bash
curl http://localhost:8080/api/clientes
```

### 3. Obtener cliente por ID
```bash
curl http://localhost:8080/api/clientes/1
```

### 4. Actualizar cliente
```bash
curl -X PUT http://localhost:8080/api/clientes/1 ^
  -H "Content-Type: application/json" ^
  -d "{\"documentoIdentidad\":\"1234567890\",\"tipoDocumento\":\"CC\",\"nombres\":\"Juan Pablo\",\"apellidos\":\"Pérez González\",\"email\":\"juan.perez@banco.com\",\"telefono\":\"+57 320 999 8888\",\"fechaNacimiento\":\"1990-05-15\",\"estado\":\"ACTIVO\"}"
```

### 5. Eliminar cliente (lógico)
```bash
curl -X DELETE http://localhost:8080/api/clientes/3
```

---

## 🧪 Ejecutar Tests

```bash
gradlew.bat test
```

Ver reporte en:
```
build/reports/tests/test/index.html
```

---

## 🔍 Verificar Logs

Los logs se mostrarán en la consola donde ejecutaste `bootRun`.

Para ver solo logs de la aplicación:
```bash
gradlew.bat bootRun --console=plain | findstr "com.banco"
```

---

## ⚠️ Solución de Problemas

### Error: "JAVA_HOME not set"
```bash
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%
```

### Error: "Port 8080 already in use"
1. Cambiar puerto en `application.yml`:
```yaml
server:
  port: 8081
```

2. O matar el proceso en puerto 8080:
```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F
```

### Error: "Cannot connect to H2"
La base de datos es **in-memory**, se crea al iniciar la app.
- Asegúrate que la aplicación esté corriendo
- JDBC URL debe ser: `jdbc:h2:mem:bancodb`

---

## 📦 Datos Iniciales Disponibles

El sistema carga automáticamente 5 clientes de prueba:

| ID | Nombre | Tipo Doc | Estado |
|----|--------|----------|--------|
| 1 | Juan Carlos Pérez | CC | ACTIVO |
| 2 | María Fernanda García | CE | ACTIVO |
| 3 | Tecnología Avanzada | NIT | ACTIVO |
| 4 | John Michael Smith | PASAPORTE | INACTIVO |
| 5 | Ana Patricia Rodríguez | CC | BLOQUEADO |

---

## 🎓 Siguientes Pasos

1. ✅ Explorar Swagger UI
2. ✅ Probar todos los endpoints
3. ✅ Verificar validaciones (documento duplicado, menor edad, etc.)
4. ✅ Ver la base de datos en H2 Console
5. ✅ Ejecutar los tests unitarios
6. ✅ Revisar los logs de la aplicación

---

## 📚 Documentación Adicional

- **README.md**: Documentación completa
- **ESTRUCTURA.md**: Arquitectura del proyecto
- **CURL_COLLECTION.md**: Colección completa de pruebas
- **Swagger UI**: Documentación interactiva

---

## 🆘 Ayuda

Si tienes problemas:
1. Verifica que Java 17+ esté instalado: `java -version`
2. Limpia y recompila: `gradlew.bat clean build`
3. Revisa los logs en la consola
4. Verifica que puerto 8080 esté libre

---

**¡Proyecto listo para usar! 🎉**
