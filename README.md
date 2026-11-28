#  Pastelería Mil Sabores — Aplicación Fullstack (React + Spring Boot)

Backend de la plataforma Pastelería Mil Sabores: migración a arquitectura Fullstack integrando React (Vite) con API REST en Java Spring Boot, MySQL y seguridad JWT con control de roles.

---

## Descripción del Proyecto

Backend del proyecto **Pastelería Mil Sabores**. Esta etapa representa la evolución y migración de la aplicación web hacia una arquitectura cliente-servidor completa, conectando el frontend desarrollado en **React (Vite)** con una **API REST en Java Spring Boot**, persistencia relacional en **MySQL** y autenticación stateless mediante **JWT (JSON Web Tokens)** con autorización basada en roles (`Administrador` y `Cliente`).

###  Tecnologías Utilizadas
* **Backend:** Java 21 (LTS), Spring Boot 3.4.5, Spring Data JPA / Hibernate, Spring Security + JJWT (0.12.6), Springdoc OpenAPI (Swagger UI), Lombok.
* **Base de Datos:** MySQL (`pasteleria_db` gestionada vía XAMPP).
* **Frontend:** React 18+, Vite, React Router DOM, Bootstrap 5, Vitest + React Testing Library.

### Instalación y Ejecución
1. **Base de Datos:** Inicia **Apache** y **MySQL** en el Panel de Control de XAMPP (puerto `3306`).
2. **Backend (Spring Boot):** Desde la carpeta `backend`, ejecuta `./mvnw spring-boot:run`. El sistema creará la base de datos `pasteleria_db`, sus tablas y cargará automáticamente los 16 productos iniciales y usuarios de prueba.
   * **Swagger UI:** `http://localhost:8080/swagger-ui.html`
3. **Frontend (React):** Desde la carpeta del frontend, ejecuta `npm install` y luego `npm run dev` (`http://localhost:5173`).

### Credenciales de Prueba (Precargadas)
| Rol | Correo Electrónico | Contraseña | Permisos |
| :--- | :--- | :--- | :--- |
| **Administrador** | `admin@duoc.cl` | `admin123` | Acceso al Panel Admin, CRUD de Productos y Usuarios |
| **Cliente** | `cliente@gmail.com` | `cliente123` | Navegación, carrito de compras y generación de pedidos |

### Principales Endpoints de la API REST
| Método | Endpoint | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/login` | Público | Autentica credenciales y retorna el **Token JWT** y rol |
| `POST` | `/api/auth/registro` | Público | Registra un nuevo usuario con rol `Cliente` |
| `GET` | `/api/productos` | Público | Obtiene el catálogo completo de productos |
| `POST` | `/api/productos` | `ADMIN` | Crea un nuevo producto en la base de datos |
| `PUT` | `/api/productos/{id}` | `ADMIN` | Actualiza datos o stock de un producto |
| `DELETE` | `/api/productos/{id}` | `ADMIN` | Elimina un producto del catálogo |
| `GET/POST/PUT/DELETE` | `/api/usuarios/**` | `ADMIN` | Gestión CRUD completa de usuarios |
| `POST` | `/api/pedidos` | Autenticado | Procesa la compra del carrito y descuenta el stock |

Autores: Todos los contribuidores del repositorio 
