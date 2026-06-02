# API REST de Estudiantes

API REST desarrollada con Spring Boot, Kotlin y H2 para gestionar estudiantes.

## Tecnologías

- Spring Boot 3.3.5
- Kotlin 1.9.25
- Gradle
- H2 Database
- Spring Data JPA

## Ejecutar

```bash
./gradlew bootRun
```

La aplicación inicia en `http://localhost:8080`.

## Consola H2

Acceder en: `http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:studentsdb`
- User: `sa`
- Password: *(vacío)*

## Endpoints

### Crear estudiante

```
POST /students
Content-Type: application/json

{
  "name": "Ana Torres",
  "email": "ana.torres@email.com"
}
```

Respuesta `201 Created`:

```json
{
  "id": 1,
  "name": "Ana Torres",
  "email": "ana.torres@email.com"
}
```

### Listar estudiantes

```
GET /students
```

Respuesta `200 OK`:

```json
[
  {
    "id": 1,
    "name": "Ana Torres",
    "email": "ana.torres@email.com"
  }
]
```

## Pruebas

Se incluye la colección de Postman `Students_API.postman_collection.json` en la raíz del proyecto. Importarla en Postman para probar los endpoints.

## Estructura del proyecto

```
src/main/kotlin/com/example/demo
├── controller/StudentController.kt
├── service/StudentService.kt
├── repository/StudentRepository.kt
├── entity/Student.kt
├── dto/
│   ├── StudentRequest.kt
│   └── StudentResponse.kt
└── DemoApplication.kt
```
