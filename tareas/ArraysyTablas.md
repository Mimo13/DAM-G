# Ejercicios: arrays y tablas

Estos ejercicios practican los conceptos presentados en `src/ArraysyTablas.java`. Puedes ampliar el método de ejemplo asociado a cada opción del submenú **Arrays y tablas** de `App`.

## 1. Declaración, valores por defecto e índices

Amplía `mostrarDeclaracionYIndices`:

1. Crea una tabla de seis notas enteras.
2. Muestra su contenido antes de asignar valores y explica los valores por defecto.
3. Asigna una nota a cada posición y recórrela con un `for` que muestre índice y valor.
4. Indica cuál es el primer y el último índice válido.
5. Explica qué ocurriría al intentar acceder al índice `notas.length`.

**Comprueba:** hay seis elementos y todos los accesos válidos usan índices entre cero y cinco.

## 2. Referencias, `null` y longitud

Amplía `mostrarReferencias` con una tabla de precios:

1. Asigna la tabla a una segunda variable y modifica un elemento desde esa referencia.
2. Muestra que el cambio también aparece al consultar la primera variable.
3. Crea una copia independiente con `Arrays.copyOf` y cambia un elemento de la copia.
4. Amplía la copia y muestra qué valor reciben las nuevas posiciones.
5. Asigna `null` a una referencia y explica la diferencia entre la referencia y el objeto tabla.

**Comprueba:** cambiar un elemento compartido se ve desde ambas referencias, pero no modifica la copia independiente.

## 3. `length`, `fill` y recorridos

Amplía `mostrarLengthFillYRecorrido` para representar un aula:

1. Pide cuántos asientos tiene el aula y crea una tabla `boolean` con esa longitud.
2. Inicializa todos los asientos como libres con `Arrays.fill`.
3. Ocupa cada segundo asiento mediante un recorrido por índice.
4. Muestra los asientos con un `for` tradicional y después con `foreach`.
5. Explica qué tipo de recorrido permite modificar directamente una posición.

**Comprueba:** la longitud depende de la entrada y no se accede a posiciones fuera de la tabla.

## 4. Números aleatorios, suma y media

Amplía `mostrarCreacionAleatoriaYMedia`:

1. Genera doce ventas aleatorias entre 1 y 100.
2. Guarda cada valor en una tabla y muestra todos sus elementos.
3. Calcula la suma y la media recorriendo la tabla.
4. Asegúrate de que la media conserva decimales.
5. Muestra el título y el mes almacenados en los campos de clase de `Variables`.

**Comprueba:** la suma coincide con los valores mostrados y la media es la suma dividida entre doce.

## 5. Entrada por teclado y recorrido inverso

Amplía `pedirNotas` o `mostrarLecturaInversa`:

1. Pide una cantidad positiva de notas y valida la cantidad.
2. Lee las notas y muestra la tabla con `Arrays.toString`.
3. Crea una tabla nueva con las notas en orden inverso.
4. Comprueba que la tabla original mantiene el orden introducido.

**Reto:** muestra también la nota máxima y mínima sin usar métodos de ordenación.

## 6. Ordenación y búsqueda

Amplía `mostrarOrdenacionYBusqueda`:

1. Crea una tabla desordenada con valores repetidos.
2. Ordénala con `Arrays.sort`.
3. Busca un valor que exista con `Arrays.binarySearch` y muestra su índice y valor.
4. Busca un valor ausente e interpreta el resultado.
5. Explica por qué la tabla debe estar ordenada antes de usar búsqueda binaria.

## 7. Copiar, insertar y eliminar

Practica estos cambios con una tabla de números:

1. Compara una referencia compartida con una copia creada mediante `Arrays.copyOf`.
2. Inserta un valor al final de una tabla desordenada ampliándola.
3. Inserta un valor en su posición correcta dentro de una tabla ordenada.
4. Elimina un valor creando una tabla nueva y conservando el orden restante.
5. Prueba eliminar un valor que aparezca más de una vez y otro que no exista.

**Comprueba:** explica por qué un array de Java no cambia de longitud y por qué las operaciones crean una tabla nueva.

## 8. Separar pares e impares

Amplía `separarParesImpares`:

1. Pide varios enteros.
2. Cuenta cuántos son pares e impares.
3. Crea dos tablas con el tamaño necesario.
4. Copia cada número a la tabla que le corresponda y ordena ambas.
5. Prueba también una entrada formada solo por pares y otra solo por impares.

**Comprueba:** no quedan posiciones vacías por contar mal los elementos y se admiten tablas de tamaño cero.

## 9. Parámetros y valores devueltos

Amplía `mostrarAciertos` o sus métodos auxiliares:

1. Crea un método que reciba dos tablas y devuelva cuántos valores coinciden.
2. Crea otro método que devuelva una nueva tabla con cada valor multiplicado por un número indicado.
3. Muestra las tablas originales antes y después de llamar a los métodos.
4. Comprueba si el método modifica la tabla recibida o devuelve una copia.

**Reto:** evita contar dos veces el mismo acierto cuando la tabla de comparación contiene valores repetidos.

## 10. Tablas bidimensionales

Amplía `mostrarTablaBidimensional`:

1. Crea una tabla de notas con varias filas y columnas.
2. Recorre las filas y columnas con bucles anidados.
3. Muestra la suma y la media de cada fila.
4. Muestra la nota más alta de toda la tabla.
5. Explica qué representa `notas.length` y qué representa `notas[fila].length`.

**Reto:** prueba una tabla en la que las filas no tengan todas la misma longitud.

## 11. Reto final: resumen de resultados

Combina lectura por teclado, tablas, métodos, ordenación y recorridos:

1. Pide las notas de varios estudiantes.
2. Guarda las notas en una tabla bidimensional.
3. Calcula la media de cada estudiante y la media general.
4. Identifica la nota máxima y mínima.
5. Muestra las medias ordenadas y explica si has ordenado la tabla original o una copia.

**Entrega:** código, ejemplo de ejecución y una explicación breve de las tablas y métodos utilizados.
