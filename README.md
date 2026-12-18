# Sistemas Distribuidos — Laboratorios y Material de Estudio

Repositorio académico de la asignatura **Sistemas Distribuidos** (Universidad Nacional de Ucayali) que reúne presentaciones teóricas, guías de laboratorio y un proyecto práctico en Java (`LabDistribuidos`) organizado por semanas.

## Tabla de contenidos

- [Resumen del proyecto](#resumen-del-proyecto)
- [Contenido de los laboratorios](#contenido-de-los-laboratorios)
- [Material teórico (PDF)](#material-teórico-pdf)
- [Organización del proyecto](#organización-del-proyecto)
- [Stack tecnológico](#stack-tecnológico)
- [Requisitos previos](#requisitos-previos)
- [Instalación y ejecución](#instalación-y-ejecución)
- [Estructura del repositorio](#estructura-del-repositorio)
- [Pruebas y estado del proyecto](#pruebas-y-estado-del-proyecto)
- [Limitaciones y consideraciones](#limitaciones-y-consideraciones)
- [Licencia](#licencia)

---

## Resumen del proyecto

Este repositorio centraliza los recursos de las primeras semanas del curso de **Sistemas Distribuidos**:

- **Para quién sirve:** estudiantes y docentes que cursan o imparten la materia y necesitan ejemplos ejecutables en Java sobre fundamentos previos a la programación distribuida.
- **Qué incluye:**
  - **Prácticas en Java (`LabDistribuidos_all`):** ejercicios progresivos sobre manipulación de rutas y archivos (`java.nio.file` / `java.io`), flujos de entrada/salida (bytes, caracteres y buffers), concurrencia con hilos (`Thread` / `Runnable`) y gráficos/animación 2D con Swing y AWT.
  - **Material de clase:** diapositivas y guías en formato PDF desde la Semana 1 hasta la Semana 5, además de un enlace de video de apoyo en `LabDistribuidos_all/Guia`.

---

## Contenido de los laboratorios

### Semana 1 — Rutas, archivos y directorios (`Semana1.lab1_Files`)

Según `Order.txt`, los ejercicios siguen este orden:

1. **`PathOperations.java`** *(clase principal del proyecto)*: demuestra el uso de `Path` y `Paths.get(...)` para inspeccionar segmentos (`getFileName`, `getName`, `getNameCount`, `subpath`, `getParent`, `getRoot`) y resolver rutas relativas a absolutas con `toAbsolutePath()`.
2. **`FilesDirectoryOperations.java`**: verifica existencia y tipo de rutas (`exists`, `isDirectory`, `isFile`), lista directorios por consola o mediante `JFileChooser`, lee metadatos del sistema de archivos con `BasicFileAttributes` (`creationTime`, `lastAccessTime`, `lastModifiedTime`) y resuelve recursos del paquete con `getClass().getResource("Texto.txt")`.

### Semana 2 — Flujos de E/S (`Semana2`)

- **`Lab1_ByteStream/FileBytesStream_ReadBytes.java`**: lectura y escritura byte a byte con `FileInputStream` y `FileOutputStream`, seleccionando el archivo con `JFileChooser` y solicitando texto con `JOptionPane`.
- **`Lab1_ByteStream/FileBytesStream_ReadText2.java`**: lectura de archivos de texto con codificación `UTF-8` (como la letra `ñ`) combinando `FileInputStream`, `InputStreamReader` y `BufferedReader`, carácter por carácter o línea por línea (`readLine()`).
- **`Lab1_ByteStream/FileBytesStream2_MovImg.java`**: conteo de bytes (`countBytes()`) y copia de archivos binarios (por ejemplo, imágenes) leyendo los bytes en memoria (`getBytes()`) y escribiéndolos en una carpeta destino (`setBytes()`).
- **`Lab2_CharactersStream/FileCharactersStream.java`**: lectura y escritura orientada a caracteres mediante `FileReader` y `FileWriter` en modo append.
- **`lab3_BufferedStream/FileBufferedStream.java`**: lectura por líneas y escritura con búfer usando `BufferedReader` y `BufferedWriter`.

### Semana 3 — Concurrencia y gráficos 2D (`Semana3`)

- **`lab1_Threads/hiloExtends.java`**: creación y ejecución concurrente de dos hilos heredando de `Thread` con pausas de `500 ms`.
- **`lab1_Threads/hiloImplements.java`**: ejecución de hilos implementando la interfaz `Runnable` y pasándola al constructor de `Thread`.
- **`lab1_Threads/hiloImplements2.java`**: implementación de `Runnable` que encapsula la creación e inicio del `Thread` en un método `start()` propio.
- **`lab4_1_Dibujos2D/Animacion2.java`**: renderizado de figuras 2D (`fillOval`, `drawOval`, `fillRect`, `drawRect`, `Ellipse2D.Double`) dentro de un `JPanel` en una ventana `JFrame` de `800×600`.
- **`lab4_1_Dibujos2D/Animacion3.java`**: animación continua de una pelota que se desplaza y rebota contra los bordes de la ventana usando `repaint()` y `Thread.sleep(5)`.

---

## Material teórico (PDF)

En la raíz del repositorio se encuentran los documentos del curso:

| Semana / Tipo | Archivo |
| --- | --- |
| Semana 1 — Guía | [`S01_Guía Lab 01.pdf`](S01_Guía%20Lab%2001.pdf) |
| Semana 1 — Teoría | [`S01_Introduccion_a_los_Sistemas_Distribuidos.pdf`](S01_Introduccion_a_los_Sistemas_Distribuidos.pdf) |
| Semana 2 — Teoría | [`S02_Tipos_de_SD_y_Programacion_Distribuida.pdf`](S02_Tipos_de_SD_y_Programacion_Distribuida.pdf) |
| Semana 3 — Teoría | [`S03_Arquitecturas_de_Sistemas_Distribuidos.pdf`](S03_Arquitecturas_de_Sistemas_Distribuidos.pdf) |
| Semana 4 — Teoría | [`S04_Procesos_en_Sistemas_Distribuidos.pdf`](S04_Procesos_en_Sistemas_Distribuidos.pdf) |
| Semana 5 — Teoría | [`S05 · Comunicación RPC, RMI y mensajería.pdf`](S05%20·%20Comunicación%20RPC,%20RMI%20y%20mensajería.pdf) |

Además, [`LabDistribuidos_all/Guia`](LabDistribuidos_all/Guia) contiene un enlace de referencia en YouTube.

---

## Organización del proyecto

```mermaid
flowchart LR
    Repo["distribuidos"] --> PDFs["Material PDF (S01 - S05)"]
    Repo --> JavaProj["LabDistribuidos_all (NetBeans / Ant)"]
    JavaProj --> S1["Semana 1: lab1_Files (Path, File, NIO.2)"]
    JavaProj --> S2["Semana 2: ByteStream, CharactersStream, BufferedStream"]
    JavaProj --> S3["Semana 3: Threads y Dibujos 2D (Swing/AWT)"]
```

---

## Stack tecnológico

| Tecnología | Versión / Detalle | Responsabilidad |
| --- | --- | --- |
| **Java SE** | Configurado para Java 8 (`1.8`, `UTF-8`) | Lenguaje base de todas las prácticas |
| **API `java.io` y `java.nio.file`** | Estándar del JDK | Gestión de rutas, atributos de archivos y flujos de E/S |
| **Concurrencia (`Thread`, `Runnable`)** | Estándar del JDK | Ejecución simultánea de tareas y temporización |
| **Swing y AWT (`javax.swing`, `java.awt`)** | Estándar del JDK | Selectores de archivos (`JFileChooser`), diálogos (`JOptionPane`) y gráficos/animación 2D |
| **Apache NetBeans / Apache Ant** | `build.xml`, `nbproject/` | Compilación, ejecución y empaquetado en `dist/LabDistribuidos.jar` |

---

## Requisitos previos

- **JDK 8 o superior** (`javac.source=1.8` y `javac.target=1.8` en [`nbproject/project.properties`](LabDistribuidos_all/nbproject/project.properties)).
- **Opcional:** [Apache NetBeans](https://netbeans.apache.org/) o [Apache Ant](https://ant.apache.org/) para compilar usando [`build.xml`](LabDistribuidos_all/build.xml).
- **Entorno con soporte gráfico (GUI):** necesario para las clases que utilizan `JFileChooser`, `JOptionPane` o `JFrame`.

---

## Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/TeVerde29/distribuidos.git
cd distribuidos
```

### 2. Ejecutar el JAR precompilado (clase principal)

El archivo [`LabDistribuidos_all/dist/LabDistribuidos.jar`](LabDistribuidos_all/dist/LabDistribuidos.jar) tiene configurada como clase principal `Semana1.lab1_Files.PathOperations`:

```bash
cd LabDistribuidos_all/dist
java -jar LabDistribuidos.jar
```

### 3. Ejecutar cualquier otra práctica individualmente

Cada clase de laboratorio incluye su propio método `main`. Desde `LabDistribuidos_all`, puedes ejecutar las clases ya compiladas en `build/classes`:

```bash
cd LabDistribuidos_all
java -cp build/classes Semana3.lab1_Threads.hiloExtends
```

Otros ejemplos de clases ejecutables:
- `Semana1.lab1_Files.FilesDirectoryOperations`
- `Semana2.Lab1_ByteStream.FileBytesStream_ReadText2`
- `Semana2.Lab1_ByteStream.FileBytesStream2_MovImg`
- `Semana2.Lab2_CharactersStream.FileCharactersStream`
- `Semana2.lab3_BufferedStream.FileBufferedStream`
- `Semana3.lab1_Threads.hiloImplements`
- `Semana3.lab1_Threads.hiloImplements2`
- `Semana3.lab4_1_Dibujos2D.Animacion2`
- `Semana3.lab4_1_Dibujos2D.Animacion3`

### 4. Compilar desde cero

Si realizas cambios en el código fuente, puedes recompilar con `javac`:

```bash
cd LabDistribuidos_all
javac -encoding UTF-8 -d build/classes src/Semana3/lab1_Threads/hiloExtends.java
```

Si cuentas con Apache Ant o NetBeans, también puedes usar los targets definidos en `build.xml` (por ejemplo, `ant jar` o abrir la carpeta `LabDistribuidos_all` directamente desde NetBeans).

---

## Estructura del repositorio

```text
distribuidos/
├── README.md
├── S01_Guía Lab 01.pdf
├── S01_Introduccion_a_los_Sistemas_Distribuidos.pdf
├── S02_Tipos_de_SD_y_Programacion_Distribuida.pdf
├── S03_Arquitecturas_de_Sistemas_Distribuidos.pdf
├── S04_Procesos_en_Sistemas_Distribuidos.pdf
├── S05 · Comunicación RPC, RMI y mensajería.pdf
└── LabDistribuidos_all/
    ├── build.xml                         # Script de compilación Ant (NetBeans)
    ├── manifest.mf                       # Manifiesto del JAR
    ├── Guia                              # Enlace a video de apoyo
    ├── numeros.txt                       # Archivo auxiliar de texto
    ├── nbproject/                        # Configuración del proyecto NetBeans
    ├── build/classes/                    # Clases compiladas (.class)
    ├── dist/
    │   ├── LabDistribuidos.jar           # JAR ejecutable generado
    │   └── README.TXT                    # Notas estándar de distribución de NetBeans
    └── src/
        ├── Semana1/lab1_Files/
        │   ├── PathOperations.java
        │   ├── FilesDirectoryOperations.java
        │   ├── Order.txt                 # Orden sugerido de ejercicios
        │   └── Texto.txt                 # Recurso de texto de prueba
        ├── Semana2/
        │   ├── Lab1_ByteStream/
        │   │   ├── FileBytesStream_ReadBytes.java
        │   │   ├── FileBytesStream_ReadText2.java
        │   │   └── FileBytesStream2_MovImg.java
        │   ├── Lab2_CharactersStream/
        │   │   └── FileCharactersStream.java
        │   └── lab3_BufferedStream/
        │       └── FileBufferedStream.java
        └── Semana3/
            ├── lab1_Threads/
            │   ├── hiloExtends.java
            │   ├── hiloImplements.java
            │   └── hiloImplements2.java
            └── lab4_1_Dibujos2D/
                ├── Animacion2.java
                └── Animacion3.java
```

---

## Pruebas y estado del proyecto

- **Pruebas automatizadas:** no existen pruebas unitarias ni de integración implementadas (`project.properties` declara `test.src.dir=test`, pero el directorio `test/` no existe en el repositorio).
- **CI/CD:** no hay flujos de integración continua configurados.
- **Estado:** los laboratorios de código cubren las Semanas 1 a 3; las Semanas 4 y 5 cuentan con material teórico en PDF dentro de la raíz del repositorio.

---

## Limitaciones y consideraciones

- **Rutas locales codificadas:** varias clases contienen rutas absolutas de Windows en `main` (por ejemplo `C:\Ejem\fotos`, `C:\Ejem\texto1.txt` o rutas personales en `PathOperations.java`). Al ejecutarlas en otro equipo o sistema operativo, es necesario crear esas rutas o adaptarlas en el código fuente.
- **Comportamiento de `FileBytesStream2_MovImg.moverFile()`:** aunque el método se llama `moverFile`, copia los bytes del archivo seleccionado hacia la carpeta de destino sin eliminar el archivo original, y almacena todos los bytes en un arreglo `long[]` en memoria.
- **Referencia a librería externa no incluida:** `nbproject/project.properties` referencia `src\Libs\commons-validator-1.7.jar`, pero la carpeta `src/Libs` no se encuentra en el repositorio; los archivos fuente actuales utilizan únicamente bibliotecas estándar del JDK.
- **Cancelación en selectores de archivos:** en métodos como `FileCharactersStream.leerContenido()` o `FileBufferedStream.leerDatos()`, cancelar el diálogo `JFileChooser` devuelve `null` y puede lanzar una `NullPointerException` al intentar abrir el archivo.

---

## Licencia

No se ha encontrado un archivo `LICENSE` ni una declaración explícita de licencia en este repositorio.
