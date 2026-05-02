# 🌌 Nexus-7: Galactic Arsenal - Documentación Oficial

## 1. Descripción de la Temática
**Nexus-7: Galactic Arsenal** es una aplicación de gestión de inventario para una tienda de tecnología futurista (Cyber-Tech). Imagina que eres el dueño de una tienda en una estación espacial donde vendes periféricos de alto rendimiento: ratones con sensores de gravitación, teclados mecánicos de perfil bajo para comunicaciones cuánticas y monitores de ultra-resolución para navegación interestelar.

**Comparación cotidiana:** Es como el panel de control de una pequeña tienda de barrio o un Amazon simplificado, pero con una estética de "Blade Runner" y diseñado para que cualquier operador de la red pueda gestionar el stock de forma rápida y eficiente.

---

## 2. Estructura del JSON
El corazón de la aplicación es un archivo llamado `inventory.json`. Este archivo utiliza un formato de **Documento Único**, donde todos los registros se almacenan dentro de una lista (array) de objetos.

**Ejemplo de un registro:**
```json
{
  "id": "MS-001",
  "name": "DeathAdder V3 Pro",
  "category": "Ratones",
  "manufacturer": "Razer",
  "powerLevel": 15,
  "status": "Activo",
  "description": "Ratón ergonómico inalámbrico de alto rendimiento para eSports."
}
```
*   **Ventaja:** Es extremadamente ligero y fácil de leer tanto por humanos como por máquinas.
*   **Desventaja:** Al crecer mucho, la búsqueda lineal puede volverse lenta, pero para nuestro "Arsenal", es perfecto.

---

## 3. Modelo de Datos
La clase Java `AstroComponent` define la estructura de nuestros productos:

| Campo | Tipo | Descripción |
| :--- | :--- | :--- |
| `id` | String | Identificador único del producto (Ej: MS-001). |
| `name` | String | Nombre comercial del periférico. |
| `category` | String | Tipo de dispositivo (Ratones, Teclados, etc.). |
| `manufacturer` | String | Marca o fabricante (Razer, Logitech, etc.). |
| `powerLevel` | int | En nuestra interfaz se visualiza como "Stock" disponible. |
| `status` | String | Estado operativo (Activo, Mantenimiento, etc.). |
| `description` | String | Detalles técnicos adicionales. |

---

## 4. JSON vs XML vs Bases de Datos Relacionales

### Comparación con XML
Si utilizáramos XML, el mismo registro se vería así:
```xml
<componente>
  <id>MS-001</id>
  <nombre>DeathAdder V3 Pro</nombre>
  <categoria>Ratones</categoria>
  <marca>Razer</marca>
  <stock>15</stock>
  <estado>Activo</estado>
  <descripcion>Ratón ergonómico inalámbrico de alto rendimiento.</descripcion>
</componente>
```
**Diferencia clave:** XML es más "verboso" (repite las etiquetas de apertura y cierre), lo que lo hace más pesado. JSON es más directo y se integra de forma nativa con JavaScript y lenguajes modernos.

### Relación con Bases de Datos Relacionales
En una base de datos relacional (como MySQL o PostgreSQL), esta información se organizaría en **Tablas**:

*   **Tabla `Productos`**: Donde cada fila es un **Registro** y cada columna un **Campo**.
*   **Relaciones**: Podríamos tener una tabla separada para `Categorías` o `Marcas` y relacionarlas mediante IDs (Foreign Keys).
*   **JSON vs SQL**: Mientras que en SQL todo debe estar rígidamente estructurado en tablas fijas, en JSON (NoSQL) podemos añadir campos nuevos a un solo objeto sin afectar a los demás, lo que nos da "flexibilidad galáctica".

---


## 5. Capturas de Funcionamiento

### Carga Inicial y GUI
Al iniciar la aplicación, se lee el archivo `inventory.json` y se vuelcan los datos en la tabla principal con un tema oscuro "Cyberpunk".

<img width="1124" height="725" alt="Captura de pantalla 2026-05-02 a las 22 55 37" src="https://github.com/user-attachments/assets/c5ef7354-615c-44e8-9c3e-72b795b71c47" />

