# Ejercicios: variables y tipos de datos

Estos ejercicios practican los conceptos presentados en `src/Variables.java`. Realiza los cambios en los métodos de ejemplo, conserva comentarios que expliquen los conceptos nuevos y comprueba el resultado desde el submenú **Variables y tipos** de `App`.

## 1. Tipos primitivos y variables

Amplía `mostrarTiposYVariables` con datos de una persona:

1. Declara variables para su edad, altura, inicial del nombre, si está matriculada y su nombre completo.
2. Escoge un tipo adecuado para cada dato y asígnale un valor inicial.
3. Muestra cada valor e identifica en el texto qué tipo representa.
4. Cambia el valor de la edad y vuelve a mostrarlo.
5. Declara una constante para el año de nacimiento y explica por qué no se debe reasignar.

**Comprueba:** las variables tienen tipos apropiados, la edad cambia y la constante conserva el mismo valor.

## 2. Operaciones y conversiones

1. Calcula el resultado de dividir dos enteros, por ejemplo `9 / 2`.
2. Calcula la misma división conservando los decimales mediante una conversión de tipo.
3. Guarda ambos resultados en variables adecuadas y muéstralos.
4. Calcula el precio final de un producto usando una constante de IVA.
5. Escribe con tus palabras por qué las dos divisiones pueden dar resultados diferentes.

**Comprueba:** la división entera no muestra parte decimal y la división decimal sí.

## 3. Construir un mensaje con variables

Declara variables para el nombre de un producto, su cantidad y su precio. Concaténalas para formar y mostrar una frase legible. Calcula también el coste total.

**Reto:** muestra el total con dos decimales. No cambies el valor original del precio para formatearlo.

## 4. Campo de clase y variable local con el mismo nombre

En `Variables` ya existe el campo de clase `tituloGlobal` y, dentro de `mostrarAmbitoVariables`, una variable local con el mismo nombre.

1. Ejecuta el ejemplo y anota qué valor imprime cada mensaje.
2. Explica por qué `Variables.tituloGlobal` accede al campo de clase, mientras que `tituloGlobal` dentro del método se refiere a la variable local.
3. Observa el aviso del editor sobre la variable local que oculta el campo.
4. Cambia temporalmente el nombre local a `tituloLocal` y comprueba qué aviso desaparece.
5. Restaura el nombre original si quieres conservar el ejemplo de ocultación.

**Comprueba:** puedes distinguir los dos ámbitos y explicar que en Java un campo `static` pertenece a la clase; no es una variable global fuera de ella.

## 5. Variables de instancia

Modifica el campo `nombreEjemplo` para que cada objeto `Variables` pueda guardar un nombre distinto:

1. Quita el valor inicial del campo `nombreEjemplo`, pero conserva su tipo y modificador `final`.
2. Añade un constructor que reciba el nombre y lo asigne al campo usando `this`.
3. Actualiza la creación del objeto que ya aparece en `mostrarAmbitoVariables` para enviarle un nombre.
4. Crea un segundo objeto con otro nombre y muestra el campo de ambos.
5. Compara el campo de instancia con `tituloGlobal`, que es compartido por la clase.

**Comprueba:** cambiar el nombre de un objeto no cambia el nombre del otro.

## 6. Parámetros y alcance local

Amplía `mostrarParametro` o crea un método que reciba dos números como parámetros y muestre su suma.

1. Llama al método con dos pares de argumentos distintos.
2. Declara una variable local dentro del método para guardar el resultado.
3. Explica cuándo existen los parámetros y la variable local.
4. Intenta acceder a esa variable local desde otro método y explica el error que obtendrías.

## 7. Reto: resumen de una persona

Crea un método que reciba como parámetros el nombre, la edad y si la persona está matriculada. El método debe construir y mostrar una ficha con esos datos. Usa una constante para una regla fija del ejemplo y no declares los datos del método como campos de clase.

**Entrega:** muestra el código, el resultado de dos llamadas diferentes y una breve explicación de cuáles son parámetros, variables locales, campos de instancia y campos de clase.
