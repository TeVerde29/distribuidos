package com.mycompany.ejercicios;

import java.nio.file.Path;
import java.nio.file.Paths;

/*
Ejercicio 2: Tres formas de escribir un destino

Crea un programa que trabaje con tres direcciones distintas:

1. Una dirección corta que solo indique una carpeta y un archivo, sin unidad ni barra al inicio.
2. Una dirección que empiece con el separador de carpetas, pero sin indicar la letra de la unidad.
3. Una dirección completa desde la unidad hasta un archivo.

Para cada una, muestra cómo queda al convertirla en una dirección completa
y qué resultado obtienes al consultar su raíz y su carpeta contenedora.
Luego anota en un comentario qué diferencia observaste entre las tres.
*/

public class Ejercicio2 {

    public static Path crearPath(String cadena){
        Path ruta = Paths.get(cadena);
        return ruta;
    }
    
    public static void main(String[] args) {
        
        
    }
    
}
