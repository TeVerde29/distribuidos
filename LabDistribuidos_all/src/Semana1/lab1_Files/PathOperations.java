package Semana1.lab1_Files;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Demuestra cómo crear, descomponer y resolver rutas de archivos usando la API java.nio.file.
 * Nota: Path solo manipula la estructura de la ruta en memoria; no crea ni verifica si existe en disco.
 */
public class PathOperations {
    
    public static Path crearPath(String cadena){
        Path ruta = Paths.get(cadena); // Path es una representación en memoria de la dirección de un archivo o carpeta
        return ruta;
    }

    public static void extraerInformacionPath(Path ruta){
        System.out.println("========================================");
        System.out.println("Cadena: \t"+ruta.toString());
        System.out.println("Archivo: \t"+ruta.getFileName());         // Último segmento (archivo o carpeta final)
        System.out.println("Nombre(1): \t"+ruta.getName(1));          // Primer segmento (índice 0, excluye la raíz)
        System.out.println("Nro Nombres: \t"+ruta.getNameCount());    // Total de segmentos entre separadores
        System.out.println("Subruta (0,3): \t"+ruta.subpath(0, 3));   // Rango semiabierto [0, 2): incluye 0 y 1, excluye 2
        System.out.println("Ruta Padre: \t"+ruta.getParent());        // Carpeta contenedora (null si no tiene)
        System.out.println("Ruta Raiz: \t"+ruta.getRoot());           // Raíz (ej. C:\ o /); devuelve null si es relativa
        System.out.println("========================================");
    }
    
    // Toma una ruta (relativa o sin unidad) y la completa hasta su ruta absoluta real
    public static void obtenerAbsolutePath(String cadena){
        Path path = Paths.get(cadena);
        Path absPath = path.toAbsolutePath(); // Antepone el directorio de trabajo actual si la ruta no es absoluta
        System.out.println("Absolute Path is: "+absPath);
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        // 1. Ejemplo alternativo con ruta absoluta de Windows (desactivar/activar para comparar getRoot())
        Path rutaActual = crearPath("C:\\Users\\hikih\\OneDrive\\10mo - CICLO\\SISTEMAS DISTRIBUIDOS\\LabDistribuidos_all\\src\\Semana1\\lab1_Files\\texto.txt");

        // 1. Crea una ruta relativa con 2 segmentos: "Semana1.lab1_Files" y "texto.txt"
//        Path rutaActual = crearPath("Semana1.lab1_Files/texto.txt");

        // 2. Muestra todas las partes que componen esa ruta
        extraerInformacionPath(rutaActual);  

        // 3. Resuelve rutas absolutas: primero con una ruta que parte de la raíz y luego con la relativa
        obtenerAbsolutePath("\\Repositorios\\CNN"); //  \\ = / en java, solo agrega la ruta raiz
        obtenerAbsolutePath("Repositorios\\CNN");   // Trae toda la ruta desde la raiz hasta donde está compilado + la ruta agregada
        obtenerAbsolutePath(rutaActual.toString());         // muestra toda la ruta
    }    
}
