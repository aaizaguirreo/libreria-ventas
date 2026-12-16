# Sistema de ventas para una librería
Proyecto grupal desarrollado para el curso de **Lenguaje de Programación I** en Cibertec. 
Aplicación web con Java (servlet 4.0, JSP/JSTL, JDBC, patrones DAO y Factory) y base de datos MySQL.

## Integrantes

| Integrante | Rol |
|---|---|
| I1 - Raúl Aarón Izaguirre Olortegui | Coordinación y plataforma |
| I2 - Castro Albarrán, Diego Alonso | Catálogo |
| I3 - Gose Quispe, Zadith Benjamin | Clientes y acceso |
| I4 - Salvatierra Auquipuma, Omar Sebastián | Transacción de venta |
| I5 - Sembrera Rojas Gianpiero | Datos y reportes |

## Funcionalidades
- **Acceso y seguridad:** Inicio y cierre de sesión, manejo de sesiones y filtro de autenticación por rol (ADMIN / VENDEDOR).
- **Mantenimientos:** Categorías, libros y clientes (listar, registrar, editar y eliminar lógico), con validaciones en servidor (y validación en cliente en el formulario de clientes).
- **Consultas:**
  - Catálogo de libros con filtros (texto, categoría y solo con stock) mediante AJAX.
  - Ventas por cliente, con visualización del detalle de venta por AJAX.
- **Venta:** Registro de venta con carrito en sesión, búsqueda de cliente/libro, control de stock y transacción JDBC (`commit`/`rollback`) al registrar.
- **Reportes (ADMIN):** Ventas por rango de fechas y libros más vendidos (procedimientos almacenados, consulta con `CallableStatement`).
- **Componentes web:** Custom Tag `<lib:moneda>` para formatear montos, listener de conexión a BD al iniciar la aplicación y listener/contador de sesiones activas (visible para ADMIN).

## Tecnologías
- Java 17 LTS (compatible con JDK 17 o 21; el proyecto compila con `--release 17`)
- Eclipse IDE for Enterprise Java and Web Developers
- Apache Tomcat v9.0 (Servlet 4.0), registrado en Eclipse con el nombre exacto `Apache Tomcat v9.0`.
- MySQL 8
- MySQL Connector/J 9.1.0 (`src/main/webapp/WEB-INF/lib/mysql-connector-j-9.1.0.jar`).
- Bootstrap 5

## Base de datos
- Base de datos: `libreria_db`.
- Usuario de conexión:
  - Usuario: `libreria`
  - Contraseña: `libreria123`
- Scripts (ejecutar en este orden):
  - `sql/01_esquema.sql`: crea la base de datos, el usuario y las tablas.
  - `sql/02_datos.sql`: carga roles, usuarios, categorías, libros y datos de prueba.
  - `sql/03_procedimientos.sql` — crea procedimientos almacenados de reportes.
- Credenciales de prueba:
  - "admin", "admin123"
  - "vendedor", "vendedor123"

## Cómo ejecutar el proyecto
1. Clonar el repositorio.
2. En MySQL Workbench, ejecutar en este orden los scripts de la carpeta `sql/`: `01_esquema.sql`, `02_datos.sql` y `03_procedimientos.sql`.
3. En Eclipse: File → Import → Existing Projects into Workspace.
4. Verificar la configuración del proyecto: Java Compiler 17 y Project Facets → Java 17 / Dynamic Web Module 4.0. Funciona con JDK 17 o 21.
5. Registrar Tomcat con el nombre exacto `Apache Tomcat v9.0` y ejecutar Run on Server.
6. Abrir `http://localhost:8080/libreria-ventas/login`.
