# Ejercicios - Semana 1 (Path)

### Ejercicio 1: Ficha de una ubicación
Escribe un programa que tome la ubicación completa de un archivo que esté dentro de varias carpetas en tu computadora y muestre en consola, de forma ordenada:
- La dirección tal cual fue guardada.
- Solo el nombre del archivo final.
- La carpeta que lo contiene directamente.
- La unidad o raíz principal.
- Cuántas partes o niveles componen esa dirección.
- Un tramo intermedio que excluya la primera y la última parte.

### Ejercicio 2: Tres formas de escribir un destino
Crea un programa que trabaje con tres direcciones distintas:
1. Una dirección corta que solo indique una carpeta y un archivo, sin unidad ni barra al inicio.
2. Una dirección que empiece con el separador de carpetas, pero sin indicar la letra de la unidad.
3. Una dirección completa desde la unidad hasta un archivo.

Para cada una, muestra cómo queda al convertirla en una dirección completa y qué resultado obtienes al consultar su raíz y su carpeta contenedora. Luego anota en un comentario qué diferencia observaste entre las tres.

### Ejercicio 3: Programa a prueba de rutas cortas
Imagina que el usuario te entrega una dirección que puede ser muy larga, de solo dos niveles (carpeta y archivo) o incluso solo el nombre de un archivo suelto. Haz un programa que intente mostrar el segundo nivel, los primeros dos niveles juntos y la carpeta contenedora, pero **sin que el programa se cierre con un error** si la dirección no tiene suficientes partes. En esos casos, muestra un aviso claro en consola.
