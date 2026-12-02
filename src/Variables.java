public class Variables {
    public static String tituloGlobal = "Arrays y tablas"; // static crea un campo de clase, no una variable global de Java.
    public static String[] mesesVentas = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto"}; // Un campo de clase puede guardar una referencia a un array.

    // Introduce tipos primitivos, referencias, inicialización, operaciones y constantes.
    public static void mostrarTiposYVariables() {
        System.out.println("\n--- VARIABLES Y TIPOS DE DATOS ---");

        byte edadMinima = 0; // byte almacena enteros pequeños.
        short habitantesPueblo = 12000; // short almacena enteros de mayor rango que byte.
        int habitantesCiudad = 250000; // int es el tipo entero de uso habitual.
        long distanciaEstrellas = 9460000000000L; // long admite enteros grandes y requiere el sufijo L.
        float temperatura = 21.5f; // float almacena decimales y requiere el sufijo f.
        double precio = 19.99; // double almacena decimales con más precisión que float.
        char inicial = 'A'; // char contiene un único carácter entre comillas simples.
        boolean esMayorDeEdad = true; // boolean solo puede valer true o false.
        String nombre = "Lucía"; // String es un objeto que representa texto.
        final double IVA = 0.21; // final declara una constante cuyo valor no se reasigna.

        System.out.println("byte: " + edadMinima);
        System.out.println("short: " + habitantesPueblo);
        System.out.println("int: " + habitantesCiudad);
        System.out.println("long: " + distanciaEstrellas);
        System.out.println("float: " + temperatura);
        System.out.println("double: " + precio);
        System.out.println("char: " + inicial);
        System.out.println("boolean: " + esMayorDeEdad);
        System.out.println("String: " + nombre);
        System.out.println("IVA constante: " + IVA);

        int cantidad = 3; // La declaración incluye el tipo, el nombre y el valor inicial.
        cantidad = cantidad + 2; // Una variable puede cambiar de valor después de declararse.
        int divisionEntera = 7 / 2; // La división entre enteros descarta la parte decimal.
        double divisionDecimal = (double) 7 / 2; // El casting convierte un operando para conservar los decimales.
        String ficha = nombre + " tiene " + cantidad + " elementos."; // El operador + también concatena texto.
        System.out.println("Cantidad actualizada: " + cantidad);
        System.out.println("División entera: " + divisionEntera);
        System.out.println("División decimal: " + divisionDecimal);
        System.out.println(ficha);
    }

    // Diferencia campos de clase, variables locales, parámetros y campos de instancia.
    public static void mostrarAmbitoVariables() {
        System.out.println("\n--- CAMPOS DE CLASE, VARIABLES LOCALES Y PARÁMETROS ---");
        System.out.println("Java no tiene variables globales fuera de las clases; un campo static pertenece a la clase.");

        String tituloLocal = "Este texto está en una variable local"; // Una variable local solo existe dentro de este método.
        System.out.println("Campo de clase: " + Variables.tituloGlobal); // El nombre de clase distingue el campo static de la local.
        System.out.println("Variable local: " + tituloLocal);
        String mensajeEnviado = "Este texto está en un parámetro"; // Un parámetro solo existe dentro del método que lo recibe.
        mostrarParametro("Este texto está en un parámetro"); // El valor entre paréntesis es el argumento del método.
        mostrarParametro(mensajeEnviado); // El valor entre paréntesis es el argumento del método.

        Variables ejemplo = new Variables(); // new crea un objeto para acceder a miembros de instancia.
        System.out.println("Campo de instancia: " + ejemplo.nombreEjemplo); // El campo de instancia pertenece a cada objeto.
    }

    private final String nombreEjemplo = "Campo de instancia"; // Sin static, cada objeto tiene su propio campo.

    private static void mostrarParametro(String mensajeRecibido) { // mensaje es un parámetro local a este método.
        System.out.println("Parámetro recibido: " + mensajeRecibido);
    }
}
