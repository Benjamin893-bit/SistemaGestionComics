# Sistema de Gestión de Inventario de Cómics

Aplicación de escritorio desarrollada en Java con interfaz gráfica JavaFX y persistencia de datos en MySQL (XAMPP) para la gestión integral (CRUD) del catálogo e inventario de una tienda de cómics y novelas gráficas.

## Integrantes del Equipo
* [Benjamín Quinteros] - Desarrollo Backend, Arquitectura DAO/Servicio, Base de Datos y Diseño UI.

## Tecnologías y Arquitectura
* **Lenguaje:** Java 27
* **Interfaz Gráfica:** JavaFX 23.0.1 + Scene Builder (FXML)
* **Base de Datos:** MySQL / MariaDB (XAMPP)
* **Gestor de Dependencias:** Apache Maven (`mysql-connector-j 8.4.0`)
* **Control de Versiones:** Git y GitHub

### Estructura de Paquetes
* `org.example.config`: Gestión de conexión única a la base de datos (`ConexionDB`).
* `org.example.modelo`: Clases del dominio aplicando encapsulamiento, herencia y polimorfismo (`Editorial`, `Publicacion`, `ComicGrapa` y `NovelaGrafica`).
* `org.example.dao`: Acceso a datos mediante consultas preparadas (`PreparedStatement`) e `INNER JOIN`.
* `org.example.servicio`: Validación de reglas de negocio (`InventarioService`).
* `org.example.controller`: Controladores de la interfaz gráfica (`InventarioController`).

## Configuración de la Base de Datos (XAMPP)
El modelo relacional está normalizado hasta Tercera Forma Normal (3FN) con las tablas `editorial` y `publicacion` vinculadas mediante clave foránea.

1. Iniciar los servicios **Apache** y **MySQL** en el panel de control de **XAMPP**.
2. Abrir **phpMyAdmin** en el navegador (`http://localhost/phpmyadmin`).
3. Crear una base de datos llamada `inventario_comics`.
4. Seleccionar la base de datos `inventario_comics`, ir a la pestaña **Importar**, elegir el archivo `database/inventario_comics.sql` incluido en este repositorio y ejecutar la importación.

*(En la carpeta `database/` se incluye también el diagrama Entidad-Relación del sistema).*

## Ejecución del Proyecto en IntelliJ IDEA
1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/Benjamin893-bit/SistemaGestionComics]
   ```
2. Abrir la carpeta del proyecto en **IntelliJ IDEA**.
3. Esperar a que **Maven** descargue las dependencias configuradas en `pom.xml`.
4. Verificar que **MySQL** esté activo en XAMPP.
5. Ejecutar el método `main` ubicado en `src/main/java/org/example/Main.java`.

## Funcionalidades
* **Registro:** Creación de cómics en formato Grapa o Novela Gráfica asociados a una editorial.
* **Consulta:** Visualización en tabla (`TableView`) combinando datos de publicaciones y editoriales.
* **Actualización:** Edición de registros seleccionados desde la tabla.
* **Eliminación:** Borrado de registros seleccionados con validación previa.
