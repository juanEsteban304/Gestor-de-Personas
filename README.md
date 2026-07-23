<p align="center">
  <img src="https://private-user-images.githubusercontent.com/233952072/622898237-7a246a5a-a2cc-4693-b493-f5b0963e5b8e.png?jwt=eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJnaXRodWIuY29tIiwiYXVkIjoicmF3LmdpdGh1YnVzZXJjb250ZW50LmNvbSIsImtleSI6ImtleTUiLCJleHAiOjE3ODQyNzI1NTQsIm5iZiI6MTc4NDI3MjI1NCwicGF0aCI6Ii8yMzM5NTIwNzIvNjIyODk4MjM3LTdhMjQ2YTVhLWEyY2MtNDY5My1iNDkzLWY1YjA5NjNlNWI4ZS5wbmc_WC1BbXotQWxnb3JpdGhtPUFXUzQtSE1BQy1TSEEyNTYmWC1BbXotQ3JlZGVudGlhbD1BS0lBVkNPRFlMU0E1M1BRSzRaQSUyRjIwMjYwNzE3JTJGdXMtZWFzdC0xJTJGczMlMkZhd3M0X3JlcXVlc3QmWC1BbXotRGF0ZT0yMDI2MDcxN1QwNzEwNTRaJlgtQW16LUV4cGlyZXM9MzAwJlgtQW16LVNpZ25hdHVyZT0zODkwNmM4Mjk5ZTFjNmVlMzRiNjE0N2UyNjExMDQ4ODkzYTY5MTgxOTE3Y2U2ZDRlNmEzYWJkZmM2NjgwYzQwJlgtQW16LVNpZ25lZEhlYWRlcnM9aG9zdCZyZXNwb25zZS1jb250ZW50LXR5cGU9aW1hZ2UlMkZwbmcifQ.EGqk5uOKYzLVfEakTLPRPMzSPLhfJjwF5NCzoW1FEhA" width="100%">
</p>

---
# ADN Ceiba - API Gestión de Personas

---

# Índice

