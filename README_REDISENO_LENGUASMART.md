# LenguaSmart - rediseño de interfaz y flujo

Esta versión parte del proyecto LenguaSmart recibido en `LenguaSmart(3).zip`.

## Identidad visual
- Marrón claro: `#E8D8C7` / `#B99574`
- Celeste: `#8BCBEA` / `#398FB8`
- Plomo: `#687780`
- Fondo cálido: `#F7F4F0`
- Botón de eliminación: rojo `#E53935`

## Cambios principales
- Inicio renovado a pantalla completa, con saludo personalizado, acciones principales y navegación inferior funcional.
- Registro, selección de idioma, unidades, detalle, progreso y usuarios con una estructura de ancho completo, tarjetas y espacios consistentes.
- Se corrigió `item_unidad.xml`, que contenía identificadores correspondientes a usuarios y no a unidades.
- Las tarjetas de usuarios usan IDs coherentes con `UsuarioAdapter` y botones Material separados para editar y eliminar.
- El historial de progreso ahora muestra cada práctica en una tarjeta propia, con acciones individuales para editar y eliminar. La edición selecciona el registro desde la tarjeta; ya no requiere ingresar un ID manualmente.
- Desde el detalle de una unidad se puede abrir el registro de progreso con el nombre de la unidad ya completado.
- Se conservaron el paquete `com.example.lenguasmart`, las actividades, los datos de Room, sus entidades y repositorios.

## Aplicar sobre tu proyecto existente
1. Haz una copia de seguridad de tu carpeta actual `LenguaSmart`.
2. Extrae `LenguaSmart_archivos_para_reemplazar.zip` dentro de tu proyecto existente, aceptando combinar y reemplazar los archivos de `app/src/main`.
3. No reemplaces `local.properties`, `.git`, `.gradle` ni tu carpeta `build`.
4. Abre Android Studio y ejecuta **Sync Project with Gradle Files**.
5. Ejecuta **Build > Rebuild Project** y después Run.

También se entrega el proyecto fuente completo en `LenguaSmart_redisenado_completo.zip`, para revisarlo por separado si lo prefieres.

## Nota de verificación
Se comprobaron la sintaxis XML y las referencias a IDs, colores, strings y drawables entre los archivos Java/XML. No se pudo ejecutar `assembleDebug` en este entorno porque el wrapper necesita descargar Gradle 9.4.1 y no hay conexión al servidor de Gradle. Por tanto, la compilación final debe confirmarse en tu Android Studio.
