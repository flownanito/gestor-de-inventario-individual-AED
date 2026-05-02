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
