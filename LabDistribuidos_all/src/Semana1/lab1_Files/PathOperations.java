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
        System.out.println("Cadena: \t"+ruta.toString());             // Representación en cadena de la ruta completa guardada en Path
        System.out.println("Archivo: \t"+ruta.getFileName());         // Último segmento (archivo o carpeta final)
        System.out.println("Nombre(1): \t"+ruta.getName(1));          // enésimo segmento (índice n, excluye la raíz; el índice 0 es el primero)
        System.out.println("Nro Nombres: \t"+ruta.getNameCount());    // Total de segmentos entre separadores
        System.out.println("Subruta (0,2): \t"+ruta.subpath(0, 2));   // Rango semiabierto [0, 2): incluye 0 y 1; excluye 2
        System.out.println("Ruta Padre: \t"+ruta.getParent());        // Carpeta contenedora (null si no tiene)
        System.out.println("Ruta Raiz: \t"+ruta.getRoot());           // Raíz (ej. C:\ o /); devuelve null si es relativa
        System.out.println("========================================");
    }
    
    // Toma una ruta (relativa o sin unidad) y la convierte a ruta absoluta (sin resolver "."/".." ni verificar en disco)
    public static void obtenerAbsolutePath(String cadena){
        Path path = Paths.get(cadena);
        Path absPath = path.toAbsolutePath(); // Antepone el directorio de trabajo actual (user.dir) o la unidad si falta
        System.out.println("Absolute Path is: "+absPath);
        System.out.println("========================================");
    }

    public static void main(String[] args) {
        // 1. Ruta absoluta de Windows (activa para que getName(1) y subpath(0, 2) funcionen y comparar getRoot())
        Path rutaActual = crearPath("C:\\Users\\falabella\\OneDrive\\Documentos\\Repositorios\\distribuidos\\LabDistribuidos_all\\src\\Semana1\\lab1_Files\\texto.txt");

        // Alternativa: ruta relativa con solo 2 segmentos ("Semana1.lab1_Files" y "texto.txt").
 //       Path rutaActual = crearPath("Semana1.lab1_Files/texto.txt");

        // 2. Muestra todas las partes que componen esa ruta
        extraerInformacionPath(rutaActual);  

        // 3. Convierte rutas a absolutas: primero relativa a la raíz de la unidad y luego relativa al directorio actual
        obtenerAbsolutePath("\\Repositorios\\ricra-oti-ppp2"); // "\\" representa una "\" literal en Windows; solo antepone la unidad (ej. C:\)
        obtenerAbsolutePath("Repositorios\\ricra-oti-ppp2");   // Antepone el directorio de trabajo actual (user.dir) + esta ruta relativa
    }    
}
