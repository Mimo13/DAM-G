# DAM-G: ejemplos de Java

Proyecto de consola para prácticas de variables, tipos de datos y arrays.

## Requisitos

- JDK 14 o superior.
- Git instalado y autenticado para sincronizar con GitHub.

## Compilar y ejecutar

Desde la raíz del proyecto:

```sh
javac -encoding UTF-8 -d bin src/*.java
java -cp bin App
```

El menú principal permite acceder a los ejemplos de `Variables.java` y a los de `ArraysyTablas.java`.

## Ejercicios

- [Ejercicios de variables y tipos](tareas/Variables.md)
- [Ejercicios de arrays y tablas](tareas/ArraysyTablas.md)

## Sincronizar con GitHub

Los scripts de la raíz suben los cambios al repositorio `Mimo13/DAM-G`:

- macOS: ejecuta `./sincronizar-macos.sh`.
- Windows: ejecuta `sincronizar-windows.bat`.

La primera vez, configura la autenticación para Git:

```sh
gh auth login
gh auth setup-git
```

Los scripts excluyen compilaciones, entornos virtuales, archivos `.class`, PDF y metadatos de macOS. Añaden o actualizan archivos remotos, pero no eliminan archivos del repositorio.


## Ejecutar desde VS Code

Abre el selector de tareas y ejecuta `Compilar y ejecutar Java`.