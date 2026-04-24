# Biblioteca API

API REST para gestionar libros en una biblioteca.

## Arquitectura

- `Spring Boot 3.5.14` con `Java 21`
- `Spring Web` para el controlador REST
- `Spring Data JPA` para acceso a datos
- `H2` como base de datos en memoria
- `Spring Validation` para validaciones de datos
- Estructura principal:
  - `controller/LibroController.java` — expone los endpoints REST
  - `service/LibroService.java` — lógica de negocio y validaciones
  - `repository/LibroRepository.java` — persistencia JPA
  - `model/Libro.java` — entidad JPA con validaciones

## Dependencias necesarias

El proyecto usa Maven y estas dependencias principales:

- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `spring-boot-starter-validation`
- `com.h2database:h2` (runtime)
- `org.projectlombok:lombok` (opcional, para generar getters/setters)
- `spring-boot-starter-test` (solo para pruebas)

## Ejecución del proyecto

1. Clona el repositorio o descarga el proyecto.
2. En la carpeta raíz, ejecuta:

```bash
./mvnw.cmd spring-boot:run
```

3. Abre el navegador en:

- `http://localhost:8080/api/libros`
- `http://localhost:8080/h2-console` para acceder a la consola H2

4. Configuración de la consola H2:

- JDBC URL: `jdbc:h2:mem:biblioteca_db`
- Usuario: `sa`
- Contraseña: (vacía)

## Endpoints disponibles

Base URL: `/api/libros`

### Listar todos los libros

- `GET /api/libros`
- Respuesta: lista de libros

### Obtener libro por ID

- `GET /api/libros/{id}`
- Respuesta: libro o `404 Not Found`

### Crear un libro

- `POST /api/libros`
- Body JSON:
  - `titulo` (requerido)
  - `autor` (requerido)
  - `isbn` (requerido, único)
  - `anioPublicacion` (>= 1800)
  - `categoria`
- Respuesta: libro creado con código `201`

### Actualizar un libro

- `PUT /api/libros/{id}`
- Body JSON: campos a actualizar
- Respuesta: libro actualizado

### Eliminar un libro

- `DELETE /api/libros/{id}`
- Respuesta: `204 No Content`

### Buscar libros por palabra en el título

- `GET /api/libros/buscar?q={palabra}`
- Respuesta: lista de libros cuyo título contiene la palabra

## Detalles adicionales

- La entidad `Libro` incluye validaciones de campo (`@NotBlank`, `@Min`).
- La base de datos H2 se crea en memoria y se borra al cerrar la aplicación (`create-drop`).
- El campo `isbn` se trata como único en la entidad.

---

## Evidencia del funcionamiento de los endpoints

![alt text](<Captura de pantalla 2026-04-24 162026.png>) 
![alt text](<Captura de pantalla 2026-04-24 161904.png>) 
![alt text](<Captura de pantalla 2026-04-24 161914.png>) 
![alt text](<Captura de pantalla 2026-04-24 161956.png>)

