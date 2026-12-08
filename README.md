# Ejercicios en Java

Ejercicios de lógica, algoritmos y estructuras de datos resueltos en **Java 17** con pruebas **JUnit 5** y **AssertJ**. Cada clase explica en su comentario el enfoque usado y su complejidad (tiempo y memoria), para poder justificar la solución en una entrevista técnica.

Sin frameworks: solo Java y Maven.

## Contenido

### Cadenas (`strings`)

| Ejercicio | Idea clave | Complejidad |
|---|---|---|
| [Palíndromo](src/main/java/com/sergiocuervo/exercises/strings/Palindrome.java) | Dos índices desde los extremos; ignora tildes con `Normalizer` | O(n) |
| [Agrupar anagramas](src/main/java/com/sergiocuervo/exercises/strings/AnagramGrouper.java) | Letras ordenadas como clave de un mapa | O(n · k log k) |
| [Primer carácter sin repetir](src/main/java/com/sergiocuervo/exercises/strings/FirstUniqueCharacter.java) | Conteo en `LinkedHashMap` | O(n) |
| [Comprimir cadena](src/main/java/com/sergiocuervo/exercises/strings/StringCompressor.java) | Conteo de repeticiones con `StringBuilder` | O(n) |
| [Paréntesis balanceados](src/main/java/com/sergiocuervo/exercises/strings/BalancedBrackets.java) | Pila (`ArrayDeque`) | O(n) |

### Arreglos (`arrays`)

| Ejercicio | Idea clave | Complejidad |
|---|---|---|
| [Two Sum](src/main/java/com/sergiocuervo/exercises/arrays/TwoSum.java) | `HashMap` con los complementos ya vistos | O(n) |
| [Subarreglo de suma máxima](src/main/java/com/sergiocuervo/exercises/arrays/MaxSubarray.java) | Algoritmo de Kadane | O(n) |
| [Mover ceros al final](src/main/java/com/sergiocuervo/exercises/arrays/MoveZeros.java) | Índice de escritura, sin arreglo extra | O(n), memoria O(1) |
| [Búsqueda binaria](src/main/java/com/sergiocuervo/exercises/arrays/BinarySearch.java) | Descartar la mitad en cada paso | O(log n) |
| [Rotar arreglo](src/main/java/com/sergiocuervo/exercises/arrays/RotateArray.java) | Tres inversiones | O(n), memoria O(1) |

### Estructuras de datos (`datastructures`)

| Ejercicio | Idea clave | Complejidad |
|---|---|---|
| [Pila genérica](src/main/java/com/sergiocuervo/exercises/datastructures/ArrayStack.java) | Arreglo que duplica su tamaño | O(1) amortizado |
| [Cola con dos pilas](src/main/java/com/sergiocuervo/exercises/datastructures/QueueWithTwoStacks.java) | Pasar de una pila a otra invierte el orden | O(1) amortizado |
| [Lista enlazada](src/main/java/com/sergiocuervo/exercises/datastructures/SinglyLinkedList.java) | Invertir punteros; nodo del medio con puntero lento/rápido | O(n) |
| [Caché LRU](src/main/java/com/sergiocuervo/exercises/datastructures/LruCache.java) | `HashMap` + lista doblemente enlazada | O(1) |

### Algoritmos (`algorithms`)

| Ejercicio | Idea clave | Complejidad |
|---|---|---|
| [Fibonacci](src/main/java/com/sergiocuervo/exercises/algorithms/Fibonacci.java) | Recursivo vs. memoización vs. iterativo con `BigInteger` | O(2ⁿ) → O(n) |
| [Criba de Eratóstenes](src/main/java/com/sergiocuervo/exercises/algorithms/PrimeSieve.java) | Tachar múltiplos desde p² | O(n log log n) |
| [Merge Sort](src/main/java/com/sergiocuervo/exercises/algorithms/MergeSort.java) | Divide y vencerás, genérico y estable | O(n log n) |

### Streams (`streams`)

| Ejercicio | Idea clave |
|---|---|
| [Reporte de ventas](src/main/java/com/sergiocuervo/exercises/streams/SalesReport.java) | `groupingBy`, `reducing`, `summingInt`, `sorted`, `limit`, `Optional`, `record` |

### Casos de negocio (`business`)

| Ejercicio | Idea clave |
|---|---|
| [Vueltas en billetes colombianos](src/main/java/com/sergiocuervo/exercises/business/CashChange.java) | Algoritmo voraz (greedy) y por qué funciona con el peso |
| [Dígito de verificación del NIT](src/main/java/com/sergiocuervo/exercises/business/NitVerifier.java) | Algoritmo de la DIAN (pesos y módulo 11) |

## Ejecutar las pruebas

Requiere Java 17 o superior.

```bash
./mvnw test
```

Las pruebas usan `@ParameterizedTest` para cubrir varios casos por ejercicio, incluidos los bordes (vacíos, negativos, valores que no caben en `long`, estabilidad del ordenamiento).

Hay integración continua con **GitHub Actions** ([`.github/workflows/ci.yml`](.github/workflows/ci.yml)): las pruebas corren en cada push y pull request.

## Ramas

- `main`: versiones estables, etiquetadas (`v1.0.0`).
- `develop`: integración.
- `feature/*`: una rama por grupo de ejercicios, unida a `develop` con `--no-ff`.
