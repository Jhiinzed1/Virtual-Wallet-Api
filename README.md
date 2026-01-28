# 💰 Billetera Virtual API (Finanzas)

API RESTful desarrollada con **Spring Boot** para la gestión de una billetera virtual. Permite el registro de usuarios, creación automática de cuentas, transferencias de dinero y consulta de historial de movimientos.

Proyecto ideal para demostrar conocimientos en arquitectura en capas, seguridad y buenas prácticas de desarrollo backend.

---

## 🚀 Tecnologías Utilizadas

*   **Java 21**: Lenguaje de programación.
*   **Spring Boot 3**: Framework principal.
*   **Spring Security**: Autenticación y encriptación de contraseñas (BCrypt).
*   **Spring Data JPA**: Abstracción de base de datos y repositorios.
*   **MySQL**: Base de datos relacional.
*   **Lombok**: Reducción de código boilerplate (Getters/Setters).
*   **Maven**: Gestión de dependencias.

---

## ✨ Funcionalidades Principales

1.  **Usuarios**:
    *   Registro de nuevos usuarios (con encriptación de contraseña).
    *   Asignación automática de una **Cuenta** con saldo inicial de bienvenida ($1000).
    *   Consulta de perfil y saldo.
    *   Eliminación de usuarios (Soft/Hard delete según implementación).
2.  **Seguridad**:
    *   Encriptación de contraseñas con **BCrypt**.
    *   Configuración de rutas públicas y privadas (actualmente en modo prueba).
3.  **Transacciones**:
    *   Transferencias de dinero entre cuentas.
    *   Validación de saldos insuficientes.
    *   Registro doble de movimientos (Egreso en origen / Ingreso en destino).
4.  **Historial**:
    *   Consulta detallada de movimientos por cuenta.
    *   Descripciones claras de operaciones ("Transferencia a...", "Recibido de...").
5.  **Manejo de Errores**:
    *   Respuestas HTTP 404 (Not Found) personalizadas y limpias.

---

## 🛠️ Instalación y Configuración

### Prerrequisitos
*   Java JDK 21 instalado.
*   MySQL Server instalado y corriendo.

### Pasos
1.  **Clonar el repositorio**:
    ```bash
    git clone https://github.com/Jhiinzed1/Virtual-Wallet-Api.git
    cd Virtual-Wallet-Api
    ```

2.  **Configurar Base de Datos**:
    *   Crea una base de datos vacía llamada `finanzas` en tu MySQL.
    *   Abre `src/main/resources/application.properties` y configura tu usuario/pass:
        ```properties
        spring.datasource.url=jdbc:mysql://localhost:3306/finanzas
        spring.datasource.username=TU_USUARIO_MYSQL
        spring.datasource.password=TU_CONTRASEÑA_MYSQL
        ```

3.  **Ejecutar la aplicación**:
    ```bash
    ./mvnw spring-boot:run
    ```

---

## 📡 Documentación de la API

### 👤 Usuarios

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `POST` | `/api/usuarios/registrar` | Registra un usuario nuevo. Body: `{ "nombre": "...", "email": "...", "password": "..." }` |
| `GET` | `/api/usuarios/{id}` | Obtiene perfil del usuario. |
| `DELETE` | `/api/usuarios/eliminar/{id}` | Elimina un usuario por ID. |

### 💳 Cuentas

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/cuentas/{id}` | Obtiene detalle de cuenta y saldo. |
| `GET` | `/api/cuentas/{id}/transacciones` | Obtiene historial completo de movimientos. |

### 💸 Transacciones

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `POST` | `/api/transacciones/transferir` | Realiza una transferencia. Body: `{ "cuentaOrigenId": 9, "cuentaDestinoId": 10, "monto": 500 }` |

---

## 👨‍💻 Autor
Desarrollado por **[Dylan Carreño]**.
