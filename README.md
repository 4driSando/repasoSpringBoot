# API de tickets

API REST para gestionar incidencias: crear, consultar, filtrar, editar y borrar tickets.
La hice para repasar Spring Boot y PostgreSQL.

## Tecnologías
- Java 21 y Spring Boot 4
- Spring Web y Spring Data JPA
- PostgreSQL 17 con Docker Compose
- Bean Validation
- JUnit 5 y Mockito

## Requisitos
JDK 21 o superior y Docker.

## Cómo arrancarlo
```bash
docker compose up -d
./mvnw spring-boot:run      # Windows: .\mvnw spring-boot:run
```
La API queda en `http://localhost:8080`.

## Modelo: Ticket
| Campo | Tipo | Notas |
|---|---|---|
| id | Long | Autogenerado |
| titulo | String | Obligatorio |
| descripcion | String | Opcional |
| estado | ABIERTO, EN_CURSO, CERRADO | ABIERTO por defecto |
| fechaCreacion | LocalDateTime | Automática |

## Endpoints
| Método | Ruta | Qué hace |
|---|---|---|
| GET | /tickets | Lista todos |
| GET | /tickets?estado=ABIERTO | Filtra por estado |
| GET | /tickets/{id} | Busca uno |
| POST | /tickets | Crea |
| PUT | /tickets/{id} | Edita (todos los campos) |
| DELETE | /tickets/{id} | Borra |

## Ejemplo
`POST /tickets`
```json
{
  "titulo": "No va la impresora",
  "descripcion": "Sale error al imprimir"
}
```

## Errores
- `400`: falta el título o está vacío
- `404`: el ticket no existe

## Arquitectura
- **Controller:** recibe las peticiones HTTP
- **Service:** lógica de la aplicación
- **Repository:** acceso a la base de datos

## Tests
```bash
./mvnw test
```
Prueban el servicio con un repositorio simulado, sin necesidad de base de datos.

## Mejoras pendientes
DTOs, paginación y migraciones con Flyway.