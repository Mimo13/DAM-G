import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class ArraysyTablas {
    // Primera parte: declarar una tabla, darle valores y usar sus índices.
    public static void mostrarDeclaracionYIndices() {
        System.out.println("\n--- DECLARACIÓN, CREACIÓN E ÍNDICES ---");

        int[] edades = new int[5];
        System.out.println("Inicialmente, los enteros valen 0: " + Arrays.toString(edades));

        edades[0] = 16;
        edades[1] = 17;
        edades[2] = 18;
        edades[3] = 16;
        edades[4] = 19;

        System.out.println("El índice comienza en 0.");
        for (int i = 0; i < edades.length; i++) {
            System.out.println("edades[" + i + "] = " + edades[i]);
        }

        System.out.println("\nTodos los elementos deben ser del mismo tipo.");
    }

    // Demuestra referencias compartidas, null y el cambio práctico de longitud.
    public static void mostrarReferencias() {
        System.out.println("\n--- REFERENCIAS Y CAMBIO DE LONGITUD ---");

        int[] a = {3, 8, 12};
        int[] referencia = a;

        System.out.println("Tabla inicial: " + Arrays.toString(a));
        referencia[1] = 99;
        System.out.println("a comparte datos con referencia: " + Arrays.toString(a));
        System.out.println("La referencia muestra el mismo dato cambiado: " + referencia[1]);

        a = null;
        System.out.println("a ahora vale null: " + (a == null ? "null" : Arrays.toString(a)));

        int[] estatura = {150, 155, 160};
        estatura = Arrays.copyOf(estatura, 5);
        estatura[3] = 165;
        estatura[4] = 170;

        System.out.println("Nueva tabla con mayor longitud: " + Arrays.toString(estatura));
    }

    // Explica length, Arrays.fill y los dos principales recorridos.
    public static void mostrarLengthFillYRecorrido(Scanner teclado) {
        
        System.out.println("\n--- LENGTH, FILL Y RECORRIDOS ---");

        System.out.print("Indique cuántas plazas tiene el aparcamiento: ");
        int cantidad = leerEnteroPositivo(teclado);

        boolean[] ocupado = new boolean[cantidad];
        Arrays.fill(ocupado, false);

        System.out.println("Número de plazas: " + ocupado.length);
        for (int i = 0; i < ocupado.length; i++) {
            ocupado[i] = i % 3 == 0;
        }

        System.out.println("Recorrido por índice:");
        for (int i = 0; i < ocupado.length; i++) {
            System.out.println("Plaza " + i + ": " + ocupado[i]);
        }

        System.out.println("Recorrido foreach:");
        for (boolean plaza : ocupado) {
            System.out.print(plaza + " ");
        }
        System.out.println();
    }

    // Crea datos aleatorios y calcula operaciones sobre la tabla.
    public static void mostrarCreacionAleatoriaYMedia(String titulo, String[] meses) {
        
        // Los parámetros son variables locales; modificar este String no cambia el campo de clase original.
        System.out.println(meses[0]);
        meses[0] = "Enero modificado"; // El parámetro array apunta al mismo objeto que el campo de clase.
        System.out.println("\n--- " + titulo + " ---");
        titulo = "DATOS ALEATORIOS, SUMA Y MEDIA"; // Reasignar el parámetro solo cambia la variable local.
        System.out.println("\n--- " + titulo + " ---");
        System.out.println("\n Título del campo de clase: " + Variables.tituloGlobal);
        
        System.out.println("\n--- DATOS ALEATORIOS, SUMA Y MEDIA ---");
        Random random = new Random();
        int[] ventas = new int[8];

        for (int i = 0; i < ventas.length; i++) {
            ventas[i] = random.nextInt(100) + 1;
        }

        int suma = 0;
        for (int venta : ventas) {
            suma += venta;
        }

        double media = (double) suma / ventas.length;
        System.out.println("Ventas: " + Arrays.toString(ventas));
        System.out.println("Suma: " + suma);
        System.out.println("Media: " + media);
    }

    // Lee datos por teclado y muestra el contenido normal e inverso.
    public static void mostrarLecturaInversa(Scanner teclado) {
        System.out.println("\n--- ENTRADA POR TECLADO, TOSTRING E INVERSO ---");

        int[] notas = pedirNotas(teclado);
        System.out.println("Notas: " + Arrays.toString(notas));
        System.out.println("Notas al revés: " + Arrays.toString(girarTabla(notas)));
    }

    // Ordena una tabla y realiza una búsqueda binaria.
    public static void mostrarOrdenacionYBusqueda() {
        System.out.println("\n--- ORDENACIÓN Y BÚSQUEDA ---");
        
        int[] tiempos = {74, 52, 81, 63, 52, 90};
        System.out.println("Tabla original: " + Arrays.toString(tiempos));
        Arrays.sort(tiempos);
        System.out.println("Tabla ordenada: " + Arrays.toString(tiempos));

        int posicion = Arrays.binarySearch(tiempos, 63);
        int numBuscar = 63;
        int posicion2 = Arrays.binarySearch(tiempos, numBuscar);
        System.out.println("El valor 63 está en la posición: " + posicion);
        
        //La búsqueda con la variable numBuscar también devuelve la posición del valor 63.
        System.out.println("El valor 63 está en la posición: " + posicion2);
        
        //Si usamos el valor de la posicion para acceder a la tabla, obtendremos el valor de esa posicion.
        System.out.println("El valor en esa posición es: " + tiempos[posicion]);
        //Si accedemos directamente a la posición 2, obtendremos el valor que hay en esa posición.
        System.out.println("El valor en esa posición es: " + tiempos[2]);

        // Si el valor no se encuentra, binarySearch devuelve un número negativo.
        int inexistente = Arrays.binarySearch(tiempos, 91);
        System.out.println("El resultado negativo para 91 indica que no existe: " + inexistente);
    }

    // Diferencia una referencia compartida de una copia independiente.
    public static void mostrarCopias() {
        System.out.println("\n--- COPIA DE TABLAS ---");

        int[] pedido = {12, 18, 25};
        //La referencia apunta al mismo array que pedido, cualquier cambio afectará a ambos.
        int[] referencia = pedido;
        //Creamos una copia del array pedido, independiente de la referencia.
        int[] copia = Arrays.copyOf(pedido, pedido.length);

        System.out.println("Referencia original: " + Arrays.toString(referencia));
        referencia[0] = 100;
        System.out.println("Pedido después de modificar la referencia: " + Arrays.toString(pedido));
        System.out.println("La referencia comparte el mismo primer dato: " + referencia[0]);

        pedido[1] = 200;
        //Aunque cambiamos el array pedido, la copia independiente no se ve afectada.
        System.out.println("Pedido después de modificar el segundo dato: " + Arrays.toString(pedido));

        System.out.println("Copia independiente antes de más cambios: " + Arrays.toString(copia));

        int[] copiaAmpliada = Arrays.copyOf(copia, 5);
        copiaAmpliada[3] = 300; //Añadimos un valor en la posición 3 de la copia ampliada.
        copiaAmpliada[4] = 400;
        System.out.println("Copia ampliada: " + Arrays.toString(copiaAmpliada));
    }

    // Presenta inserción en tabla desordenada y ordenada.
    public static void mostrarInsercion(Scanner teclado) {
        System.out.println("\n--- INSERCIÓN ---");

        int[] desordenada = {15, 42, 7, 31};
        int nuevoDesordenado = 63;
        int[] ampliada = Arrays.copyOf(desordenada, desordenada.length + 1);
        ampliada[ampliada.length - 1] = nuevoDesordenado;

        System.out.println("Tabla desordenada: " + Arrays.toString(ampliada));

        int[] ordenada = {8, 12, 19, 25, 31};
        System.out.print("Introduzca un valor para insertar ordenadamente: ");
        int nuevoOrdenado = leerEntero(teclado);
        ordenada = insertarOrdenado(ordenada, nuevoOrdenado); //insertarOrdenado devuelve un nuevo array con el valor insertado en la posición correcta
        System.out.println("Tabla ordenada: " + Arrays.toString(ordenada));
    }

    // Elimina un elemento creando una tabla nueva.
    public static void mostrarEliminacion() {
        System.out.println("\n--- ELIMINACIÓN ---");

        int[] productos = {101, 205, 308, 409, 512};
        int eliminar = 308;

        System.out.println("Antes: " + Arrays.toString(productos));
        productos = eliminarElemento(productos, eliminar);
        System.out.println("Después de eliminar " + eliminar + ": " + Arrays.toString(productos));
    }

    // Separa pares e impares y los muestra ordenados.
    public static void mostrarParesImpares(Scanner teclado) {
        System.out.println("\n--- SEPARAR PARES E IMPARES ---");

        int[] origen = pedirNumeros(teclado);
        separarParesImpares(origen);
    }

    // Demuestra que una tabla puede ser parámetro y que un método puede devolver una tabla.
    public static void mostrarAciertos() {
        System.out.println("\n--- PASO DE TABLAS A MÉTODOS Y DEVOLUCIÓN ---");

        int[] combinacion = {7, 14, 21, 28, 35, 42};
        int[] ganadores = {7, 19, 21, 33, 35, 48};

        System.out.println("Combinación: " + Arrays.toString(combinacion));
        System.out.println("Ganadores: " + Arrays.toString(ganadores));
        System.out.println("Aciertos: " + contarAciertos(combinacion, ganadores));

        int[] duplicada = duplicarValores(combinacion);
        System.out.println("La combinación duplicada devuelta por el método es: " + Arrays.toString(duplicada));
    }

    // Muestra una tabla bidimensional recorriendo cada fila y columna.
    public static void mostrarTablaBidimensional() {
        System.out.println("\n--- TABLAS BIDIMENSIONALES ---");

        int[][] notas = {
            {7, 8, 9},
            {6, 5, 7},
            {10, 9, 8}
        };

        for (int fila = 0; fila < notas.length; fila++) {
            for (int columna = 0; columna < notas[fila].length; columna++) {
                System.out.print("notas[" + fila + "][" + columna + "]=" + notas[fila][columna] + "\t");
            }
            System.out.println();
        }
    }

    // Espera una pulsación de Enter antes de volver a mostrar el menú.
    public static void pulsarEnterParaContinuar(Scanner teclado) {
        System.out.print("\nPulse Intro para volver al menú...");
        if (teclado.hasNextLine()) {
            teclado.nextLine();
        }
    }

    // Solicita varios números enteros y devuelve una tabla nueva.
    // Los arrays se pasan a los métodos como referencias.
    public static int[] pedirNotas(Scanner teclado) {
        System.out.print("\n¿Cuántas notas desea introducir? ");
        int cantidad = leerEnteroPositivo(teclado);

        int[] notas = new int[cantidad];
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = leerEntero(teclado);
        }

        return notas;
    }

    // Solicita un conjunto de números y devuelve su tabla.
    public static int[] pedirNumeros(Scanner teclado) {
        System.out.print("\n¿Cuántos números desea analizar? ");
        int cantidad = leerEnteroPositivo(teclado);

        int[] numeros = new int[cantidad];
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = leerEntero(teclado);
        }

        return numeros;
    }

    // Evita que una cantidad negativa o cero cree una tabla incorrecta.
    public static int leerEnteroPositivo(Scanner teclado) {
        int numero;
        do {
            numero = leerEntero(teclado);
            if (numero <= 0) {
                System.out.print("Debe ser mayor que cero. Inténtelo de nuevo: ");
            }
        } while (numero <= 0);
        return numero;
    }

    // Lee enteros y evita que el programa termine ante una entrada no válida.
    public static int leerEntero(Scanner teclado) {
        while (!teclado.hasNextInt()) {
            teclado.next();
            System.out.print("Introduzca un número entero: ");
        }
        int numero = teclado.nextInt();
        teclado.nextLine();
        return numero;
    }

    // Crea una tabla nueva con los elementos colocados en orden inverso.
    public static int[] girarTabla(int[] tablaOriginal) {
        int[] resultado = new int[tablaOriginal.length];

        for (int i = 0; i < tablaOriginal.length; i++) {
            resultado[i] = tablaOriginal[tablaOriginal.length - 1 - i];
        }

        return resultado;
    }

    // Inserta un valor en su posición correcta dentro de una tabla ordenada.
    public static int[] insertarOrdenado(int[] tablaOriginal, int valor) {
        int posicion = 0;

        // Avanza hasta encontrar el primer elemento mayor que el nuevo valor.
        while (posicion < tablaOriginal.length && tablaOriginal[posicion] < valor) {
            posicion++;
        }

        int[] tablaNueva = new int[tablaOriginal.length + 1];

        // Copia los elementos anteriores a la posición de inserción.
        //Esta funcion es como un bucle que inserta un elemento en su posición correcta dentro de un array ordenado.
        System.arraycopy(tablaOriginal, 0, tablaNueva, 0, posicion);

        // Inserta el nuevo elemento.
        tablaNueva[posicion] = valor; //Añadimos el valor introducido por teclado en la posicion correcta

        // Copia los elementos posteriores desplazados una posición.
        System.arraycopy(tablaOriginal, posicion, tablaNueva, posicion + 1,
                         tablaOriginal.length - posicion);
        
        //array que nos llega desde ordenada = {8, 12, 13,19, 25, 31};
        // tablaNueva = {8, 12, 13, 19, 25, 31}
        //tablaOriginal[posicion] = 12. --> posición aquí vale 2
        //tablaNueva[posicion] = 13
        //tablaNueva[posicion+1] = tablaOriginal[posicion] --> en la posicon 3 de tablaNueva insertamos
        // la posicion 2 de Tabla Original 
        return tablaNueva;
    }

    // Elimina todas las coincidencias del valor indicado creando una tabla nueva.
    public static int[] eliminarElemento(int[] tablaOriginal, int valor) {
        int coincidencias = 0;

        for (int elemento : tablaOriginal) {
            if (elemento == valor) {
                coincidencias++;
            }
        }

        if (coincidencias == 0) {
            return Arrays.copyOf(tablaOriginal, tablaOriginal.length);
        }

        int[] tablaNueva = new int[tablaOriginal.length - coincidencias];
        int indiceNuevo = 0;

        for (int elemento : tablaOriginal) {
            if (elemento != valor) {
                tablaNueva[indiceNuevo] = elemento;
                indiceNuevo++;
            }
        }

        return tablaNueva;
    }

    // Recorrer una tabla bidimensional requiere un bucle por cada dimensión.
    public static void mostrarPronostico(int[][] tabla) {
        System.out.println("\nPronóstico: ciudades por filas y días por columnas");

        for (int[] fila : tabla) {
            for (int temperatura : fila) {
                System.out.print(temperatura + " ºC\t");
            }
            System.out.println();
        }
    }

    // Separa los elementos pares e impares en dos tablas independientes.
    public static void separarParesImpares(int[] numeros) {
        int pares = 0;
        int impares = 0;

        for (int numero : numeros) {
            if (numero % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }

        int[] tablaPares = new int[pares];
        int[] tablaImpares = new int[impares];
        int indicePar = 0;
        int indiceImpar = 0;

        for (int numero : numeros) {
            if (numero % 2 == 0) {
                tablaPares[indicePar] = numero;
                indicePar++;
            } else {
                tablaImpares[indiceImpar] = numero;
                indiceImpar++;
            }
        }

        Arrays.sort(tablaPares);
        Arrays.sort(tablaImpares);

        System.out.println("\nNúmeros pares ordenados: " + Arrays.toString(tablaPares));
        System.out.println("Números impares ordenados: " + Arrays.toString(tablaImpares));
    }

    // Cuenta coincidencias entre dos tablas pasadas como parámetros.
    public static int contarAciertos(int[] combinacion, int[] ganadores) {
        int aciertos = 0;

        for (int numeroCombinacion : combinacion) {
            for (int numeroGanador : ganadores) {
                if (numeroCombinacion == numeroGanador) {
                    aciertos++;
                    break;
                }
            }
        }

        return aciertos;
    }

    // Devuelve una tabla nueva con el doble del valor de cada elemento.
    public static int[] duplicarValores(int[] tablaOriginal) {
        int[] tablaNueva = new int[tablaOriginal.length];

        for (int i = 0; i < tablaOriginal.length; i++) {
            tablaNueva[i] = tablaOriginal[i] * 2;
        }

        return tablaNueva;
    }
}
