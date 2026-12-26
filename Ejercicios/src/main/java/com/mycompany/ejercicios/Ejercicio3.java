package com.mycompany.ejercicios;

import java.nio.file.Path;
import java.nio.file.Paths;

/*
Ejercicio 3: Programa a prueba de rutas cortas

Imagina que el usuario te entrega una dirección que puede ser muy larga, de solo
dos niveles (carpeta y archivo) o incluso solo el nombre de un archivo suelto.
Haz un programa que intente mostrar el segundo nivel, los primeros dos niveles juntos
y la carpeta contenedora, pero sin que el programa se cierre con un error si la
dirección no tiene suficientes partes. En esos casos, muestra un aviso claro en consola.

*/

public class Ejercicio3 {

    public static Path crearPath(String cadena){
        return Paths.get(cadena);
    }

    public static void mostrarInformacion(Path ruta){
        if(ruta.getNameCount()>=2){
            System.out.println("Segundo nivel: " + ruta.getName(1));
            System.out.println("Primeros dos niveles: " + ruta.subpath(0, 2));
        }else{
            System.out.println("No tiene niveles suficientes");
        }
        if(ruta.getParent()!=null){
            System.out.println("Carpeta contenedora: " + ruta.getParent());
        }else{
            System.out.println("No tiene carpeta contenedora");
        }
    }
    
    public static void main(String[] args) {
        Path ruta1 = crearPath("C:\\Users\\hikih\\Documents\\Repositorios\\ricra-oti-ppp2\\contexto.md");
        Path ruta2 = crearPath("ricra-oti-ppp2\\contexto.md");
        Path ruta3 = crearPath("contexto.md");
        System.out.println("---------- RUTA 1 ----------");
        mostrarInformacion(ruta1);
        System.out.println("---------- RUTA 2 ----------");
        mostrarInformacion(ruta2);
        System.out.println("---------- RUTA 3 ----------");
        mostrarInformacion(ruta3);
    }
    
}
