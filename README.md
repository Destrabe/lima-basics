# Lima Basics — Plataforma E-Commerce (Java + Spring Boot + MySQL)

Aplicación web de comercio electrónico desarrollada en **Java** con **Spring Boot**, **Thymeleaf**, **Tailwind CSS** y **MySQL**. Permite gestionar y visualizar un catálogo de prendas básicas, administrar un carrito de compras, procesar pedidos, gestionar usuarios y controlar productos mediante un panel administrativo (`/admin/dashboard`).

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

---

## Guía paso a paso para ejecutar el proyecto desde cero

### Paso 1: Clonar el repositorio

Abre una terminal (CMD, PowerShell o Git Bash), ubícate en la carpeta donde guardas tus proyectos y ejecuta:

```bash
git clone https://github.com/Destrabe/lima-basics.git
cd lima-basics
```

---

### Paso 2: Encender el servidor MySQL y crear la base de datos

1. Inicia los servicios de **MySQL** en tu gestor local (por ejemplo, abre **WAMP** o **XAMPP** y asegúrate de que el servicio MySQL esté activo/en verde).
2. Abre **phpMyAdmin**, **MySQL Workbench** o la consola de MySQL.
3. Crea una nueva base de datos vacía llamada `limabasics` con cotejamiento `utf8mb4_general_ci`:

```sql
CREATE DATABASE limabasics CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
```

> **Nota:** No necesitas crear las tablas ni insertar registros manualmente. Al iniciar la aplicación por primera vez, Spring Boot creará automáticamente toda la estructura de tablas (`hibernate.ddl-auto=update`) y cargará los datos iniciales por defecto (usuario administrador y catálogo base).

---

### Paso 3: Configurar las credenciales de conexión

Abre el archivo `src/main/resources/application.properties` y verifica que los datos de conexión coincidan con tu entorno local de MySQL:

```properties
spring.application.name=limabasics

# Configuración de la base de datos MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/limabasics?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=

# Configuración de JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

- Si tu usuario de MySQL tiene contraseña (por ejemplo, en XAMPP/WAMP suele ser vacía `""`, mientras que en instalaciones independientes suele ser `root`), escríbela en `spring.datasource.password=tu_contraseña`.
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

_(También puedes abrir el proyecto en **IntelliJ IDEA**, **Eclipse** o **Visual Studio Code** con la extensión Extension Pack for Java y ejecutar la clase principal `LimabasicsApplication.java`)._

Espera unos segundos hasta que en la consola aparezca un mensaje similar a:
`Started LimabasicsApplication in X.XXX seconds`

---

### Paso 5: Abrir la aplicación en el navegador

Con la aplicación corriendo, abre tu navegador web e ingresa a:

- **Tienda principal (Inicio):** [http://localhost:8080](http://localhost:8080)
- **Catálogo de productos:** [http://localhost:8080/catalog](http://localhost:8080/catalog)
- **Panel de administración:** [http://localhost:8080/admin/dashboard](http://localhost:8080/admin/dashboard)

---

## Credenciales de acceso (Datos iniciales)

Al arrancar el proyecto por primera vez, la base de datos se inicializa automáticamente con una cuenta de administrador para que puedas probar la gestión del sistema de inmediato:

- **Correo / Usuario:** `admin@limabasics.com`
- **Contraseña:** `admin123`

## Estructura principal del proyecto

```text
├── src/
│   ├── main/
│   │   ├── java/com/example/limabasics/
│   │   │   ├── controllers/    # Controladores web y endpoints REST
│   │   │   ├── dto/            # Objetos de transferencia y validación de datos
│   │   │   ├── models/         # Entidades JPA (Producto, Usuario, Pedido, etc.)
│   │   │   ├── repositories/   # Interfaces de acceso a datos con Spring Data JPA
│   │   │   └── services/       # Lógica de negocio
│   │   └── resources/
│   │       ├── static/         # CSS, imágenes y recursos estáticos
│   │       ├── templates/      # Vistas HTML con Thymeleaf y fragmentos
│   │       └── application.properties
├── pom.xml                     # Dependencias y configuración de Maven
└── README.md
```

---

## Solución de problemas comunes

- **Error `Communications link failure` al iniciar:** El servicio de MySQL está apagado o el puerto `3306` no coincide. Verifica que WAMP/XAMPP tenga MySQL iniciado.
- **Error `Unknown database 'limabasics'`:** Asegúrate de haber ejecutado el comando `CREATE DATABASE limabasics;` antes de arrancar Spring Boot.
- **Puerto `8080` ocupado:** Si otro programa usa el puerto `8080`, agrega `server.port=8081` en `application.properties` y entra a `http://localhost:8081`.
