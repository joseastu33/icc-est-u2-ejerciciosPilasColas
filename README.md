# Práctica: Estructuras Dinámicas Lineales

## Datos del Estudiante
- **Nombre:** José Andrés Astudillo Pacheco
- **Curso:** Estructura de datos G3
- **Fecha:** Cuenca, 10 de junio 2026

---
## Descripción del proyecto
Realicé tres ejercicios para poder afianzar el conocimiento acerca de pilas y colas junto con sus métodos, dichos métodos
 
## Explicación del Primer Ejercicio
Dado que el objetivo del método resulta en validar una cadena de símbolos que contiene únicamente paréntesis, corchetes y llaves,
primero se transforma el texto a un arreglo de caracteres para recorrerlo más fácilmente, luego se usa una pila para almacenar
los simbolos de apertura, sea '(', '[', '{', esta pila asegura que los datos estén en orden LIFO, de modo que si es un simbolo
de apertura, se pueda quedar en la pila. Igualmente se verifica el hecho de que la pila no esté vacía, pues si lo está no existe una
apertura, por lo tanto retorna false, luego se emplea la diferencia entre códigos ASCII de aquellos elementos debido a que, se observó
que existe una diferencia de entre 1 y 2 entre los códigos de dichos elementos

## Captura del codigo primer ejercicio

![alt text](image.png)

## Captura salida consola primer ejercicio

![alt text](image-1.png)



## Explicación del Segundo Ejercicio

Primero se extrae cada elemento del stack original, posteriormente se coloca en una pila dentro de la posición correcta. En el caso de que el tope de la segunda pila usada sea mayor que el elemento actual, ese valor regresa al stack original para hacer espacio, es de esta forma
como se puede asegurar que aux quede ordenado. De manera que, en el final los elementos de la segunda pila son pasados de vuelta al stack original.

## Captura del codigo segundo ejercicio

![alt text](image-2.png)

## Captura salida consola segundo ejercicio

![alt text](image-3.png)


## Explicación del Tercer Ejercicio
Como una palabra palíndroma es leída de igual forma en izquierda que en derecha, primero se convierte el texto todo a mayúscula
esto con el objetivo de no depender ni de mayusculas ni minúsculas. Posteriormente se crea una cola para almacenar el orden
(invertido), recorriéndose el texto desde el último caracter hasta el primero, estos se insertan en la cola

## Captura del codigo tercer ejercicio

![alt text](image-4.png)

## Captura salida consola tercer ejercicio

![alt text](image-3.png)
