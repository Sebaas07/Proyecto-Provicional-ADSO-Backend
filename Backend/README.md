# Tareas API — Spring Boot + MongoDB + JWT

API REST para gestión de tareas con roles **ESTUDIANTE** y **PROFESOR**.

---

## Requisitos

- Java 21
- Maven 3.9+
- MongoDB Atlas (o local)

---

## Configuración rápida

1. Copia el archivo de entorno:
   ```bash
   cp .env.example .env
   ```

2. Completa `.env` con tus valores:
   ```
   MONGO_USER=tu_usuario
   MONGO_PASS=tu_password
   JWT_SECRET=<clave Base64 de al menos 256 bits>
   ```
   Genera una clave segura con:
   ```bash
   openssl rand -base64 64
   ```

3. Ejecuta el proyecto:
   ```bash
   cd api
   ./mvnw spring-boot:run
   ```

4. Accede a Swagger: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## Endpoints principales

### Autenticación (pública)

| Método | Ruta                    | Descripción                  |
|--------|-------------------------|------------------------------|
| POST   | `/api/v1/auth/register` | Registrar usuario            |
| POST   | `/api/v1/auth/login`    | Login — devuelve token JWT   |

### Tareas (requieren token)

| Método | Ruta                        | Rol requerido         | Descripción                  |
|--------|-----------------------------|----------------------|------------------------------|
| GET    | `/api/v1/tareas`            | ESTUDIANTE, PROFESOR | Listar todas (o por estado)  |
| GET    | `/api/v1/tareas/{id}`       | ESTUDIANTE, PROFESOR | Obtener por ID               |
| POST   | `/api/v1/tareas`            | PROFESOR             | Crear tarea                  |
| PUT    | `/api/v1/tareas/{id}`       | PROFESOR             | Actualizar tarea completa    |
| PATCH  | `/api/v1/tareas/{id}/estado`| ESTUDIANTE, PROFESOR | Cambiar estado               |
| DELETE | `/api/v1/tareas/{id}`       | PROFESOR             | Eliminar tarea               |

---

## Flujo de prueba en Postman / Swagger

1. **Registrar un profesor:**
   ```json
   POST /api/v1/auth/register
   {
     "nombresCompletos": "Carlos Gómez",
     "nombreUsuario": "carlos.prof",
     "email": "carlos@uni.edu",
     "contrasena": "segura123",
     "rol": "PROFESOR"
   }
   ```

2. **Login:**
   ```json
   POST /api/v1/auth/login
   { "login": "carlos.prof", "contrasena": "segura123" }
   ```
   Copia el `token` de la respuesta.

3. **Crear tarea** (header `Authorization: Bearer <token>`):
   ```json
   POST /api/v1/tareas
   {
     "titulo": "Parcial de Estructuras",
     "descripcion": "Implementar un árbol binario",
     "fechaEntrega": "2025-12-01"
   }
   ```

4. **Estudiante actualiza estado:**
   ```json
   PATCH /api/v1/tareas/{id}/estado
   { "estado": "EN_PROGRESO" }
   ```

---

## Estados de una tarea

```
PENDIENTE → EN_PROGRESO → COMPLETADA
```

---

## Estructura del proyecto

```
api/src/main/java/com/tareas/api/
├── config/          # JWT, Security, CORS, Swagger
├── controller/      # AuthController, TareaController
├── dto/             # Request y Response DTOs
├── exception/       # Excepciones personalizadas + GlobalExceptionHandler
├── mapper/          # MapStruct (TareaMapper)
├── model/           # Usuario, UsuarioAuth, Tarea, enums
├── repository/      # Interfaces MongoRepository
└── service/         # Interfaces + implementaciones
```
