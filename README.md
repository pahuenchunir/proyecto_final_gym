# Gimnasio - Inscripciones

Un gimnasio de barrio que ofrece tres tipos de planes: musculación con máquinas, clases grupales y entrenamiento personalizado.

Aplicación de escritorio en **JavaFX + MySQL** para registrar las inscripciones de los clientes de un gimnasio, conocer su estado y calcular la mensualidad de cada plan.

Proyecto de la Evaluación Final Transversal de **DSY1102 Programación Orientada a Objetos** (Duoc UC), con la variante **R2** (límite de inscripciones por cliente) e **I1** (tema acorde al contexto). La ficha completa del caso está en [`docs/ficha_propuesta.md`](docs/ficha_propuesta.md).

## Tecnologías

- Java 21 (Temurin) y Maven (wrapper 3.10.0)
- JavaFX 21.0.13 (FXML + CSS)
- MySQL 8.4 con `mysql-connector-j` 9.7.0 (JDBC)

## Cómo ejecutarlo

1. Crear la base de datos con el script:

   ```
   mysql -u root -p < sql/script.sql
   ```

2. Revisar el usuario y la contraseña de MySQL en `DatabaseConnection.java` (por defecto `root` / `1234`).
3. Ejecutar desde la raíz del proyecto:

   ```
   mvnw.cmd clean javafx:run
   ```

   En IntelliJ: recargar Maven y ejecutar la clase `Main`.

## Funcionalidades

La ventana tiene una barra fija con dos secciones:

- **Inscripciones:** tabla con búsqueda y botones Agregar, Editar y Eliminar.
- **Clientes:** tabla con RUT, nombre, teléfono y cantidad de inscripciones de cada cliente, búsqueda por RUT o nombre y botones Crear inscripción (abre el formulario de inscripción con el cliente seleccionado), Agregar, Editar (el RUT no se modifica) y Eliminar. No se puede eliminar un cliente que tenga inscripciones.

Un formulario de cliente siempre vuelve a Clientes y uno de inscripción siempre vuelve a Inscripciones, sin importar desde dónde se abrió.

| Requisito | Cómo se cumple |
|---|---|
| RF1 Registrar | Formulario en una vista secundaria; el cliente se elige de la lista, se crea con el botón Nuevo cliente o se parte desde Clientes con Crear inscripción |
| RF2 Tabla | Código, tipo, cliente, detalle, meses, estado, mensualidad y horas con entrenador |
| RF3 Búsqueda | En tiempo real por código, RUT o nombre del cliente (`FilteredList`) |
| RF4 Editar | El formulario se abre con los datos cargados; el código y el tipo no se pueden editar |
| RF5 Eliminar | Pide confirmación antes de borrar |
| RF6 Campos por tipo | Al elegir el tipo, solo se habilitan sus datos propios |
| RF7 Estilos | `estilos.css` en ambas vistas |
| RF8 Persistencia | Todo se guarda en MySQL (sin archivos) |
| R2 | Máximo 3 inscripciones por cliente, validado en `InscripcionRepository` |
| I1 | Tema oscuro con acento naranjo, propio de un gimnasio |

## Arquitectura

```
Vista (FXML) -> Controller -> Repository -> DAO (interfaz) -> DAO MySQL -> DatabaseConnection -> MySQL
```

| Paquete | Contenido |
|---|---|
| `model` | `Inscripcion` (abstracta), `Musculacion`, `ClaseGrupal`, `Personalizado`, interfaz `ConEntrenador` y `Cliente` |
| `dao` | Interfaces `InscripcionDao` y `ClienteDao` y sus implementaciones MySQL con `PreparedStatement` |
| `database` | `DatabaseConnection`: único lugar con los parámetros de conexión |
| `repository` | `InscripcionRepository` y `ClienteRepository`: reglas del negocio (R2, código y RUT únicos) |
| `controller` | `PrincipalController` (barra de menú), `InscripcionesController`, `FormularioInscripcionController`, `ClientesController` y `FormularioClienteController` |
| `validacion` | `Validador`: campos obligatorios, rangos, formatos y listas cerradas |
| `exception` | `DataAccessException`, `ValidacionException` y `ReglaNegocioException` |

La base de datos usa una tabla por subtipo (`inscripcion` + `musculacion` / `clase_grupal` / `personalizado`). El modelo entidad-relación está en [`sql/MER.md`](sql/MER.md).
