# Matriz de Pruebas Cruzadas (CO-01) — Módulo Registrar Venta (`/venta`)

- **Tester / Responsable:** I3 (`gianpierosembrera`)
- **Autor del módulo probado:** I4 (`omar_salvatierra07`)
- **Rama probada:** `main` (tras reinicio de `01_esquema.sql`, `02_datos.sql`, `03_procedimientos.sql`)

| ID Caso | Caso de Prueba | Rol | Resultado Esperado | Resultado Obtenido | Estado |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **CP-01** | Acceso a `/venta` según matriz de permisos | `ADMIN` / `VENDEDOR` | Ambos roles pueden ingresar y registrar ventas. | Ambos roles acceden correctamente al formulario de venta. | **OK** |
| **CP-02** | Venta exitosa con múltiples libros y descuento de stock | `VENDEDOR` | Se inserta cabecera en `venta`, ítems en `detalle_venta` y se descuenta `stock` en transacción JDBC. | Registro correcto; el total coincide con la suma de subtotales y el stock se actualiza. | **OK** |
| **CP-03** | Registro de venta sin cliente o con carrito vacío | `VENDEDOR` | El sistema rechaza el guardado y muestra mensaje de validación. | Permite enviar el formulario sin ítems en el carrito, generando venta con total `0.00`. | **BUG-01** |
| **CP-04** | Intento de vender cantidad mayor al stock disponible | `ADMIN` | Bloquea la operación o revierte transacción (`ROLLBACK`) sin dejar `stock < 0`. | La restricción `CHECK (stock >= 0)` detiene el SQL, pero muestra traza de error HTTP 500 en lugar de alerta amigable. | **BUG-02** |
| **CP-05** | Agregar el mismo libro dos veces al carrito (datos repetidos) | `VENDEDOR` | Acumula la cantidad en la misma fila validando stock total. | Duplica la fila del libro en el carrito en vez de sumar cantidades. | **BUG-03** |
| **CP-06** | Búsqueda AJAX de libros con tildes, `ñ` y apóstrofes (`O'Reilly`, `Niño`) | `ADMIN` | Devuelve coincidencias sin error SQL ni problemas de codificación UTF-8. | Búsqueda funciona correctamente con `PreparedStatement` y `utf8mb4`. | **OK** |
| **CP-07** | Doble clic rápido en el botón «Guardar Venta» | `VENDEDOR` | Deshabilita el botón tras el primer clic para evitar ventas duplicadas. | Se registran dos ventas idénticas y se descuenta el stock dos veces. | **BUG-04** |
| **CP-08** | Acceso directo a `/venta` sin sesión iniciada | Anónimo | Redirige a `/login`. | El filtro de seguridad redirige correctamente a `/login`. | **OK** |
| **CP-09** | Presionar botón «Atrás» del navegador tras cerrar sesión (`/logout`) | `VENDEDOR` | No debe permitir operar ni mostrar caché sensible; redirige a `/login`. | Muestra la vista cacheada y al intentar registrar redirige a `/login`. | **OK** |
| **CP-10** | Búsqueda de cliente o libro sin resultados (listados sin datos) | `ADMIN` | Muestra mensaje informativo «No se encontraron resultados». | Muestra mensaje limpio sin romper el carrito. | **OK** |
