# Aparcamiento
Programa en Java que controla la ocupación de un aparcamiento de 3 plantas con 5 plazas cada una (0 = libre, 1 = ocupada).

## Qué hace
- Pide el estado de cada plaza y valida que sea 0 o 1.
- Muestra el estado de cada planta y sus plazas libres.
- Muestra el total de plazas libres y ocupadas.
- Indica la planta con más plazas libres.

## Cómo ejecutarlo
    javac -d out src/Main.java
    java -cp out Main

## Ejemplo de salida
    Planta 1: 0 1 1 1 0 -> plazas libres: 2
    Planta 2: 0 1 0 1 1 -> plazas libres: 2
    Planta 3: 0 1 0 0 0 -> plazas libres: 4
    Total de plazas libres: 8
    Total de plazas ocupadas: 7
    La planta con más plazas libres es la 3 (4 libres)
