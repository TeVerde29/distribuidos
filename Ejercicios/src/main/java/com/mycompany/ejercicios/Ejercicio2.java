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
*/

public class Ejercicio2 {

    public static Path crearPath(String cadena){
        return Paths.get(cadena);
    }   
    
    public static void main(String[] args) {
        Path ruta1 = crearPath("Diciembre\\Informe de Actividades 3 PGRF.docx");
        System.out.println("------------------------------ RUTA 1 ------------------------------");
        System.out.println("Ruta: " + ruta1.toAbsolutePath());
        System.out.println("Raiz: " + ruta1.getRoot());
        System.out.println("Carpeta: " + ruta1.getParent());
        Path ruta2 = crearPath("\\Diciembre\\Informe de Actividades 3 PGRF.docx");
        System.out.println("------------------------------ RUTA 2 ------------------------------");
        System.out.println("Ruta: " + ruta2.toAbsolutePath());
        System.out.println("Raiz: " + ruta2.getRoot());
        System.out.println("Carpeta: " + ruta2.getParent());
        Path ruta3 = crearPath("C:\\Users\\hikih\\Documents\\Repositorios\\ricra-oti-ppp2\\Diciembre\\Informe de Actividades 3 PGRF.docx");
        System.out.println("------------------------------ RUTA 3 ------------------------------");
        System.out.println("Ruta: " + ruta3.toAbsolutePath());
        System.out.println("Raiz: " + ruta3.getRoot());
        System.out.println("Carpeta: " + ruta3.getParent());
    }
    
}