### Inserción de Documentos
El usuario rellena el formulario lateral y pulsa "Añadir". El sistema valida que el ID sea único y actualiza el JSON instantáneamente.

<img width="2272" height="1466" alt="image" src="https://github.com/user-attachments/assets/e25e6a43-c5ef-4b7a-93a8-0cb7879d7b66" />

### Búsqueda de Información
El filtro superior permite encontrar periféricos por nombre, marca o categoría en tiempo real.

<img width="1155" height="713" alt="Captura de pantalla 2026-05-02 a las 22 59 54" src="https://github.com/user-attachments/assets/b725b098-e336-4497-a441-0d80ffa2e443" />

### Modificación y Eliminación de Documentos
Para eliminar un registro, el usuario lo selecciona en la tabla y pulsa "Eliminar". El sistema solicita una confirmación para evitar borrados accidentales.

<img width="1121" height="714" alt="Captura de pantalla 2026-05-02 a las 23 00 53" src="https://github.com/user-attachments/assets/f51e0889-3d8b-4d9a-9cdd-f629c4b837bd" />

<img width="1116" height="710" alt="Captura de pantalla 2026-05-02 a las 23 01 55" src="https://github.com/user-attachments/assets/2f6648ad-00b8-4cb9-8bff-836bfa6fa7d3" />

---

## 6. Manual de Usuario
1.  **Ver datos**: Nada más abrir la app, verás el inventario actual.
2.  **Añadir**: Rellena los campos de la derecha y pulsa "Añadir". No olvides poner un ID único.
3.  **Modificar**: Haz clic en una fila de la tabla, cambia los datos que necesites (el ID se bloquea por seguridad) y pulsa "Modificar".
4.  **Eliminar**: Selecciona un producto y pulsa "Eliminar". Se te pedirá confirmación.
5.  **Buscar**: Escribe en el cuadro "Filtrar" y pulsa "Buscar" para filtrar la tabla.
6.  **Importar**: Si tienes otro archivo JSON de inventario, usa el botón "Importar JSON" para fusionar los datos.

---

## 7. Manual de Instalación
1.  **Requisitos**: Tener instalado Java (JDK 17 o superior) y Maven.
2.  **Descarga**: Clona el repositorio desde GitHub.
3.  **Compilación**: Ejecuta `mvn clean install` en la raíz del proyecto.
4.  **Ejecución**: Ejecuta el archivo JAR generado o usa `mvn exec:java -Dexec.mainClass="com.nexus7.gui.NexusDashboard"`.

---

## 8. Conclusión Personal
Este proyecto me ha permitido entender que programar no es solo escribir código, sino organizar la información de forma que sea útil.

**Aprendizaje:** He aprendido a manejar la persistencia de datos sin necesidad de un servidor de base de datos complejo, usando simplemente archivos JSON y la librería Gson de Google. Es como llevar toda la contabilidad de una tienda en un cuaderno (el JSON) pero con un asistente (Java) que escribe y lee por ti a velocidad luz.

**Influencia de la IA:** La IA me ha ayudado a mejorar y estructurar esta documentación. Su apoyo fue clave para redactar y ordenar el contenido de forma más clara.

**Relación JSON/XML/DB:** Al final, todo se reduce a cómo guardamos "Cosas". El XML es el abuelo ordenado y estricto, el JSON es el nieto moderno y rápido, y las Bases de Datos Relacionales son el archivador gigante de una oficina. Dependiendo de si vas a enviar un mensaje rápido (JSON) o guardar millones de registros de clientes (SQL), elegirás uno u otro.

---

## 9. Bibliografía
*   **Recursos JSON**: [JSON.org](https://www.json.org/json-en.html) - Documentación oficial.
*   **Librerías**: [Google Gson](https://github.com/google/gson) para el parseo de datos.
*   **UI**: [FlatLaf](https://www.formdev.com/flatlaf/) para el diseño moderno de Swing.
*   **Markdown**: Guía de GitHub Flavored Markdown.
