# Mobile Store API

API REST desarrollada para la prueba técnica "Frontend ITX", implementada en **Java 17 + Spring Boot 4.1.0**, siguiendo una arquitectura **DDD (Domain-Driven Design o hexagonal)** y documentada automáticamente con **Swagger / OpenAPI 3** mediante springdoc-openapi.

---

## 1. Descripción general

Esta API da soporte a una miniaplicación de venta de dispositivos móviles con dos vistas: listado de productos y detalle de producto. Expone tres endpoints principales:

| Método | Endpoint             | Descripción                              |
|--------|----------------------|-------------------------------------------|
| GET    | `/api/product`       | Devuelve el listado completo de productos |
| GET    | `/api/product/{id}`  | Devuelve el detalle de un producto        |
| POST   | `/api/cart`          | Añade un producto (color + almacenamiento) a la cesta y devuelve el nº total de ítems |

---

## 2. Tecnologías y herramientas utilizadas

| Herramienta | Versión | Rol en el proyecto                                                                     |
|---|---|----------------------------------------------------------------------------------------|
| **Java** | 17 | Lenguaje de implementación                                                             |
| **Spring Boot** | 4.1.0 | Framework de aplicación: arranque, inyección de dependencias, configuración automática |
| **Gradle** | (wrapper `gradlew`) | Gestión de dependencias, compilación, tests y ejecución                               |
| **Spring Web (MVC)** | - | Exposición de endpoints REST (`@RestController`)                                       |
| **Spring Validation** | - | Validación de datos de entrada (`@Valid`, `@NotBlank`) en el body de las peticiones    |
| **Lombok** | - | Reduce código repetitivo (getters/constructores) mediante anotaciones                  |
| **springdoc-openapi** | 3.0.3 | Genera automáticamente la especificación OpenAPI 3 y la interfaz visual Swagger UI     |
| **JUnit / Spring Boot Test** | - | Framework de test unitario e integración                                               |


---

## 3. Arquitectura del proyecto (DDD)

El código se organiza en capas siguiendo los principios de Domain-Driven Design y arquitectura hexagonal, separando la lógica de negocio de los detalles técnicos (framework, HTTP, persistencia):

```
src/main/java/com/itx/mobilestore
├── domain
│   ├── model            -> Entidades y objetos de valor puros (Product, Cart, CartItem, ProductOption)
│   ├── repository        -> Interfaces (puertos) que define el dominio para acceder a datos
│   └── exception          -> Excepciones de negocio (ProductNotFoundException)
├── application
│   ├── ProductService.java -> Casos de uso: obtener listado / detalle de productos
│   ├── CartService.java    -> Caso de uso: añadir producto a la cesta
│   └── dto                 -> Objetos de transferencia expuestos por la API (contratos externos)
├── infrastructure
│   └── repository        -> Implementaciones concretas de los repositorios (en memoria)
├── interfaces
│   └── rest              -> Adaptadores de entrada: controladores REST y manejo global de errores
└── config
    ├── OpenApiConfig.java -> Configuración de metadatos de Swagger
    └── CorsConfig.java     -> Configuración de CORS para permitir peticiones desde Angular
```
- **domain**: es el núcleo de la aplicación, no depende de Spring ni de ningún framework externo. Contiene las reglas y el modelo de negocio (qué es un producto, qué es la cesta). Esto permite testear la lógica de negocio de forma aislada y facilita cambiar de framework o de tecnología de persistencia sin tocar esta capa.
- **application**: orquesta los casos de uso combinando el dominio. Aquí vive el "qué hace la aplicación" (obtener productos, añadir a la cesta), sin saber cómo se expone ni cómo se guardan los datos.
- **infrastructure**: implementa los interfaces en el dominio (en este caso, repositorios en memoria; en un proyecto real serían repositorios contra una base de datos).
- **interfaces**: es el punto de entrada externo, en este caso HTTP/REST. Traduce peticiones HTTP a llamadas a los servicios de aplicación y las respuestas de estos a JSON, incluyendo el tratamiento de errores (`GlobalExceptionHandler`).
- **config**: configuración transversal de infraestructura de Spring que no pertenece a ninguna capa de negocio (Swagger, CORS).

---

## 4. Documentación interactiva (Swagger)

Al arrancar la aplicación, springdoc-openapi genera automáticamente:

- **Swagger UI** (interfaz visual para explorar y probar los endpoints): `http://localhost:8080/swagger-ui.html`
- **Especificación OpenAPI en JSON**: `http://localhost:8080/v3/api-docs`

Desde Swagger UI se pueden ver los endpoints agrupados por tags (`Products`, `Cart`), consultar sus parámetros y esquemas de respuesta, y ejecutarlos directamente con el botón "Try it out" sin necesidad de Postman ni otras herramientas externas.

---

## 5. Cómo ejecutar el proyecto

### Requisitos previos
- JDK 17 o superior instalado (`java -version`)
- Gradle

### Pasos

1. Clonar o descargar el repositorio y situarse en la carpeta raíz del proyecto (`mobile-store-api`).
2. Compilar el proyecto y descargar dependencias:

   ```bash
   ./gradlew build
   ```

3. Arrancar la aplicación:

   ```bash
   ./gradlew bootRun
   ```

4. La API quedará disponible en `http://localhost:8080`.
5. Abrir en el navegador `http://localhost:8080/swagger-ui.html` para ver y probar los endpoints.

### Ejecutar los tests

```bash
./gradlew test
```

Se cubren los casos principales de la API: Arranque del contexto, Lógica de servicios, Endpoints REST, Manejo de errores.

---

## 6. Notas adicionales

- La persistencia de productos y de la cesta se implementa **en memoria** (`InMemoryProductRepository`, `InMemoryCartRepository`), suficiente para el alcance de la prueba; en un entorno productivo se sustituiría por una implementación contra una base de datos, sin modificar las capas `domain` ni `application`.
- Se ha habilitado CORS para el origen `http://localhost:4200`, correspondiente al frontend Angular consumidor de esta API.
- El manejo de errores está centralizado mediante `@RestControllerAdvice`, devolviendo respuestas JSON coherentes en caso de producto no encontrado u otros errores de validación.
