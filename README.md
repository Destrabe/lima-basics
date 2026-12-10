# Lima Basics — Plataforma E-Commerce (Java + Spring Boot + MySQL)

Aplicación web de comercio electrónico desarrollada en **Java** con **Spring Boot**, **Thymeleaf**, **Tailwind CSS** y **MySQL** bajo una arquitectura **multicapas** (`api`, `config`, `controllers`, `dto`, `entities`, `repositories`, `services`). Permite gestionar y visualizar un catálogo de prendas básicas, administrar un carrito de compras, procesar pedidos, gestionar usuarios, controlar productos mediante un panel administrativo (`/admin/dashboard`) y consumir servicios REST con validaciones y autenticación mediante cookie `HttpOnly`.

---

## Tecnologías utilizadas

- **Backend:** Java 17+ / Spring Boot 3.4.5 (Spring Web, Spring Data JPA, Validation)
- **Frontend:** Thymeleaf, HTML5, Tailwind CSS
- **Base de datos:** MySQL 8.0+
- **Gestor de dependencias:** Maven

---

## Requisitos previos (Antes de empezar)

Para ejecutar este proyecto en una computadora desde cero, necesitas tener instalado lo siguiente:

1. **Java Development Kit (JDK) 17 o superior** (recomendado JDK 17 o 21).
   - Verifica tu instalación ejecutando en la terminal: `java -version`
2. **Servidor MySQL** (puede ser mediante **WAMP**, **XAMPP**, **Laragon** o **MySQL Workbench/Server**).
3. **Git** para clonar el repositorio.
4. _(Opcional)_ **Apache Maven** instalado globalmente, aunque el proyecto incluye el _Maven Wrapper_ (`mvnw`) para ejecutarlo sin necesidad de instalar Maven por separado.
5. _(Opcional)_ **Postman** o **cURL** para probar los endpoints de la API REST.

---

## Guía paso a paso para ejecutar el proyecto desde cero

### Paso 1: Clonar el repositorio

Abre una terminal (CMD, PowerShell o Git Bash), ubícate en la carpeta donde guardas tus proyectos y ejecuta:

```bash
git clone https://github.com/Destrabe/lima-basics.git
cd lima-basics
```

---

### Paso 2: Encender el servidor MySQL y preparar la base de datos

1. Inicia los servicios de **MySQL** en tu gestor local (por ejemplo, abre **WAMP**, **XAMPP** o **Laragon** y asegúrate de que el servicio MySQL esté activo/en verde).
2. Tienes dos opciones para la base de datos `limabasics_db`:
   - **Automática (recomendada):** Al mantener `createDatabaseIfNotExist=true` en `application.properties`, MySQL creará la base de datos `limabasics_db` automáticamente al arrancar la aplicación y Hibernate generará las tablas (`hibernate.ddl-auto=update`).
   - **Manual con script SQL:** Si prefieres crear la base de datos y las tablas manualmente desde **phpMyAdmin** o **MySQL Workbench**, ejecuta el script incluido en `src/main/resources/schema.sql`.

> **Nota:** No necesitas insertar registros manualmente. Al iniciar la aplicación por primera vez, `DataInitializer` cargará automáticamente el usuario administrador y el catálogo base.

---

### Paso 3: Configurar las credenciales de conexión

Abre el archivo `src/main/resources/application.properties` y verifica que los datos de conexión coincidan con tu entorno local de MySQL:

