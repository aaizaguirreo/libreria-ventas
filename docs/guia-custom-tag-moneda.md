# Guía de Módulo: Custom Tag `<lib:moneda>`

## Descripción
La etiqueta personalizada `<lib:moneda>` formatea montos numéricos (`BigDecimal`, `double`, `int` o `String`) con dos decimales y un prefijo monetario configurable.

## Archivos involucrados
- `com.libreria.tags.MonedaTag`: Clase manejadora que extiende `SimpleTagSupport`.
- `WEB-INF/tags/libreria.tld`: Descriptor TLD con URI `http://libreria.com/tags` y prefijo `lib`.

## Uso en páginas JSP
1. Declarar la librería al inicio del archivo `.jsp`:
```jsp
<%@ taglib uri="http://libreria.com/tags" prefix="lib" %>
```

2. Invocar la etiqueta con su atributo obligatorio `valor` (por defecto usa `S/`):
```jsp
<lib:moneda valor="${libro.precio}" />
<!-- Salida: S/ 25.90 -->
```

3. Invocar la etiqueta con el atributo opcional `simbolo`:
```jsp
<lib:moneda valor="${venta.total}" simbolo="$" />
<!-- Salida: $ 120.50 -->
```
