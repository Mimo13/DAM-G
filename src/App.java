import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int opcion;
            do {
                mostrarMenuPrincipal();
                opcion = ArraysyTablas.leerEntero(teclado);

                switch (opcion) {
                    case 1 -> menuVariables(teclado);
                    case 2 -> menuArrays(teclado);
                    case 0 -> System.out.println("\nFin del programa.");
                    default -> System.out.println("\nOpción no válida. Elija 0, 1 o 2.");
                }
            } while (opcion != 0);
        }
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n========== MENÚ PRINCIPAL ==========");
        System.out.println("1. Variables y tipos");
        System.out.println("2. Arrays y tablas");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void menuVariables(Scanner teclado) {
        int opcion;
        do {
            mostrarMenuVariables();
            opcion = ArraysyTablas.leerEntero(teclado);

            switch (opcion) {
                case 1 -> Variables.mostrarTiposYVariables();
                case 2 -> Variables.mostrarAmbitoVariables();
                case 0 -> System.out.println("\nVolviendo al menú principal.");
                default -> System.out.println("\nOpción no válida. Elija 0, 1 o 2.");
            }

            if (opcion != 0) {
                ArraysyTablas.pulsarEnterParaContinuar(teclado);
            }
        } while (opcion != 0);
    }

    private static void mostrarMenuVariables() {
        System.out.println("\n========== MENÚ: VARIABLES Y TIPOS ==========");
        System.out.println("1. Tipos de datos, declaración y operaciones");
        System.out.println("2. Campos de clase, variables locales y parámetros");
        System.out.println("0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
    }

    private static void menuArrays(Scanner teclado) {
        int opcion;
        do {
            mostrarMenuArrays();
            opcion = ArraysyTablas.leerEntero(teclado);

            switch (opcion) {
                case 1 -> ArraysyTablas.mostrarDeclaracionYIndices();
                case 2 -> ArraysyTablas.mostrarReferencias();
                case 3 -> ArraysyTablas.mostrarLengthFillYRecorrido(teclado);
                case 4 -> ArraysyTablas.mostrarCreacionAleatoriaYMedia(
                        Variables.tituloGlobal, Variables.mesesVentas);
                case 5 -> ArraysyTablas.mostrarLecturaInversa(teclado);
                case 6 -> ArraysyTablas.mostrarOrdenacionYBusqueda();
                case 7 -> ArraysyTablas.mostrarCopias();
                case 8 -> ArraysyTablas.mostrarInsercion(teclado);
                case 9 -> ArraysyTablas.mostrarEliminacion();
                case 10 -> ArraysyTablas.mostrarParesImpares(teclado);
                case 11 -> ArraysyTablas.mostrarAciertos();
                case 12 -> ArraysyTablas.mostrarTablaBidimensional();
                case 0 -> System.out.println("\nVolviendo al menú principal.");
                default -> System.out.println("\nOpción no válida. Elija una opción del 0 al 12.");
            }

            if (opcion != 0) {
                ArraysyTablas.pulsarEnterParaContinuar(teclado);
            }
        } while (opcion != 0);
    }

    private static void mostrarMenuArrays() {
        System.out.println("\n========== MENÚ: ARRAYS Y TABLAS ==========");
        System.out.println(" 1. Declaración, creación e índices");
        System.out.println(" 2. Referencias, null y cambio de longitud");
        System.out.println(" 3. length, fill, foreach y recorrido por índice");
        System.out.println(" 4. Valores aleatorios, suma y media");
        System.out.println(" 5. Entrada por teclado, toString e inverso");
        System.out.println(" 6. Ordenación y búsqueda binaria");
        System.out.println(" 7. Copia de tablas");
        System.out.println(" 8. Inserción en tablas desordenadas y ordenadas");
        System.out.println(" 9. Eliminación de elementos");
        System.out.println("10. Separar pares e impares");
        System.out.println("11. Paso de tablas a métodos y valores devueltos");
        System.out.println("12. Tablas bidimensionales");
        System.out.println(" 0. Volver al menú principal");
        System.out.print("Seleccione una opción: ");
    }
}
