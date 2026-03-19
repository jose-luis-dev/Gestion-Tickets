# Sistema de Gestión de Tickets - Java Backend

Proyecto desarrollado en **Java** con enfoque en la construcción progresiva de un backend profesional, partiendo desde fundamentos hasta una arquitectura lista para migrar a **Spring Boot** 


## Descripción

Sistemas de gestión de tickets que permite administrar solicitudes de soporte, incluyendo su creación, seguimiento, priorización y cierre.
El proyecto ha evolucionado desde una implementación básica en consola hasta una arquitectura por capas con persistencia en base de datos.

---

## Funcionalidades

- Crear tickets de soporte
- Listar tickets registrados
- Consultar ticket por ID
- Gestionar estado del ticket (ABIERTO, EN_PROCESO, CERRADO, CANCELADO)
- Asignar prioridad al ticket (ALTA, MEDIA, BAJA)
- Eliminación lógica de tickets (ACTIVO/INACTIVO)
- Control de acceso por roles (ADMIN/USER)
- Generación de estadísticas de tickets

---
## Arquitectura actual

El proyecto sigue una arquitectura por capas:

UI (Consola) -> Application Layer (UseCases) -> Service (Lógica de negocio) -> Repository (JDBC) -> MySql

## Componentes clave

- UseCase: representan operaciones del sistema (Create, Update, Delete, etc.)
- Service: contiene la lógica de negocio
- Repository: acceso a datos mediante JDBC
- ApplicationConfig: contenedor de dependencias (loC manual)

---

## Tecnologías utilizadas

- Java 17+
- Maven
- JDBC
- MySQL
- Programación Orientada a Objetos (POO)

---

## Evolución del proyecto

v1.0.0 - Console Versión

- CRUD de tickets en memoria
- Uso de ArrayList
- Menú interactivo
- Roles básicos

v1.0 - jdbc - Persistence Layer

 - Migración a Maven
 - Integración con MySQL
 - CRUD persistente con JDBC
 - Eliminación lógica de registros

v1.1-useCases - Application Layer

- Refactor a arquitectura por capas
- Implementación de Dependency Injection manual
- Introducción de Use Case Pattern
- Separación de responsabilidades (UI/Application/Domain)

## Próximo paso

- Migración a API REST con Spring Boot
- Implementación de controladores REST
- Manejo global de excepciones
- Seguridad con JWT


---

## Objetivo del proyecto

Desarrollar un backend desde cero comprendiendo:

- Fundamentos de Java
- Persistencia con JDBC
- Diseño de arquitectura backend
- Principios SOLID y separación de responsabilidades

Antes de implementar frameworks como Spring Boot.

---

## Ejecución del proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/jose-luis-dev/Gestion-Tickets.git
2. Configurar base de datos MySQL
3. Ejecutar la aplicación desde la clase **Main**

---
# Estado actual

Proyecto en evolución hacia una arquitectura backend completa con API REST.
