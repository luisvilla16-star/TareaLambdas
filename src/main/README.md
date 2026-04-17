# Tarea: Métodos con Lambdas en Java

## Descripción
Este proyecto implementa varios métodos estáticos en Java utilizando expresiones lambda, Streams API y estructuras de datos como `ArrayList`, `HashMap` y `HashSet`.

El objetivo es practicar programación funcional en Java, el manejo de colecciones y operaciones con expresiones lambda.

---

## Métodos implementados

### 1. multiplicarArrayList
Multiplica cada elemento de una lista por un factor usando `replaceAll`.

### 2. filtroSelectivo
Elimina elementos que:
- Empiezan con una letra específica
- Tienen longitud menor a N
- Contienen la palabra "taco"

### 3. conversorMayusculas
Convierte una lista de Strings a mayúsculas usando `stream` y `map`.

### 4. cuadradosUnicos
Obtiene los cuadrados de números pares únicos usando `stream`, `filter` y `map`.

### 5. mapaLongitudes
Crea un `HashMap` donde la clave es la palabra y el valor es su longitud usando `Collectors.toMap`.

### 6. modificadorInventario
Imprime productos con un descuento del 10% usando `forEach` y `BiConsumer`.

### 7. contadorFrecuencias
Cuenta la frecuencia de palabras en una lista usando `merge`.

### 8. clasificadorPalabras
Filtra palabras cuya frecuencia es menor a un valor umbral usando streams.

### 9. deduplicacionPalabras
Convierte una frase en palabras únicas usando `split`, `stream`, `map` y `HashSet`.

### 10. topeFrecuencias
Limita las frecuencias máximas de un `HashMap` usando `replaceAll`.

---

## Cómo ejecutar el proyecto

### Requisitos
- Java JDK 8 o superior
- IntelliJ IDEA (o cualquier IDE compatible)

### Pasos de ejecución
1. Abrir el proyecto en IntelliJ IDEA
2. Ubicar la clase `Main`
3. Ejecutar el método `main`
4. Ver la salida en consola

---

## Ejemplo de salida
===== MULTIPLICAR =====
Resultado antes de modificar: [1, 2, 3, 4, 5]
Resultado despues de modificar: [3, 6, 9, 12, 15]

===== FILTRO SELECTIVO =====
Resultado antes de modificar: [Hola, taco, Java, tacones, AI, Hi]
Resultado despues de modificar: [Java, AI]

===== FRECUENCIAS =====
{a=3, b=2, c=1}

===== CUADRADOS UNICOS =====
Resultado: [4, 16, 36]

## Tecnologías utilizadas
- Java
- Streams API
- Expresiones Lambda
- Colecciones (ArrayList, HashMap, HashSet)
- IntelliJ IDEA

---
