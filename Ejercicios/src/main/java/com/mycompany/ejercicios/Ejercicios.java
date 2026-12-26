package com.mycompany.ejercicios;

import java.nio.file.Path;
import java.nio.file.Paths;

/*
Ejercicio 1: Ficha de una ubicación

Escribe un programa que tome la ubicación completa de un archivo que esté dentro
de varias carpetas en tu computadora y muestre en consola, de forma ordenada:

 - La dirección tal cual fue guardada.
 - Solo el nombre del archivo final.
 - La carpeta que lo contiene directamente.
 - La unidad o raíz principal.
 - Cuántas partes o niveles componen esa dirección.
 - Un tramo intermedio que excluya la primera y la última parte.
*/

public class Ejercicios {

    public static Path crearPath(String cadena){
        Path ruta = Paths.get(cadena);
        return ruta;
    }
    
    public static void mostrarInformacion(Path ruta){
        System.out.println("Dirección:   " + ruta.toString());
        System.out.println("Archivo:    " + ruta.getFileName());
        System.out.println("Carpeta:    " + ruta.getParent());
        System.out.println("Unidad:     " + ruta.getRoot());
        System.out.println("Segmentos:  " + ruta.getNameCount());
        int n = ruta.getNameCount();
        System.out.println("Tramo Intermedio: " + ruta.subpath(1, n-1));
    }
    
    public static void main(String[] args) {
        Path ruta = crearPath("C:\\Users\\falabella\\OneDrive\\Documentos\\Repositorios\\ricra-skills\\skills\\auditoria-codigo\\README.md");
        mostrarInformacion(ruta);
    }
}
