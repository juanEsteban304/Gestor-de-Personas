# ADN Ceiba - API Gestión de Personas

---

# Descripción

Este proyecto consiste en una API REST desarrollada con Spring Boot para gestionar personas.

La aplicación permite realizar operaciones CRUD (Crear, Consultar, Actualizar y Eliminar) sobre personas mediante endpoints HTTP, implementando reglas de negocio, validaciones y manejo de excepciones personalizadas.

Durante las primeras etapas del desarrollo, el proyecto estuvo organizado mediante una arquitectura por capas tradicional (Controller → Service → Repository). Posteriormente se realizó una refactorización completa hacia una **Arquitectura Hexagonal (Ports & Adapters)** con el objetivo de mejorar la mantenibilidad, escalabilidad, desacoplamiento y facilidad para realizar pruebas unitarias.

Además, durante el proceso se aplicaron principios SOLID, pruebas unitarias con Mockito y JUnit 5, y una clara separación entre lógica de negocio, infraestructura y puntos de entrada al sistema.

---

# Tecnologías utilizadas

- Java 17
- Spring Boot
- Maven
- PostgreSQL
- Spring Data JPA
- JUnit 5
- Mockito
- MockMvc
- MapStruct
- Lombok

---

# Cómo ejecutar el proyecto

## Prerrequisitos

- Java 17 instalado
- Maven instalado
- PostgreSQL configurado
- Git instalado

---

## Clonar el proyecto

```bash
git clone https://github.com/jonatnmg/mentoriaceiba.git
```
---

La aplicación quedará disponible en:

```text
http://localhost:8080
```

---

## Ejecutar pruebas

```bash
mvn test
```

---

# Endpoints disponibles

| Método | Endpoint | Descripción |
|----------|----------|-------------|
| GET | /api/health | Verificar estado de la API |
| GET | /api/welcome/{nombre} | Saludo personalizado |
| POST | /api/personas | Crear persona |
| GET | /api/personas | Listar personas |
| GET | /api/personas/{id} | Buscar persona por ID |
| PUT | /api/personas/{id} | Actualizar persona |
| DELETE | /api/personas/{id} | Eliminar persona |

---

# Arquitectura actual del proyecto

## Arquitectura Hexagonal (Ports & Adapters)

Actualmente el proyecto se encuentra implementado siguiendo el patrón de **Arquitectura Hexagonal**, también conocido como **Ports and Adapters**.

Esta arquitectura tiene como objetivo principal desacoplar la lógica de negocio de cualquier tecnología externa, permitiendo que la aplicación sea más flexible, testeable y fácil de mantener.

La idea central es que el dominio no conozca detalles de implementación como:

- Spring Boot
- JPA
- PostgreSQL
- Controladores REST
- Frameworks externos

La lógica de negocio debe permanecer independiente de la infraestructura.

---

## Estructura general

```text
                     ┌─────────────────────┐
                     │     Controller      │
                     │ (Adapter Inbound)   │
                     └──────────┬──────────┘
                                │
                                ▼
                     ┌─────────────────────┐
                     │   Puerto de Entrada │
                     │      (Port In)      │
                     └──────────┬──────────┘
                                │
                                ▼
                     ┌─────────────────────┐
                     │      Application    │
                     │      Services       │
                     └──────────┬──────────┘
                                │
                                ▼
                     ┌─────────────────────┐
                     │      Dominio        │
                     └──────────┬──────────┘
                                │
                                ▼
                     ┌─────────────────────┐
                     │   Puerto de Salida  │
                     │     (Port Out)      │
                     └──────────┬──────────┘
                                │
                                ▼
                     ┌─────────────────────┐
                     │ Repositorios / DB   │
                     │ (Adapter Outbound)  │
                     └─────────────────────┘
```

---

# Organización del proyecto

## Domain

Contiene el núcleo del negocio.

```text
domain
├── model
├── exception
├── port
│   ├── in
│   └── out
```

### Responsabilidades

- Entidades del dominio.
- Excepciones de negocio.
- Contratos (puertos).
- Reglas de negocio independientes de frameworks.

