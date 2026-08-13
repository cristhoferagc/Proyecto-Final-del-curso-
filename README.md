# 🍽️ Sistema de Gestión para Restaurante

API REST desarrollada con Java y Spring Boot para la gestión de un restaurante.

El sistema permite administrar usuarios, roles, categorías, productos, pedidos, detalles de pedidos y pagos mediante una API REST conectada a una base de datos MySQL.

---

## 📌 Descripción

Este proyecto tiene como objetivo desarrollar el backend de un sistema de gestión para restaurantes.

La API permite centralizar diferentes operaciones del restaurante, facilitando la administración de:

- Usuarios
- Roles
- Categorías
- Productos
- Pedidos
- Detalles de pedidos
- Pagos

El proyecto utiliza una arquitectura basada en capas para separar las responsabilidades de cada componente.

---

## 🎯 Objetivos del proyecto

- Implementar una API REST utilizando Spring Boot.
- Aplicar operaciones CRUD.
- Conectar una aplicación Java con MySQL.
- Implementar relaciones entre entidades.
- Manejar usuarios y roles.
- Aplicar autenticación y autorización.
- Utilizar Spring Data JPA para la persistencia de datos.
- Probar los endpoints mediante Postman.

---

## 🛠️ Tecnologías utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- MySQL
- Maven
- Postman
- Git
- GitHub
- Visual Studio Code

---

## 🏗️ Arquitectura

El proyecto utiliza una arquitectura por capas:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
MySQL

📡 Endpoints

Usuarios

GET     /api/usuarios
GET     /api/usuarios/{id}
POST    /api/usuarios
PUT     /api/usuarios/{id}
DELETE  /api/usuarios/{id}

Categorías

GET     /api/categorias
GET     /api/categorias/{id}
POST    /api/categorias
PUT     /api/categorias/{id}
DELETE  /api/categorias/{id}


Productos

GET     /api/productos
GET     /api/productos/{id}
POST    /api/productos
PUT     /api/productos/{id}
DELETE  /api/productos/{id}


Pedidos

GET     /api/pedidos
GET     /api/pedidos/{id}
POST    /api/pedidos
PUT     /api/pedidos/{id}
DELETE  /api/pedidos/{id}

Pagos

GET     /api/pagos
GET     /api/pagos/{id}
POST    /api/pagos
PUT     /api/pagos/{id}
DELETE  /api/pagos/{id}

Detalles de pedidos

GET     /api/detalles-pedido
GET     /api/detalles-pedido/{id}
POST    /api/detalles-pedido
PUT     /api/detalles-pedido/{id}
DELETE  /api/detalles-pedido/{id}

🔄 Operaciones CRUD

El sistema implementa las operaciones fundamentales:

Operación	HTTP
Crear	    POST
Consultar	GET
Actualizar	PUT
Eliminar	DELETE

Estas operaciones permiten administrar los diferentes recursos del restaurante.

🔒 Seguridad

El proyecto utiliza Spring Security para controlar el acceso a los diferentes recursos.

Los roles disponibles son:

ROLE_ADMIN
ROLE_MESERO
ROLE_CAJERO
ROLE_COCINERO

Los permisos se configuran dependiendo del recurso al que se intenta acceder.


                 ┌──────────────┐
                 │    USUARIO   │
                 └──────┬───────┘
                        │
                        │
                 ┌──────▼───────┐
                 │     ROL      │
                 └──────────────┘


┌──────────────┐
│  CATEGORÍA   │
└──────┬───────┘
       │
       ▼
┌──────────────┐
│   PRODUCTO   │
└──────┬───────┘
       │
       ▼
┌──────────────┐
│    PEDIDO    │
└──────┬───────┘
       │
       ▼
┌────────────────────┐
│ DETALLE DE PEDIDO  │
└────────────────────┘
       │
       ▼
┌──────────────┐
│     PAGO     │
└──────────────┘
👨‍💻 Autor

CRISTHOFER GARCIA

Proyecto de curso desarrollado utilizando Java, Spring Boot y MySQL.
