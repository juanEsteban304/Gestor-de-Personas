# ADN Ceiba - API Gestión de Personas
---

## Descripción
Este proyecto consiste en una API REST desarrollada con Spring Boot para gestionar personas.  
Permite crear, listar, buscar, actualizar y eliminar personas mediante diferentes endpoints HTTP.

Durante el desarrollo del proyecto se trabajó aplicando buenas prácticas de programación, pruebas unitarias, pruebas de integración y principios SOLID para tener un código más organizado y mantenible.
---

## Tecnologías
- Java 17
- Spring Boot
- Maven
- PostgreSQL
- Spring Data JPA
- Junit 5
- Mockito
- MockMvc
---

## Estructura del Proyecto 

## Cómo ejecutar el proyecto

### Prerrequisitos

- Tener instalado Java 17
- Tener instalado Maven
- Tener PostgreSQL configurado

La API estará disponible en `http://localhost:8080`

### Clonar el proyecto

```bash
git clone <https://github.com/jonathan-munoz_ceiba/mentoriaceiba.git>
```

### Ejecutar la aplicación

```bash
mvn spring-boot:run
```

### Ejecutar tests

```bash
mvn test
```
---

## Endpoints Disponibles
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | /api/health | Health check de la API |
| GET | /api/welcome/{nombre} | Saludo personalizado |
| GET | /api/personas | Crear persona |
| GET | /api/personas | Listar peronas |
| GET | /api/personas/{id} | Buscar persona por ID |
| PUT | /api/personas/{id} | Actualizar persona |
| DELETE | /api/personas/{id} | Eliminar persona |
---

## Arquitectura y decisiones de diseño

El proyecto está organizado por capas para separar responsabilidades y facilitar el mantenimiento del código.

- `controller`: recibe las peticiones HTTP.
- `service`: contiene la lógica de negocio.
- `repository`: se comunica con la base de datos.
- `dto`: transporta la información entre capas.
- `mapeador`: convierte entidades y DTOs.
- `validador`: maneja validaciones de negocio.
- `exception`: contiene excepciones personalizadas y handlers.
---

# Principios SOLID aplicados

Durante el desarrollo de esta historia de usuario se aplicaron varios principios SOLID con el objetivo de tener un código más organizado, fácil de entender y sencillo de mantener a futuro.

## S -> Single Responsibility Principle (SRP) -> Cada clase tiene una única responsabilidad

Este principio se aplicó separando las responsabilidades de las clases del proyecto.

- `PersonaService` se encarga únicamente de la lógica del CRUD de personas. -->
- `PersonaMapeador` solamente convierte entre `Persona` y `PersonaDTO`.
- `PersonaValidador` tiene la responsabilidad de validar reglas de negocio, por ejemplo validar que el email no esté repetido.
- Los `ExceptionHandler` solamente manejan las respuestas de error.

En los tests también se evidencia este principio:

- `PersonaServiceTest` prueba la lógica del servicio.
- `PersonaControllerTest` prueba únicamente los endpoints.
- `MapeadorPersonaADTOTest` valida solamente el mapeo de datos.
- `PersonaTestDataBuilder` se usa para construir datos de prueba reutilizables.

Gracias a esta separación, el código queda más limpio y cada clase tiene una función específica.

---

## O -> Open/Closed Principle (OCP) -> Servicio extensible sin modificar código existente

Este principio se aplicó principalmente en el manejo de excepciones.

La clase `ApplicationException` funciona como base para crear nuevas excepciones sin necesidad de modificar el código ya existente.

Ejemplos:

- `EmailException`
- `DataNotFoundException`

También ocurre con los handlers:

- `EmailExceptionHandler`
- `DataNotFoundHandler`
- `TipoInvalidoHandler`

De esta forma, si en el futuro se necesita manejar un nuevo tipo de error, solamente se crea una nueva clase sin afectar las demás.

---

## L -> Liskov Substitution Principle (LSP) -> Las clases hijas pueden sustituir a las padres

Este principio se evidencia porque el controlador trabaja con la interfaz `PersonaServicioPuerto` y no directamente con una implementación concreta.

```java
private final PersonaServicioPuerto personaService;
```

Esto permite reemplazar fácilmente el servicio real por mocks durante las pruebas sin afectar el funcionamiento del sistema.

Por ejemplo, en `PersonaControllerTest` se usa:

```java
@MockitoBean
private PersonaService personaService;
```

Gracias a esto, se pueden realizar pruebas del controlador de manera independiente.

Además, las excepciones como `EmailException` y `DataNotFoundException` también pueden ser utilizadas como `ApplicationException`, manteniendo el mismo comportamiento esperado.

---

## I -> Interface Segregation Principle (ISP) -> Interfaces pequeñas y específicas

La interfaz `PersonaServicioPuerto` contiene únicamente métodos relacionados con la gestión de personas:

- crearPersona
- listarPersonas
- buscarPersonaPorId
- actualizarPersona
- eliminarPersona

Esto hace que la interfaz sea clara y específica, evitando agregar métodos que no tengan relación con la funcionalidad principal.

---

## D -> Dependency Inversion Principle (DIP) -> Dependencias inyectadas, no instanciadas directamente

Este principio se aplicó utilizando inyección de dependencias con Spring Boot.

Por ejemplo, `PersonaService` recibe sus dependencias mediante el constructor:

```java
public PersonaService(PersonaRepository personaRepository,
                      PersonaMapeador personaMapeador,
                      PersonaValidador personaValidador)
```

Además:

- `PersonaController` depende de `PersonaServicioPuerto`.
- `PersonaService` depende de `PersonaRepository`.
- No se crean dependencias manualmente usando `new`.

En los tests también se aplica este principio usando Mockito:

```java
@Mock
private PersonaRepository personaRepository;

@InjectMocks
private PersonaService personaService;
```

Esto permite reemplazar dependencias fácilmente y realizar pruebas más aisladas y controladas.