```properties
spring.application.name=limabasics

# Configuración de la base de datos MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/limabasics_db?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=

# Configuración de JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

- Si tu usuario de MySQL tiene contraseña (en XAMPP/WAMP suele ser vacía `""`, mientras que en instalaciones independientes suele ser `root`), escríbela en `spring.datasource.password=tu_contraseña`.
- Si usas un puerto distinto al `3306`, cámbialo en la URL.

---

### Paso 4: Compilar y ejecutar la aplicación

Desde la raíz del proyecto (donde está el archivo `pom.xml`), ejecuta el siguiente comando en la terminal:

**En Windows (CMD / PowerShell):**

```bash
.\mvnw.cmd spring-boot:run
```

**En Linux / macOS:**

```bash
./mvnw spring-boot:run
```

_(También puedes abrir el proyecto en **Visual Studio Code**, **IntelliJ IDEA** o **Eclipse** y ejecutar la clase principal `LimaBasicsApplication.java`)._

Espera unos segundos hasta que en la consola aparezca un mensaje similar a:
`Started LimaBasicsApplication in X.XXX seconds`

---

### Paso 5: Abrir la aplicación en el navegador

Con la aplicación corriendo, abre tu navegador web e ingresa a:

- **Tienda principal (Inicio):** [http://localhost:8080](http://localhost:8080)
- **Catálogo de productos:** [http://localhost:8080/catalog](http://localhost:8080/catalog)
- **Panel de administración:** [http://localhost:8080/admin/dashboard](http://localhost:8080/admin/dashboard)

---

## Credenciales de acceso (Datos iniciales)

Al arrancar el proyecto por primera vez, la base de datos se inicializa automáticamente con una cuenta de administrador para que puedas probar la gestión del sistema de inmediato:

- **Correo / Usuario:** `admin@limabasics.pe`
- **Contraseña:** `admin123`

---

## Endpoints REST principales (Postman / cURL)

- **Login con cookie `HttpOnly`:** `POST /api/login?email=admin@limabasics.pe&password=admin123`
- **Perfil de usuario (DTO):** `GET /api/perfil/{id}`
- **CRUD de productos:**
  - `GET /api/productos` — Listar todos los productos
  - `GET /api/productos/{id}` — Obtener producto por ID (con validación `@Positive`)
  - `POST /api/productos` — Crear producto (con validación `@Valid` sobre `ProductoDTO`)
  - `PUT /api/productos/{id}` — Actualizar producto
  - `DELETE /api/productos/{id}` — Eliminar producto
- **Consultas JPA y SQL Nativo:**
  - `GET /api/productos/categoria/jpa/{categoria}` — Select con Spring Data JPA
  - `GET /api/productos/categoria/nativo/{categoria}` — Select con consulta SQL nativa

---

## Estructura principal del proyecto

```text
├── src/
│   ├── main/
│   │   ├── java/com/example/limabasics/
│   │   │   ├── api/            # Controladores REST (CRUD, Login HttpOnly, Consultas)
│   │   │   ├── config/         # Configuración CORS y manejo global de excepciones
│   │   │   ├── controllers/    # Controladores web MVC (Thymeleaf)
│   │   │   ├── dto/            # Objetos de transferencia y validación de datos
│   │   │   ├── entities/       # Entidades JPA (Producto, Usuario, Pedido, etc.)
│   │   │   ├── repositories/   # Interfaces de acceso a datos con Spring Data JPA
│   │   │   └── services/       # Interfaces e implementaciones de lógica de negocio
│   │   └── resources/
│   │       ├── static/         # Imágenes y recursos estáticos (sprite.svg)
│   │       ├── templates/      # Vistas HTML con Thymeleaf y fragmentos
│   │       ├── application.properties
│   │       └── schema.sql      # Script SQL de creación de tablas
├── pom.xml                     # Dependencias y configuración de Maven
└── README.md
```

---

## Solución de problemas comunes

- **Error `Communications link failure` al iniciar:** El servicio de MySQL está apagado o el puerto `3306` no coincide. Verifica que WAMP/XAMPP/Laragon tenga MySQL iniciado.
- **Error `Public Key Retrieval is not allowed`:** Asegúrate de mantener `allowPublicKeyRetrieval=true&useSSL=false` en `spring.datasource.url`.
- **Error `Unknown database 'limabasics_db'`:** Verifica que `createDatabaseIfNotExist=true` esté en `application.properties` o ejecuta `src/main/resources/schema.sql` manualmente en MySQL.
- **Puerto `8080` ocupado:** Si otro programa usa el puerto `8080`, agrega `server.port=8081` en `application.properties` y entra a `http://localhost:8081`.