- [Descripción](#descripción)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Cómo ejecutar el proyecto](#cómo-ejecutar-el-proyecto)
- [Endpoints disponibles](#endpoints-disponibles)
- [Validaciones implementadas](#validaciones-implementadas)
- [Búsqueda avanzada](#búsqueda-avanzada)
- [Manejo global de excepciones](#manejo-global-de-excepciones)
- [Logging](#logging)
- [Arquitectura actual del proyecto](#arquitectura-actual-del-proyecto)
- [Organización del proyecto](#organización-del-proyecto)
- [Estructura general](#Estructura-general)
- [Estructura general](#Diagrama-de-flujo)
- [Refactorización realizada](#refactorización-realizada)
- [estrategia de prueba](#estrategia-de-pruebas)
- [Principios SOLID aplicados](#principios-solid-aplicados)
- [Ejecución con Docker y Arquitectura de Red](#-ejecución-con-docker-y-arquitectura-de-red)
- [Historia del proyecto](#historia-del-proyecto)
- [Estrategia de Seguridad](#estrategia-de-seguridad)
- [Arquitectura y decisiones de diseño Antiguo](#arquitectura-y-decisiones-de-diseño-antiguo)

---

# Descripción

Este proyecto consiste en una API REST desarrollada con Spring Boot para gestionar personas.

La aplicación permite realizar operaciones CRUD (Crear, Consultar, Actualizar y Eliminar) sobre personas mediante endpoints HTTP, implementando reglas de negocio, validaciones, búsqueda avanzada, documentación de la API y manejo centralizado de excepciones.

Durante las primeras etapas del desarrollo, el proyecto estuvo organizado mediante una arquitectura por N capas tradicional (Controller → Service → Repository). Posteriormente se realizó una Migración completa hacia una **Arquitectura Hexagonal (Ports & Adapters)** con el objetivo de mejorar la mantenibilidad, escalabilidad, desacoplamiento y facilidad para realizar pruebas unitarias.

Como parte de la evolución del proyecto también se incorporaron mecanismos de seguridad y calidad del software, aplicando validaciones mediante **Jakarta Bean Validation**, sanitización de datos para prevenir ataques **XSS**, una estrategia global de manejo de excepciones con registro de errores (Logging), consultas dinámicas utilizando **Spring Data JPA Specifications**, documentación interactiva mediante **Swagger/OpenAPI** y una estrategia de pruebas unitarias con **JUnit 5** y **Mockito**.

Además, durante todo el desarrollo se aplicaron principios **SOLID**, una clara separación entre la lógica de negocio, la infraestructura y los puntos de entrada del sistema, siguiendo buenas prácticas de diseño orientadas a construir una aplicación desacoplada, mantenible y preparada para futuros cambios tecnológicos.

---

# Tecnologías utilizadas

## Lenguaje de programación

- Java 17

## Framework

- Spring Boot (v3.5.11)
- Spring Web
- Spring Data JPA
- Jakarta Bean Validation
- Hibernate
- Spring Validation
- Springdoc OpenAPI

## Base de datos

- PostgreSQL
- H2

## Contenedorización y Despliegue

- **Docker:** Para el empaquetamiento y aislamiento de la aplicación en contenedores ligeros mediante imágenes Multi-Stage Build.
- **Docker Compose:** Para la orquestación, gestión de dependencias entre servicios (App + PostgreSQL), volúmenes persistentes y redes virtuales.

## Documentación de la API

- OpenAPI (Swagger)

## Arquitectura y persistencia

- Arquitectura Hexagonal (Ports & Adapters)
- JPA Specifications

## Herramientas de construcción

- Maven

## Pruebas

- JUnit 5
- Mockito
- MockMvc
- JaCoCo (Cobertura de pruebas)

---

# Cómo ejecutar el proyecto

## Prerrequisitos

- Java 17 instalado
- Maven instalado
- PostgreSQL configurado
- Git instalado
- Docker instalado (con integración WSL 2 activa)

---

## Clonar el proyecto

```bash
git clone https://github.com/jonatnmg/mentoriaceiba.git
```
---

La aplicación quedará disponible en:

IDE (VSCode)
```text
http://localhost:8080
```

Docker
```text
http://localhost:8081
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
| POST | /api/personas | Crear persona |
| GET | /api/personas | Listar personas |
| GET | /api/personas/{id} | Buscar persona por ID |
| PUT | /api/personas/{id} | Actualizar persona |
| DELETE | /api/personas/{id} | Eliminar persona |
| GET | /api/personas/busqueda | Realizar una búsqueda avanzada por nombre, apellido y edad. |

---

# Validaciones implementadas

La API realiza validaciones de entrada utilizando **Jakarta Bean Validation** y validaciones personalizadas, garantizando la integridad, consistencia y seguridad de los datos antes de ejecutar la lógica de negocio.

## PersonaDTO

Se implementaron las siguientes restricciones:

| Campo | Validación |
|--------|------------|
| nombre | Obligatorio, únicamente letras y espacios. Además, se valida que no contenga caracteres o etiquetas potencialmente maliciosas (XSS). |
| apellido | Obligatorio, únicamente letras y espacios. Además, se valida que no contenga caracteres o etiquetas potencialmente maliciosas (XSS). |
| email | Obligatorio y con formato válido de correo electrónico. |
| fechaNacimiento | Obligatoria, no puede ser futura ni nula y la persona no puede tener más de 100 años. |

## Validaciones de seguridad

Se implementó una validación personalizada para prevenir ataques de tipo **Cross-Site Scripting (XSS)**.

Esta validación inspecciona los campos de texto recibidos por la API y rechaza solicitudes que contengan etiquetas HTML o código potencialmente malicioso, evitando que este sea almacenado o procesado por la aplicación.

Entre los patrones bloqueados se encuentran, por ejemplo:

- Etiquetas HTML (`<script>`, `<img>`, `<iframe>`, etc.).
- Eventos HTML (`onclick`, `onload`, `onerror`, entre otros).
- Expresiones comúnmente utilizadas en ataques XSS.

---

# Búsqueda avanzada

Se implementó un mecanismo de búsqueda dinámica utilizando **Spring Data JPA Specifications**, permitiendo construir consultas de manera flexible.

Los criterios de búsqueda pueden combinarse entre sí, permitiendo realizar consultas más precisas según la información suministrada por el usuario.

Actualmente se soportan los siguientes filtros:

- Nombre.
- Apellido.
- Edad (Obligatorio).
- page (Obligatorio).
- size (Obligatorio).
- sort (Obligatorio).

Esta implementación facilita la escalabilidad del proyecto, ya que nuevos criterios de búsqueda pueden incorporarse sin modificar la estructura principal de las consultas.

---

# Manejo global de excepciones

Se implementó un manejador global de excepciones con el propósito de centralizar el tratamiento de errores generados por la aplicación, proporcionando respuestas consistentes al cliente y evitando la duplicación de código en los controladores.

### Características principales

- Centralización del manejo de excepciones en un único punto de la aplicación.
- Registro automático de errores mediante el puerto de **Logging**.
- Respuesta genérica en ambientes de producción para evitar la exposición de información sensible.
- Respuesta detallada en ambientes de desarrollo para facilitar la depuración de errores.
- Estructura uniforme en las respuestas HTTP generadas por las excepciones.

Gracias a esta estrategia, la aplicación mejora su mantenibilidad, facilita el diagnóstico de errores y reduce el riesgo de exponer información interna del sistema.

---

# Logging

La aplicación implementa un puerto de salida dedicado al registro de eventos (**Logging**), siguiendo los principios de la Arquitectura Hexagonal para mantener el dominio completamente desacoplado de cualquier tecnología de registro.

El sistema registra automáticamente los principales eventos de la aplicación, entre ellos:

- Inicio de las operaciones.
- Creación de personas.
- Consulta de personas.
- Actualización de personas.
- Eliminación de personas.
- Ejecución de búsquedas avanzadas.
- Registro de excepciones y errores inesperados.

La implementación mediante un **Puerto de Salida (Output Port)** permite sustituir fácilmente la tecnología de logging sin afectar la lógica de negocio, favoreciendo el desacoplamiento, la mantenibilidad y el cumplimiento de los principios SOLID.

---

# Arquitectura actual del proyecto

## Arquitectura Hexagonal (Ports & Adapters)

Actualmente el proyecto se encuentra implementado siguiendo el patrón de **Arquitectura Hexagonal (Ports & Adapters)**, cuyo objetivo principal es desacoplar la lógica de negocio de cualquier tecnología externa, facilitando la mantenibilidad, escalabilidad, reutilización y realización de pruebas unitarias.

La idea central de esta arquitectura es que el **Dominio** permanezca completamente independiente de la infraestructura, evitando dependencias directas con tecnologías como:

- Spring Boot.
- Spring Data JPA.
- PostgreSQL.
- Controladores REST.
- Frameworks o librerías externas.

Toda interacción con el exterior se realiza mediante **Puertos (Ports)** e **Implementaciones (Adapters)**, permitiendo reemplazar una tecnología por otra sin modificar la lógica de negocio.

## Organización del proyecto

La aplicación se encuentra dividida en las siguientes capas:

### Domain

Contiene el núcleo de la aplicación:

- Modelos de dominio.
- Puertos de entrada (Input Ports).
- Puertos de salida (Output Ports).

Esta capa no depende de Spring Boot ni de ninguna tecnología de infraestructura.

### Application

Implementa los casos de uso de la aplicación.

Aquí se encuentran:

- Servicios de aplicación.
- Validadores.
- Mapeadores.
- Orquestación de la lógica de negocio.

Los servicios únicamente conocen los puertos definidos por el dominio.

### Infrastructure

Contiene todas las implementaciones técnicas del sistema, entre ellas:

- Controladores REST.
- Adaptadores de persistencia.
- Repositorios JPA.
- Entidades de base de datos.
- Configuración de Spring.
- Manejo global de excepciones.
- Logging.
- Documentación Swagger.
- Configuración de seguridad y validaciones.

## Beneficios obtenidos

La adopción de esta arquitectura permitió:

- Desacoplar completamente el dominio de la infraestructura.
- Facilitar la realización de pruebas unitarias mediante Mockito.
- Cumplir con los principios SOLID.
- Reemplazar tecnologías externas sin modificar la lógica de negocio.
- Mejorar la organización, mantenibilidad y escalabilidad del proyecto.

---

# Estructura general

## Diagrama de flujo

<p align="center">
  <img src="https://private-user-images.githubusercontent.com/233952072/626005511-f48fa956-76ad-4d79-a3db-0d78c910fea8.png?jwt=eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJnaXRodWIuY29tIiwiYXVkIjoicmF3LmdpdGh1YnVzZXJjb250ZW50LmNvbSIsImtleSI6ImtleTUiLCJleHAiOjE3ODQ4NDkxMzgsIm5iZiI6MTc4NDg0ODgzOCwicGF0aCI6Ii8yMzM5NTIwNzIvNjI2MDA1NTExLWY0OGZhOTU2LTc2YWQtNGQ3OS1hM2RiLTBkNzhjOTEwZmVhOC5wbmc_WC1BbXotQWxnb3JpdGhtPUFXUzQtSE1BQy1TSEEyNTYmWC1BbXotQ3JlZGVudGlhbD1BS0lBVkNPRFlMU0E1M1BRSzRaQSUyRjIwMjYwNzIzJTJGdXMtZWFzdC0xJTJGczMlMkZhd3M0X3JlcXVlc3QmWC1BbXotRGF0ZT0yMDI2MDcyM1QyMzIwMzhaJlgtQW16LUV4cGlyZXM9MzAwJlgtQW16LVNpZ25hdHVyZT1lMDRiZjEyNzEyMDgyNmJiNzcyNzZkOGFkNjExN2RkNGNmYjU3MjFhYjYwMTQyNWE5YTYzNTAyOGRjNmUwYzcxJlgtQW16LVNpZ25lZEhlYWRlcnM9aG9zdCZyZXNwb25zZS1jb250ZW50LXR5cGU9aW1hZ2UlMkZwbmcifQ.2szVTiV1ZQS6BxzXbizY9jiaKyrn3H42mt4PmNNj6JI" width="100%">

</p>

---

## Flujo general de una petición

La aplicación implementa una arquitectura hexagonal basada en el patrón **Ports and Adapters**, separando claramente la lógica de negocio, los casos de uso y los detalles externos como HTTP, JPA y PostgreSQL.

El flujo general de una petición es el siguiente:

```text
┌──────────────────────────────────────────────────────────────────────────────┐
│                              CLIENTE                                         │
│                   Frontend / Postman / Swagger                       │
└──────────────────────────────────┬───────────────────────────────────────────┘
                                   │
                                   │ HTTP Request
                                   ▼
┌──────────────────────────────────────────────────────────────────────────────┐
│                    ADAPTADOR DE ENTRADA - REST                               │
│                                                                              │
│  PersonaController                                                           │
│  ├── Recibe la petición HTTP                                                │
│  ├── Obtiene los parámetros de la solicitud                                 │
│  ├── Valida los datos de entrada                                            │
│  └── Convierte DTOs a modelos de dominio                                    │
└──────────────────────────────────┬───────────────────────────────────────────┘
                                   │
                                   ▼
┌──────────────────────────────────────────────────────────────────────────────┐
│                              INPUT PORT                                      │
│                                                                              │
│  PersonaComandoPuerto                                                       │
│  ├── Crear persona                                                          │
│  ├── Actualizar persona                                                     │
│  └── Eliminar persona                                                       │
│                                                                              │
│  PersonaConsultaPuerto                                                      │
│  ├── Buscar persona por ID                                                  │
│  ├── Listar personas                                                        │
│  └── Realizar búsqueda avanzada                                             │
└──────────────────────────────────┬───────────────────────────────────────────┘
                                   │
                                   ▼
┌──────────────────────────────────────────────────────────────────────────────┐
│                                 Servicios                                    │
│                                                                              │
│  PersonaComandoServicio                                                     │
│  PersonaConsultaServicio                                                    │
│                                                                              │
│  Responsabilidades:                                                         │
│  ├── Ejecutar los casos de uso                                              │
│  ├── Aplicar reglas de negocio                                              │
│  ├── Coordinar validaciones                                                 │
│  ├── Utilizar mapeadores                                                     │
│  └── Comunicarse únicamente mediante puertos                                │
└──────────────────────────────┬───────────────────────────────────────────────┘
                               │
                 ┌─────────────┴─────────────┐
                 │                           │
                 ▼                           ▼
┌──────────────────────────────┐   ┌───────────────────────────────────────────┐
│           DOMAIN             │   │              OUTPUT PORTS                  │
│                              │   │                                           │
│  Persona                     │   │ PersonaRepositorioConsultaPuerto         │
│  PersonaBusquedaAvanzada     │   │ ├── Buscar por ID                        │
│                              │   │ ├── Listar personas                      │
│  Reglas de negocio           │   │ └── Buscar por filtros                   │
│  Excepciones de dominio      │   │                                           │
│                              │   │ PersonaRepositorioComandoPuerto          │
│                              │   │ ├── Guardar                               │
│                              │   │ ├── Actualizar                            │
│                              │   │ └── Eliminar                             │
└──────────────────────────────┘   └──────────────────┬────────────────────────┘
                                                       │
                                                       ▼
┌──────────────────────────────────────────────────────────────────────────────┐
│                  ADAPTADORES DE SALIDA - PERSISTENCIA                        │
│                                                                              │
│  PersonaRepositorioAdaptador                                                │
│  ├── Implementa los puertos de salida                                       │
│  ├── Convierte modelos de dominio a entidades JPA                           │
│  ├── Utiliza PersonaJpaRepositorio                                          │
│  ├── Utiliza PersonaSpecification para búsquedas avanzadas                  │
│  └── Convierte entidades JPA nuevamente a modelos de dominio                │
└──────────────────────────────────┬───────────────────────────────────────────┘
                                   │
                                   ▼
┌──────────────────────────────────────────────────────────────────────────────┐
│                              JPA / ORM                                       │
│                                                                              │
│  PersonaJpaRepositorio                                                      │
│  PersonaEntidad                                                             │
│                                                                              │
│  Responsable de la comunicación con la base de datos                        │
└──────────────────────────────────┬───────────────────────────────────────────┘
                                   │
                                   ▼
┌──────────────────────────────────────────────────────────────────────────────┐
│                              PostgreSQL                                      │
└──────────────────────────────────────────────────────────────────────────────┘
```
---

### Flujo detallado

#### 1. El cliente realiza una petición

El cliente realiza una petición HTTP a uno de los endpoints expuestos por `PersonaController`.

Ejemplo:

```text
POST /personas
GET  /personas/{id}
GET  /personas
PUT  /personas/{id}
DELETE /personas/{id}
```

---

#### 2. El Controller recibe la petición

El `PersonaController` funciona como un **adaptador de entrada**.

Su responsabilidad es:

* Recibir la petición HTTP.
* Obtener los parámetros, DTOs o cuerpos de la solicitud.
* Delegar la operación al puerto de entrada correspondiente.
* Convertir la respuesta del dominio al formato HTTP esperado.

El Controller no debe contener la lógica principal del negocio.

```text
HTTP Request
     │
     ▼
PersonaController
     │
     ▼
Input Port
```

---

#### 3. Se ejecuta la validación de entrada

Antes de ejecutar el caso de uso, se pueden aplicar validaciones sobre los datos recibidos.

Por ejemplo:

```text
Request
   │
   ▼
Validaciones de entrada
   │
   ├── Datos obligatorios
   ├── Formato del email
   ├── Sanitización de datos
   └── Validaciones Bean Validation
```

Si ocurre un error, los `Exception Handlers` transforman la excepción en una respuesta HTTP adecuada.

```text
Excepción
    │
    ▼
Exception Handler
    │
    ▼
ResponseEntity
    │
    ▼
HTTP 400 / 404 / 409 / 500
```

---

#### 4. El Controller utiliza un Input Port

El Controller no conoce directamente la implementación concreta del servicio.

En su lugar, depende de un puerto de entrada:

```text
PersonaController
        │
        ▼
PersonaComandoPuerto
        │
        ▼
PersonaComandoServicio
```

Para consultas:

```text
PersonaController
        │
        ▼
PersonaConsultaPuerto
        │
        ▼
PersonaConsultaServicio
```

Esto permite mantener desacoplada la capa de entrada de la implementación de los casos de uso.

---

#### 5. La capa de aplicación ejecuta el caso de uso

La capa de aplicación coordina el flujo de la operación.

Por ejemplo, para crear una persona:

```text
PersonaController
        │
        ▼
PersonaComandoPuerto
        │
        ▼
PersonaComandoServicio
        │
        ├── Valida reglas de negocio
        │
        ├── PersonaValidador
        │
        ├── PersonaMapeador
        │
        └── PersonaRepositorioComandoPuerto
```

La aplicación conoce los puertos, pero no necesita conocer directamente PostgreSQL, Hibernate o los detalles de Spring Data JPA.

---

#### 6. Se aplican las reglas de negocio

Las reglas propias del sistema se ejecutan en la capa de dominio y aplicación.

Por ejemplo:

```text
Crear Persona
      │
      ▼
¿El email ya está registrado?
      │
      ├── Sí ──► EmailException
      │
      └── No
             │
             ▼
        Continuar operación
```

El `PersonaValidador` se encarga de validar reglas como la unicidad del email.

---

#### 7. La aplicación utiliza un Output Port

Cuando la aplicación necesita guardar o consultar información, no accede directamente a PostgreSQL.

Utiliza un puerto de salida:

```text
PersonaComandoServicio
        │
        ▼
PersonaRepositorioComandoPuerto
        │
        ▼
PersonaRepositorioAdaptador
```

Para consultas:

```text
PersonaConsultaServicio
        │
        ▼
PersonaRepositorioConsultaPuerto
        │
        ▼
PersonaRepositorioAdaptador
```

Esta separación permite aplicar CQRS, separando las operaciones de lectura y escritura.

---

#### 8. El adaptador de persistencia transforma los modelos

El dominio utiliza el modelo:

```text
Persona
```

Mientras que la persistencia utiliza:

```text
PersonaEntidad
```

Por eso el adaptador de persistencia realiza las conversiones necesarias:

```text
┌────────────────────┐
│  Modelo de Dominio │
│      Persona       │
└──────────┬─────────┘
           │
           │ Mapeo
           ▼
┌────────────────────┐
│  Entidad de JPA    │
│  PersonaEntidad    │
└──────────┬─────────┘
           │
           ▼
       PostgreSQL
```

De esta manera, las anotaciones de JPA permanecen en la infraestructura y no contaminan el modelo de dominio.

---

#### 9. En las búsquedas avanzadas se construyen Specifications

Cuando el usuario realiza una búsqueda avanzada:

```text
GET /personas?nombre=Juan&apellido=García&fechaInicial=2000-01-01
```

El flujo es:

```text
Cliente
   │
   ▼
PersonaController
   │
   ▼
PersonaConsultaServicio
   │
   ▼
PersonaBusquedaAvanzada
   │
   ▼
PersonaRepositorioConsultaPuerto
   │
   ▼
PersonaRepositorioAdaptador
   │
   ▼
PersonaSpecification
   │
   ├── Filtro por nombre
   ├── Filtro por apellido
   └── Filtro por rango de fechas
   │
   ▼
JPA Specification
   │
   ▼
PostgreSQL
```

La `PersonaSpecification` construye dinámicamente los filtros que fueron enviados por el usuario.

Por ejemplo:

```text
nombre enviado       ──► Filtro por nombre
apellido enviado     ──► Filtro por apellido
fecha inicial/final  ──► Filtro por rango de fechas
```

Los filtros que no se envían no se agregan a la consulta si estos no son obligatorios, si lo son da una excepcion.

---

#### 10. La respuesta regresa por el mismo flujo

Una vez que la base de datos devuelve la información:

```text
PostgreSQL
    │
    ▼
PersonaJpaRepositorio
    │
    ▼
PersonaRepositorioAdaptador
    │
    ▼
PersonaEntidad
    │
    │ Mapeo
    ▼
Persona
    │
    ▼
Servicio de Aplicación
    │
    ▼
Input Port
    │
    ▼
PersonaController
    │
    ▼
HTTP Response
    │
    ▼
Cliente
```

---

## Manejo de errores

Los errores son gestionados mediante adaptadores de excepción especializados:

```text
┌──────────────────────────────────────┐
│              EXCEPCIÓN               │
└──────────────────┬───────────────────┘
                   │
                   ▼
        ┌──────────────────────┐
        │  Exception Handlers  │
        └──────────┬───────────┘
                   │
     ┌─────────────┼─────────────┐
     ▼             ▼             ▼
┌──────────┐ ┌───────────┐ ┌──────────────┐
│ 400      │ │ 404       │ │ 409          │
│ Bad Req. │ │ Not Found │ │ Conflict     │
└──────────┘ └───────────┘ └──────────────┘
```

Entre los handlers se encuentran:

```text
TipoInvalidoHandler
        │
        └── Parámetros con tipo inválido

ValidacionHandler
        │
        └── Errores de validación

ParametroFaltanteBusquedaAvanzadaHandler
        │
        └── Parámetros obligatorios ausentes

DataNotFoundHandler
        │
        └── Recursos no encontrados

EmailExceptionHandler
        │
        └── Email duplicado o conflicto de negocio

ExceptionGlobalHandler
        │
        └── Excepciones no controladas
```

---

## Resumen de la arquitectura

```text
┌─────────────────────────────────────────────────────────────────────┐
│                         INFRASTRUCTURE                              │
│                                                                     │
│  REST Adapter                                                       │
│  ├── PersonaController                                             │
│  ├── DTOs                                                          │
│  ├── Exception Handlers                                             │
│  └── Validators                                                     │
│                                                                     │
│  Persistence Adapter                                                │
│  ├── PersonaRepositorioAdaptador                                   │
│  ├── PersonaEntidad                                                │
│  ├── PersonaJpaRepositorio                                         │
│  └── PersonaSpecification                                           │
└──────────────────────────────┬──────────────────────────────────────┘
                               │
                               │ Input / Output Ports
                               ▼
┌─────────────────────────────────────────────────────────────────────┐
│                          APPLICATION                                │
│                                                                     │
│  PersonaComandoServicio                                            │
│  PersonaConsultaServicio                                           │
│  PersonaValidador                                                   │
│  PersonaMapeador                                                    │
└──────────────────────────────┬──────────────────────────────────────┘
                               │
                               ▼
┌─────────────────────────────────────────────────────────────────────┐
│                             DOMAIN                                  │
│                                                                     │
│  Models                                                             │
│  ├── Persona                                                        │
│  └── PersonaBusquedaAvanzada                                       │
│                                                                     │
│  Ports                                                              │
│  ├── Input Ports                                                    │
│  └── Output Ports                                                   │
│                                                                     │
│  Domain Exceptions                                                  │
└─────────────────────────────────────────────────────────────────────┘
```

### Principio principal

La dependencia de la aplicación siempre apunta hacia adentro:

```text
Infrastructure ─────► Application ─────► Domain
```

El dominio no conoce:

* Spring Boot.
* JPA.
* Hibernate.
* PostgreSQL.
* HTTP.
* Controllers.
* DTOs.

Los detalles externos pueden cambiar sin afectar la lógica central del negocio.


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

Implementa los casos de uso del sistema y orquesta la lógica de negocio mediante los puertos definidos en el dominio.

```text
application
├── mapeador
├── service
└── validator
```

### Responsabilidades

- Implementación de los casos de uso.
- Validaciones de negocio.
- Conversión entre modelos cuando es necesario.
- Comunicación entre el dominio y la infraestructura.

---

## Infrastructure

Contiene todas las implementaciones técnicas y dependencias con frameworks externos.

```text
infrastructure
├── adapter
│   ├── in
│   │   └── rest
│   └── out
│       └── persistence
├── config
├── exception
│   └── handler
└── util
```


### Responsabilidades:

- Controladores REST.
- DTOs.
- Adaptadores de persistencia (JPA).
- Repositorios.
- Configuración de Spring Boot.
- Manejo global de excepciones.
- Logging.
- Utilidades de infraestructura.

---

# Refactorización realizada

Inicialmente el proyecto seguía una arquitectura en capas tradicional, donde una única clase de servicio concentraba la mayoría de la lógica del negocio.

```text
PersonaService
```

Esta clase era responsable de:

- Crear personas.
- Consultar personas.
- Actualizar personas.
- Eliminar personas.
- Validar reglas de negocio.
- Comunicarse con la capa de persistencia.

Esta estructura generaba un alto acoplamiento entre las diferentes responsabilidades, dificultando el mantenimiento, la escalabilidad y la realización de pruebas unitarias.

Como parte del proceso de mejora, el proyecto fue refactorizado completamente hacia una **Arquitectura Hexagonal (Ports & Adapters)**, separando cada responsabilidad en componentes independientes.

## Antes

```text
PersonaController
        │
        ▼
 PersonaService
        │
        ▼
PersonaRepository
```

## Después

```text
PersonaController
        │
        ▼
 Puerto de Entrada
        │
        ▼
 Servicios de Aplicación
        │
        ▼
     Dominio
        │
        ▼
 Puerto de Salida
        │
        ▼
 Adaptador de Persistencia
        │
        ▼
   Base de Datos
```

Durante esta refactorización también se incorporaron:

- Separación entre comandos y consultas (CQRS).
- Búsquedas dinámicas mediante Specifications.
- Validaciones centralizadas utilizando Jakarta Bean Validation.
- Manejo global de excepciones.
- Registro centralizado de logs mediante un puerto de salida.
- Cobertura de pruebas superior al 85%.

---

# Beneficios obtenidos

La implementación de la Arquitectura Hexagonal permitió obtener los siguientes beneficios:

## Menor acoplamiento

La lógica del negocio permanece completamente independiente de Spring Boot, JPA y PostgreSQL.

## Mayor facilidad para realizar pruebas

Los casos de uso pueden probarse utilizando mocks de los puertos sin necesidad de levantar el contexto de Spring ni conectarse a una base de datos.

## Mejor mantenibilidad

Cada componente posee una única responsabilidad, facilitando futuras modificaciones y reduciendo el impacto de los cambios.

## Mayor escalabilidad

La infraestructura puede modificarse sin afectar el dominio.

Ejemplos:

- PostgreSQL → MySQL
- JPA → MongoDB
- REST → GraphQL

## Mayor reutilización

Los casos de uso pueden ser reutilizados por diferentes adaptadores de entrada.

Por ejemplo:

- API REST
- Aplicaciones móviles
- Aplicaciones de escritorio
- Sistemas de mensajería
- Integraciones con otros servicios

---

# Estrategia de pruebas

Se implementó una estrategia de pruebas unitarias enfocada en validar cada responsabilidad del sistema de forma independiente.

## Servicios de aplicación

### PersonaConsultaServicioTest

Valida:

- Buscar persona por ID.
- Listar personas.
- Manejo de registros inexistentes.

### PersonaComandoServicioTest

Valida:

- Crear personas.
- Actualizar personas.
- Eliminar personas.
- Validación de correo electrónico duplicado.
- Manejo de excepciones del dominio.

### PersonaBusquedaServicioTest

Valida:

- Búsqueda avanzada por nombre.
- Búsqueda avanzada por apellido.
- Búsqueda avanzada por edad.
- Conversión correcta de edad a rango de fechas.

---

## Validaciones

### PersonaValidadorTest

Valida:

- Disponibilidad del correo electrónico.
- Detección de correos duplicados.

### PersonaDTOTest

Valida:

- Restricciones de Jakarta Bean Validation.
- Validación de fecha futura.
- Validación de edad máxima (100 años).

---

## Controladores

### PersonaControllerTest

Valida:

- Endpoints REST.
- Códigos HTTP.
- Integración del controlador con los casos de uso.

---

## Persistencia

### PersonaSpecificationTest

Valida la construcción dinámica de consultas utilizando Spring Data JPA Specifications para los filtros de:

- Nombre.
- Apellido.
- Edad.

---

## Manejo de excepciones

### ExcepcionGlobalHandlerTest

Valida:

- Respuesta en ambiente de producción.
- Respuesta en ambiente de desarrollo.
- Registro de errores mediante el puerto de logging.

---

## Modelos del dominio

### PersonaBusquedaAvanzadaTest

Valida:

- Métodos setters.
- Método `toString()`.

---

# Principios SOLID aplicados

Durante el desarrollo del proyecto se aplicaron los principios SOLID con el objetivo de construir una aplicación desacoplada, mantenible y fácil de extender.

## S - Single Responsibility Principle (SRP)

Cada clase posee una única responsabilidad dentro de la aplicación.

Ejemplos:

- `PersonaConsultaServicio` → Gestiona únicamente las consultas de personas.
- `PersonaComandoServicio` → Gestiona las operaciones de creación, actualización y eliminación.
- `PersonaBusquedaServicio` → Encapsula la lógica de búsqueda avanzada.
- `PersonaValidador` → Realiza las validaciones del dominio.
- `PersonaSpecification` → Construye dinámicamente los criterios de búsqueda.
- `ExcepcionGlobalHandler` → Centraliza el manejo de excepciones.
- `PersonaController` → Expone los endpoints HTTP.
- `LoggingRepositoryAdapter` → Implementa el registro de eventos del sistema.

---

## O - Open/Closed Principle (OCP)

El sistema puede extenderse sin modificar el comportamiento existente.

Ejemplos:

- `EmailException`
- `DataNotFoundException`
- `PersonaSpecification`

Fue posible agregar nuevos criterios de búsqueda (nombre, apellido y edad) sin modificar el funcionamiento de los consumidores del servicio.

Asimismo, nuevas excepciones pueden incorporarse sin afectar las existentes.

---

## L - Liskov Substitution Principle (LSP)

Los componentes trabajan contra contratos (interfaces) y no contra implementaciones concretas.

Ejemplos:

```java
private final PersonaConsultaPuerto personaConsultaPuerto;
private final PersonaComandoPuerto personaComandoPuerto;
```

Cualquier implementación que respete estos contratos puede sustituirse sin afectar el comportamiento de la aplicación.

---

## I - Interface Segregation Principle (ISP)

Los puertos fueron divididos según la responsabilidad de cada caso de uso.

Ejemplos:

```text
PersonaConsultaPuerto
PersonaComandoPuerto
PersonaRepositorioConsultaPuerto
PersonaRepositorioComandoPuerto
LogginRepositoryPuerto
```

De esta manera, cada componente depende únicamente de los métodos que realmente necesita, evitando interfaces con responsabilidades mezcladas.

---

## D - Dependency Inversion Principle (DIP)

Los servicios de aplicación dependen de abstracciones y no de implementaciones concretas.

Ejemplos:

```java
private final PersonaRepositorioConsultaPuerto repositorioConsulta;
private final PersonaRepositorioComandoPuerto repositorioComando;
private final LogginRepositoryPuerto logginRepositoryPuerto;
```

Gracias a este principio, la lógica de negocio permanece desacoplada de tecnologías como Spring Boot, JPA, PostgreSQL y Logback, facilitando el mantenimiento, las pruebas unitarias y la sustitución de implementaciones.
---

# 🐳 Ejecución con Docker y Arquitectura de Red

El proyecto se encuentra totalmente contenedorizado mediante **Docker** y **Docker Compose**. Esta infraestructura permite empaquetar tanto la API REST (Spring Boot) como el sistema de gestión de base de datos (PostgreSQL) dentro de un entorno aislado, portable y reproducible.

### Requisitos previos

- **Docker Desktop** (con WSL 2 habilitado en Windows).
- **Docker Compose** V2.

---

### Instrucciones para levantar el entorno

#### 1. Construir e iniciar todos los servicios

Desde la raíz del proyecto, ejecuta:

```bash
docker compose up -d --build
```
---

## 🔌 Estrategia y Arquitectura de Puertos

Para permitir la convivencia armónica entre el entorno de desarrollo local (ejecución directa desde el IDE/VS Code) y el entorno contenedorizado, se implementó una estrategia de **Mapeo de Puertos Diferenciados**.

```text
 ┌────────────────────────────────────────────────────────────────────────┐
 │   [VS Code / Local]                                                    │
 │   ├── App Spring Boot  ──────► http://localhost:8080                   │
 │   └── PostgreSQL Local ──────► localhost:5432                          │
 │                                                                        │
 │   [Docker Network: app-network]                                        │
 │   ├── Container App    ──────► Mapeado a http://localhost:8081         │
 │   │                        (Internamente en Docker escucha en 8080)    │
 │   └── Container DB     ──────► Mapeado a localhost:5433                │
 │                            (Internamente en Docker escucha en 5432)    │
 └────────────────────────────────────────────────────────────────────────┘
```
---

# Historia del proyecto

El proyecto inició como una API REST desarrollada bajo una **arquitectura tradicional por capas** (Controller → Service → Repository), cuyo objetivo principal era gestionar personas mediante operaciones CRUD.

A medida que el desarrollo avanzó y surgieron nuevos requerimientos funcionales y de calidad, se llevó a cabo una refactorización progresiva con el propósito de mejorar la mantenibilidad, escalabilidad y desacoplamiento de la aplicación.

Durante esta evolución se implementaron las siguientes mejoras:

- Migración completa a **Arquitectura Hexagonal (Ports & Adapters)**.
- Aplicación de los **principios SOLID** en la organización de los componentes.
- Separación de los casos de uso mediante **Comandos (Command)** y **Consultas (Query)**.
- Implementación de puertos de entrada y puertos de salida para desacoplar el dominio de la infraestructura.
- Creación de adaptadores para la persistencia, la exposición de servicios REST y el registro de eventos (logging).
- Implementación de una búsqueda avanzada mediante **Spring Data JPA Specifications**, permitiendo combinar filtros por nombre, apellido y edad.
- Incorporación de validaciones de negocio y validaciones de entrada utilizando **Jakarta Bean Validation**, incluyendo la restricción de edad máxima (100 años) y la prevención de caracteres potencialmente maliciosos.
- Centralización del manejo de excepciones mediante un manejador global con respuestas diferenciadas para ambientes de desarrollo y producción.
- Documentación de la API utilizando **OpenAPI (Swagger)**.
- Implementación de pruebas unitarias desacopladas con **JUnit 5**, **Mockito** y **MockMvc**, alcanzando una cobertura superior al **97%** mediante **JaCoCo**.

---

## 🛡️ Estrategia de Seguridad

Con el objetivo de fortalecer la seguridad de la aplicación, se implementaron mecanismos de validación que permiten detectar y bloquear datos maliciosos antes de que ingresen a la lógica de negocio.

Siguiendo los principios de la **Arquitectura Hexagonal**, todas las validaciones de entrada se realizan en la **capa de infraestructura**, evitando que información inválida o potencialmente peligrosa alcance el dominio de la aplicación.

### Validación de caracteres permitidos

Los campos de texto del `PersonaDTO` (`nombre` y `apellido`) utilizan expresiones regulares mediante **Jakarta Bean Validation**, permitiendo únicamente:

- Letras (mayúsculas y minúsculas).
- Letras con acentos.
- La letra **ñ**.
- Espacios.

Cualquier intento de enviar caracteres especiales, etiquetas HTML o scripts es rechazado automáticamente con una respuesta **HTTP 400 (Bad Request)**.

Ejemplo de entradas rechazadas:

```text
<script>alert('XSS')</script>

Juan123

Juan@

Juan<>
```

### Validación personalizada para texto libre

Se implementó la anotación personalizada **`@Sanitized`**, encargada de validar campos de texto libre.

Esta validación detecta patrones asociados a ataques **Cross-Site Scripting (XSS)**, bloqueando contenido que incluya etiquetas HTML potencialmente peligrosas antes de que sea procesado por la aplicación.

Ejemplo:

```html
<script>alert('Ataque')</script>
```

La petición es rechazada automáticamente por el sistema.

### Beneficios obtenidos

- Protección contra intentos básicos de ataques XSS.
- Validación temprana de los datos recibidos.
- Separación entre validaciones de infraestructura y reglas de negocio.
- Cumplimiento del principio **Defense in Depth**, agregando una capa adicional de protección a la API.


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