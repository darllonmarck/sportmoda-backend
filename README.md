# Sport Moda - Backend con Spring Boot (Categorías y Productos)

Aprendiz: Heksan David Rincón · Evidencia GA7-220501096-AA3-EV01

API REST con **Spring Boot 4.x**, **Java 21**, **Maven**, **Spring Data JPA** y **MySQL**.

## Requisitos
- JDK 21 o superior (`javac -version`)
- Maven (`mvn -version`)
- MySQL con la base `sportmoda_db` (script en `sql/sportmoda_db.sql`)

## Cómo ejecutarlo
1. Crear la base de datos: `sudo mysql < sql/sportmoda_db.sql`
2. Definir las credenciales y ejecutar:
   ```
   export DB_USERNAME=sportmoda
   export DB_PASSWORD='tu_clave'
   mvn spring-boot:run
   ```
3. La API queda en `http://localhost:8082` (puerto configurable con `SERVER_PORT`).

## Arquitectura por capas
`Controller → Service → Repository → JPA/Hibernate → MySQL`

- `model`: entidades `Categoria` y `Producto` (relación muchos a uno).
- `dto`: datos de entrada con sus validaciones.
- `repository`: interfaces de Spring Data JPA.
- `service`: reglas del negocio (interfaz + implementación).
- `controller`: endpoints REST.
- `exception`: manejo global de errores con respuestas JSON claras.

## Endpoints
| Método | Ruta | Descripción |
|---|---|---|
| GET | /api/categorias | Lista categorías (`?nombre=` filtra) |
| GET | /api/categorias/{id} | Consulta una categoría |
| POST | /api/categorias | Crea una categoría (201) |
| PUT | /api/categorias/{id} | Actualiza una categoría |
| DELETE | /api/categorias/{id} | Elimina una categoría (204) |
| GET | /api/productos | Lista productos (`?nombre=` filtra) |
| GET | /api/productos/stock-bajo | Productos con stock bajo |
| GET | /api/productos/categoria/{id} | Productos de una categoría |
| GET | /api/productos/{id} | Consulta un producto |
| POST | /api/productos | Crea un producto (201) |
| PUT | /api/productos/{id} | Actualiza un producto |
| DELETE | /api/productos/{id} | Elimina un producto (204) |

## Pruebas
La colección de Postman está en `postman/SportModa.postman_collection.json` (se importa en Postman).
