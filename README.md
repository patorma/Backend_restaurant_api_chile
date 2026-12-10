# 🍽️ API de Reservas de Restaurantes en Chile

API REST para buscar restaurantes por comuna, reservar una mesa y pagar la reserva con PayPal.

Este repositorio contiene el **backend** del proyecto, desarrollado con Java y Spring Boot.

## ¿Qué permite hacer?

- Registrarse e iniciar sesión.
- Listar las comunas.
- Ver los restaurantes, todos o filtrados por comuna.
- Crear una reserva y consultar las reservas propias.
- Pagar una reserva con PayPal (ambiente de pruebas *sandbox*).

## Tecnologías

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje |
| Spring Boot 3.4.1 | Framework principal |
| Spring Data JPA | Acceso a datos |
| PostgreSQL | Base de datos |
| Spring Security + JWT | Autenticación |
| Swagger (springdoc) | Documentación de la API |
| PayPal REST API | Pagos |
| Maven y Docker | Construcción y despliegue |

## ¿Cómo funciona una reserva?

1. El usuario se registra e inicia sesión, y recibe un **token**.
2. Busca un restaurante.
3. Crea la reserva, que queda en estado `PENDING` (pendiente).
4. El total se calcula así: `número de personas × precio por persona`.
5. Paga con PayPal (el monto se envía en USD).
6. Al confirmarse el pago, la reserva pasa a `PAID` (pagada).

## Cómo ejecutar el proyecto

### Requisitos

- JDK 21
- PostgreSQL
- Una cuenta de desarrollador de PayPal (solo para probar los pagos)

### Pasos

1. Clona el repositorio:

   ```bash
   git clone https://github.com/patorma/Backend_restaurant_api_chile.git
   cd Backend_restaurant_api_chile
   ```

2. Crea la base de datos:

   ```sql
   CREATE DATABASE restaurant_db_chile;
   ```

3. Configura tus propios datos en `src/main/resources/application.properties`:

   ```properties
   spring.datasource.username=TU_USUARIO
   spring.datasource.password=TU_CONTRASEÑA
   jwt.secret=TU_CLAVE_SECRETA_EN_BASE64
   paypal.client-id=TU_CLIENT_ID
   paypal.client-secret=TU_CLIENT_SECRET
   ```

4. Ejecuta la aplicación:

   ```bash
   sh mvnw spring-boot:run     # Linux / macOS
   mvnw.cmd spring-boot:run    # Windows
   ```

Las tablas se crean automáticamente al iniciar. Las comunas y los restaurantes se deben insertar en la base de datos, ya que la API solo permite consultarlos.

## Documentación de la API

Con la aplicación en ejecución, abre Swagger:

<http://localhost:8080/api/v1/swagger-ui/index.html>

## Endpoints principales

Todas las rutas comienzan con `/api/v1`.

| Método | Ruta | Descripción | ¿Requiere token? |
|---|---|---|---|
| POST | `/auth/sign-up` | Registrar un usuario | No |
| POST | `/auth/sign-in` | Iniciar sesión | No |
| GET | `/comunas` | Listar comunas | Sí |
| GET | `/restaurants/page` | Listar restaurantes (paginado) | Sí |
| GET | `/restaurants/page/comuna?comunaNombre=...` | Filtrar por comuna | Sí |
| GET | `/restaurants/{id}` | Ver un restaurante | Sí |
| POST | `/reservations` | Crear una reserva | Sí |
| GET | `/reservations/my-reservations` | Ver mis reservas | Sí |
| GET | `/reservations/{id}` | Ver una reserva | Sí |
| POST | `/checkout/paypal/create?reservationId=...&returnUrl=...&cancelUrl=...` | Iniciar el pago | Sí |
| POST | `/checkout/paypal/capture?orderId=...` | Confirmar el pago | Sí |

Para las rutas protegidas, envía el token en la cabecera:

```
Authorization: Bearer TU_TOKEN
```

### Ejemplos

Registro (`POST /auth/sign-up`):

```json
{
  "firstName": "Ana",
  "lastName": "Pérez",
  "email": "ana@ejemplo.cl",
  "password": "clave1234"
}
```

Reserva (`POST /reservations`):

```json
{
  "restaurantId": 1,
  "reservationDate": "2027-01-15T20:00:00",
  "numberOfPeople": 2,
  "additionalInfo": "Mesa cerca de la ventana"
}
```

## Estructura del proyecto

```
src/main/java/com/patriciocontreras/restaurat_reservation_api/
├── config/       Configuración (CORS, seguridad, Swagger)
├── controller/   Endpoints de la API
├── domain/       Entidades y enumeraciones
├── dto/          Datos de entrada y salida
├── exception/    Manejo de errores
├── mapper/       Conversión entre entidades y DTO
├── repository/   Acceso a la base de datos
├── security/     Autenticación con JWT
└── service/      Lógica de negocio
```

## Autor

**Patricio Contreras** — [github.com/patorma](https://github.com/patorma)