---

## Application

Contiene los casos de uso del sistema.

```text
application
└── service
```

### Responsabilidades

- Implementar los puertos de entrada.
- Ejecutar reglas de negocio.
- Coordinar operaciones entre dominio e infraestructura.
- Mantener la lógica de aplicación desacoplada.

Clases principales:

```text
PersonaConsultaServicio
PersonaComandoServicio
PersonaValidador
```

---

## Infrastructure

Contiene las implementaciones técnicas.

```text
infrastructure
├── adapter
│   ├── in
│   └── out
```

### Adapter In

Recibe peticiones externas.

Ejemplos:

```text
PersonaController
HealthController
```

---

### Adapter Out

Implementa los puertos de salida definidos por el dominio.

Ejemplos:

```text
PersonaRepositorioAdaptador
PersonaJpaRepository
```

Estos adaptadores son los únicos que conocen detalles de:

- Spring Data JPA
- PostgreSQL
- Consultas SQL

---

# Refactorización realizada

Originalmente el proyecto tenía una única clase:

```text
PersonaService
```

Esta clase concentraba múltiples responsabilidades:

- Crear personas
- Consultar personas
- Actualizar personas
- Eliminar personas
- Validar emails
- Comunicarse con repositorios

Esto generaba un alto acoplamiento y dificultaba las pruebas.

Posteriormente se realizó una separación siguiendo Arquitectura Hexagonal:

## Antes

```text
PersonaController
        ↓
PersonaService
        ↓
PersonaRepository
```

## Después

```text
PersonaController
        ↓
Puertos de Entrada
        ↓
Servicios de Aplicación
        ↓
Puertos de Salida
        ↓
Adaptadores
        ↓
Base de Datos
```

---

# Beneficios obtenidos

Con la implementación de Arquitectura Hexagonal se lograron las siguientes mejoras:

### Menor acoplamiento

La lógica de negocio no depende de Spring Boot ni de JPA.

### Mayor facilidad para pruebas

Los servicios pueden probarse utilizando mocks de los puertos sin necesidad de conectarse a la base de datos.

### Mejor mantenibilidad

Cada componente tiene una responsabilidad específica.

### Mayor escalabilidad

Es posible cambiar la tecnología de persistencia sin modificar el dominio.

Por ejemplo:

- PostgreSQL → MySQL
- JPA → MongoDB
- REST → GraphQL

sin afectar la lógica de negocio.

### Mayor reutilización

Los casos de uso pueden ser consumidos por diferentes adaptadores.

Ejemplo:

- API REST
- Aplicación móvil
- Aplicación de escritorio
- Sistema de mensajería

---

# Estrategia de pruebas

Las pruebas fueron separadas según la responsabilidad de cada componente.

## PersonaConsultaServicioTest

Valida:

- Buscar persona por ID.
- Listar personas.
- Manejo de ID inexistentes.

---

## PersonaComandoServicioTest

Valida:

- Crear persona.
- Actualizar persona.
- Eliminar persona.
- Validación de email duplicado.
- Manejo de excepciones.

---

## PersonaValidadorTest

Valida:

- Email disponible.
- Email duplicado.

---

## PersonaControllerTest

Valida:

- Endpoints REST.
- Códigos HTTP.
- Integración del controlador con los casos de uso.

---

# Principios SOLID aplicados

## S - Single Responsibility Principle (SRP)

Cada clase tiene una única responsabilidad.

Ejemplos:

- `PersonaConsultaServicio` → Consultas.
- `PersonaComandoServicio` → Comandos.
- `PersonaValidador` → Validaciones.
- `PersonaController` → Endpoints HTTP.

---

## O - Open/Closed Principle (OCP)

El sistema puede extenderse sin modificar código existente.

Ejemplos:

- `EmailException`
- `DataNotFoundException`

Nuevas excepciones pueden agregarse sin afectar las actuales.

---

## L - Liskov Substitution Principle (LSP)

Los controladores trabajan contra interfaces y no contra implementaciones concretas.

Ejemplo:

```java
private final PersonaConsultaPuerto personaConsultaPuerto;
```

