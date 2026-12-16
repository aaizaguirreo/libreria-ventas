# Tarjetas BUG para el Tablero («Por hacer») — Autor: I4

---

### Tarjeta 1
**Título:** `BUG: Permitir registrar venta con carrito vacío o total en cero`
- **Etiqueta:** `I4` (`omar_salvatierra07`)
- **Módulo:** Registrar Venta (`/venta`)
- **Pasos para reproducirlo:**
  1. Iniciar sesión con rol `VENDEDOR` o `ADMIN`.
  2. Ir a **Registrar Venta** (`/venta`).
  3. Seleccionar un cliente válido sin agregar ningún libro al carrito.
  4. Hacer clic en **Guardar Venta**.
- **Lo esperado:** El sistema debe validar que exista al menos un libro en el carrito antes de iniciar la transacción JDBC y mostrar un mensaje de advertencia (`mensaje`).
- **Lo obtenido:** Se inserta un registro en la tabla `venta` con `total = 0.00` y cero filas en `detalle_venta`.
- **Evidencia:** Adjuntar captura de la tabla `venta` mostrando el registro sin detalle.

---

### Tarjeta 2
**Título:** `BUG: Error HTTP 500 no controlado al intentar vender más unidades que el stock disponible`
- **Etiqueta:** `I4` (`omar_salvatierra07`)
- **Módulo:** Registrar Venta (`/venta`)
- **Pasos para reproducirlo:**
  1. Iniciar sesión como `ADMIN`.
  2. Seleccionar un libro con `stock = 2` en el buscador AJAX de `/venta`.
  3. Ingresar cantidad `5` y hacer clic en **Guardar Venta**.
- **Lo esperado:** Validar el stock en el carrito y capturar la excepción SQL haciendo `conn.rollback()` para mostrar una alerta amigable («Stock insuficiente para el libro seleccionado»).
- **Lo obtenido:** Se dispara `SQLIntegrityConstraintViolationException` por `CHECK (stock >= 0)` y el navegador muestra la pantalla de error HTTP 500 de Tomcat.
- **Evidencia:** Adjuntar captura de pantalla del error HTTP 500 en `/venta`.

---

### Tarjeta 3
**Título:** `BUG: Doble clic en Guardar Venta duplica la venta y descuenta el stock dos veces`
- **Etiqueta:** `I4` (`omar_salvatierra07`)
- **Módulo:** Registrar Venta (`/venta`)
- **Pasos para reproducirlo:**
  1. Iniciar sesión como `VENDEDOR`.
  2. Seleccionar un cliente y agregar 1 libro al carrito en `/venta`.
  3. Hacer doble clic rápido sobre el botón **Guardar Venta**.
- **Lo esperado:** El botón debe deshabilitarse mediante JavaScript en el evento `submit` para evitar envíos duplicados de la transacción.
- **Lo obtenido:** Se procesan dos peticiones `POST` consecutivas creando dos ventas idénticas y descontando el doble de unidades del stock.
- **Evidencia:** Adjuntar captura de las dos ventas consecutivas con la misma hora en el listado.
