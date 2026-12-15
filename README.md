AQUI AGREGUE EL CAMBIO DE LAS CREDENCIALES DE BASE DE DATOS

# SuperMax Chord — Sistema de Gestión de Instrumentos Musicales

Aplicación de escritorio desarrollada en **Java 21 / JavaFX** bajo el patrón arquitectónico **MVC + Repository + DAO**, conectada a **Oracle Database**. Permite administrar el inventario de una tienda de instrumentos musicales, gestionando atributos comunes y específicos según cada categoría de producto.

---

## 1. Contexto de Negocio y Funcionalidades

**SuperMax Chord** resuelve el control de inventario y catalogación de instrumentos musicales nuevos y usados, clasificando automáticamente piezas históricas (*reliquias* fabricadas antes de 1950) y validando las reglas de negocio de cada familia de instrumentos:

- **Jerarquía de Modelos (POO / Herencia):**
    - `Instrumento` (clase abstracta base): `id`, `usado`, `descripcion`, `anioFabricacion`, `precio`.
    - `Guitarra`: `tipoGuitarra` (*Eléctrica, Acústica, Electro Acústica*), `cuerdasDobles`.
    - `Bajo`: `tipoBajo` (*Fretless, Tradicional, UBass*), `esActivo`.
    - `Teclado`: `tipoTeclado` (*Piano Digital, Sintetizador, Controlador MIDI, Arranger*), `tieneSensibilidad`, `cantidadTeclas` (25–88), `pesoKg` (0.1–150 kg).
- **Operaciones CRUD completas:** Crear, listar, actualizar, eliminar y buscar registros por ID directamente contra Oracle DB.
- **Validaciones dobles con retroalimentación visual:** Validación de reglas de negocio tanto en los *setters* del modelo como en el controlador JavaFX, resaltando en rojo los campos con error y mostrando mensajes descriptivos en pantalla.
- **Consulta de detalle por ID seleccionado:** Al seleccionar un registro en la tabla (`TableView`), permite consultar su ficha completa directamente desde Oracle DB mediante un cuadro de diálogo (`Alert`).
- **Filtro dinámico en tiempo real (Mejora adicional):** Búsqueda instantánea sobre la tabla por descripción, categoría o año de fabricación usando `FilteredList` y `SortedList` de JavaFX, con contador dinámico de registros.

---

## 2. Requisitos Previos

- **Java Development Kit (JDK):** Versión 21 (compatible con JavaFX 21.0.6).
- **Apache Maven:** Versión 3.8+ para la gestión de dependencias (JavaFX y driver `ojdbc17`).
- **Oracle Database XE:** Versión 18c o 21c instalada y ejecutándose en `localhost:1521` con el servicio `xepdb1`.

---

## 3. Configuración de la Base de Datos (Oracle DB)

Antes de ejecutar la aplicación por primera vez en un equipo nuevo, se debe crear el usuario de base de datos configurado en `ConexionDB.java` que se encuentra en `src/main/java/com/araya/reyes/supermaxchord/database`.

1. Abrir una terminal (**CMD** o **PowerShell**) y conectarse como administrador local a Oracle:
   ```bash
   sqlplus / as sysdba# SuperMax Chord — Sistema de Gestión de Instrumentos Musicales

Aplicación de escritorio desarrollada en **Java 21 / JavaFX** bajo el patrón arquitectónico **MVC + Repository + DAO**, conectada a **Oracle Database**. Permite administrar el inventario de una tienda de instrumentos musicales, gestionando atributos comunes y específicos según cada categoría de producto.

---

## 1. Contexto de Negocio y Funcionalidades

**SuperMax Chord** resuelve el control de inventario y catalogación de instrumentos musicales nuevos y usados, clasificando automáticamente piezas históricas (*reliquias* fabricadas antes de 1950) y validando las reglas de negocio de cada familia de instrumentos:

- **Jerarquía de Modelos (POO / Herencia):**
    - `Instrumento` (clase abstracta base): `id`, `usado`, `descripcion`, `anioFabricacion`, `precio`.
    - `Guitarra`: `tipoGuitarra` (*Eléctrica, Acústica, Electro Acústica*), `cuerdasDobles`.
    - `Bajo`: `tipoBajo` (*Fretless, Tradicional, UBass*), `esActivo`.
    - `Teclado`: `tipoTeclado` (*Piano Digital, Sintetizador, Controlador MIDI, Arranger*), `tieneSensibilidad`, `cantidadTeclas` (25–88), `pesoKg` (0.1–150 kg).
- **Operaciones CRUD completas:** Crear, listar, actualizar, eliminar y buscar registros por ID directamente contra Oracle DB.
- **Validaciones dobles con retroalimentación visual:** Validación de reglas de negocio tanto en los *setters* del modelo como en el controlador JavaFX, resaltando en rojo los campos con error y mostrando mensajes descriptivos en pantalla.
- **Consulta de detalle por ID seleccionado:** Al seleccionar un registro en la tabla (`TableView`), permite consultar su ficha completa directamente desde Oracle DB mediante un cuadro de diálogo (`Alert`).
- **Filtro dinámico en tiempo real (Mejora adicional):** Búsqueda instantánea sobre la tabla por descripción, categoría o año de fabricación usando `FilteredList` y `SortedList` de JavaFX, con contador dinámico de registros.

---

## 2. Requisitos Previos

- **Java Development Kit (JDK):** Versión 21 (compatible con JavaFX 21.0.6).
- **Apache Maven:** Versión 3.8+ para la gestión de dependencias (JavaFX y driver `ojdbc17`).
- **Oracle Database XE:** Versión 18c o 21c instalada y ejecutándose en `localhost:1521` con el servicio `xepdb1`.

---

## 3. Configuración de la Base de Datos (Oracle DB)

Antes de ejecutar la aplicación por primera vez en un equipo nuevo, se debe crear el usuario de base de datos configurado en `ConexionDB.java` que se encuentra en `src/main/java/com/araya/reyes/supermaxchord/database`.

1. Abrir una terminal (**CMD** o **PowerShell**) y conectarse como administrador local a Oracle:
   ```bash
   sqlplus / as sysdba