---

## I - Interface Segregation Principle (ISP)

Los puertos contienen únicamente los métodos necesarios.

Ejemplo:

```text
PersonaConsultaPuerto
PersonaComandoPuerto
```

Se evita crear interfaces gigantes con responsabilidades mezcladas.

---

## D - Dependency Inversion Principle (DIP)

Los servicios dependen de abstracciones.

Ejemplo:

```java
private final PersonaRepositorioConsultaPuerto repositorioConsulta;
private final PersonaRepositorioComandoPuerto repositorioComando;
```

No existe dependencia directa hacia implementaciones concretas.

---

# Historia del proyecto

El proyecto inició utilizando una arquitectura tradicional por capas para construir una API REST funcional de gestión de personas.

Posteriormente se realizó una refactorización completa aplicando:

- Arquitectura Hexagonal.
- Principios SOLID.
- Separación de responsabilidades.
- Puertos de entrada y salida.
- Adaptadores.
- Pruebas unitarias desacopladas.

Gracias a esta evolución, el proyecto pasó de una estructura monolítica centrada en servicios a una arquitectura moderna orientada al dominio, preparada para crecer y adaptarse a futuros cambios tecnológicos sin afectar la lógica de negocio.

---

## 🛡️ ¿Cómo cuidamos nuestra API? (Estrategia de Seguridad)

Para esta entrega, nos enfocamos en construir un **escudo protector en la entrada de la aplicación** (en la capa de infraestructura). La idea es simple: frenar y atajar cualquier intento de ataque o dato malicioso en la "aduana" de la API, asegurando que nuestro código de negocio (el dominio y la aplicación) se mantenga limpio, seguro y concentrado únicamente en lo que sabe hacer.

### 1. Nuestro filtro contra datos maliciosos (XSS)

A nadie le gusta que intenten meter código extraño a través de los formularios. Para cuidar la información que llega a nuestros controladores de personas (`PersonaDTO`), usamos dos filtros diferentes según el tipo de campo:

* **Filtro estricto (Lista Blanca):** Para datos cortos y específicos como el `nombre` y el `apellido`, aplicamos una regla clara: *solo se permiten letras y espacios*. Si alguien intenta enviar caracteres extraños (como `< > /`), la API frena la petición de inmediato con un error **HTTP 400 (Bad Request)**.
* **Filtro inteligente para texto libre (Prueba de Concepto):** Hay campos donde las personas necesitan escribir con total libertad (como comentarios o descripciones). Para esto, creamos una validación propia llamada `@Sanitized`. Este filtro no prohíbe los signos de puntuación, pero si detecta que alguien intenta camuflar una etiqueta HTML peligrosa (como un `<script>`), bloquea la solicitud antes de que pueda causar daño.

### 2. ¿Qué planeamos para el futuro? (Control de tráfico / Rate Limiting)

Para evitar que usuarios malintencionados o "bots" automatizados saturen nuestra API haciendo miles de peticiones por segundo, diseñamos una propuesta para controlar el tráfico usando un sistema de cuotas por usuario (basado en la librería **Bucket4j**):

* **¿Cómo sabemos quién es quién?:** El sistema revisará la dirección IP del computador que hace la petición o el token de inicio de sesión de cada usuario.
* **Nuestras cuotas pensadas:**
    * **Para ver información (`GET`):** Un límite amigable de hasta 100 consultas por minuto.
    * **Para crear o modificar (`POST`, `PUT`, `DELETE`):** Un límite más cuidadoso de 20 peticiones por minuto, evitando que llenen la base de datos de spam.
* **¿Qué pasa si alguien se pasa del límite?:** La aplicación no se va a caer ni a saturar. Simplemente, el escudo de la entrada le dirá amablemente: *"Espera un momento"* devolviendo un código **HTTP 429 (Too Many Requests)** y le avisará en cuántos segundos puede volver a intentarlo.
---
# Arquitectura y decisiones de diseño Antiguo

El proyecto estába organizado por capas para separar responsabilidades y facilitar el mantenimiento del código.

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