# Sistema de Gestión de Ligas Deportivas

## Descripción General

Este proyecto consiste en una aplicación web para la gestión de ligas deportivas, desarrollada bajo una arquitectura cliente–servidor.  
El sistema permite administrar ligas, equipos, jugadores, entrenadores y competencias, además de mostrar estadísticas mediante tablas y gráficas.

La aplicación está compuesta por:
- **Backend**: API REST desarrollada con Spring Boot.
- **Frontend**: Aplicación web desarrollada con Angular (standalone).

---

## Arquitectura

El sistema sigue una arquitectura cliente–servidor:

- **Backend (Spring Boot)**  
  Encargado de la lógica de negocio, persistencia de datos y seguridad mediante JWT.

- **Frontend (Angular)**  
  Consume la API REST, gestiona la autenticación y muestra la información al usuario de forma visual, incluyendo gráficas.

---

## Seguridad

El sistema implementa autenticación mediante **JSON Web Tokens (JWT)** para proteger los endpoints del backend.

### Flujo de autenticación:
1. El usuario inicia sesión con sus credenciales.
2. El backend valida las credenciales.
3. Se genera un token JWT.
4. El frontend almacena el token.
5. El token se envía en cada petición protegida mediante un interceptor.

---

## Tecnologías Utilizadas

### Backend
- Java
- Spring Boot
- Spring Security
- JWT
- JPA / Hibernate
- MySQL

### Frontend
- Angular (standalone)
- TypeScript
- HTML
- CSS
- Chart.js (gráficas)

---

## Funcionalidades Principales

**Gestión de datos**
- CRUD de ligas
- CRUD de equipos
- CRUD de jugadores
- CRUD de entrenadores
- Gestión de competencias

**Seguridad**
- Login con JWT
- Rutas protegidas
- Interceptor de autenticación
  
**Estadísticas**
- Equipos con más partidos ganados (tabla y gráfica)
- Equipos por liga (tabla y gráfica)

