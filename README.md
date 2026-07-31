Repositorio: kotlin-clase1-10ejercicios-Alejandro-Murillo

Estudiante: ALEJANDRO MURILLO ZAPATA

Información del Estudiante
Nombre Completo: ALEJANDRO MURILLO ZAPATA

Tiempo Estimado de Desarrollo: 1 hora

Dificultades Encontradas
Durante el desarrollo e integración de los ejercicios, se presentaron las siguientes dificultades técnicas:

Gestión de Tipos de Datos y Tipado Estricto:

Al definir variables y parámetros, se debió ajustar el uso correcto de tipos en Kotlin, identificando que los tipos primitivos como enteros se definen como Int (con mayúscula inicial) y no int.

Manejo de Nulos y Null Safety:

Ajustar las funciones para recibir valores nulos mediante el operador ? y manejar valores por defecto con el operador Elvis ?: requirió adaptar la lógica para evitar errores de compilación y asegurar la correcta ejecución del código.

Incompatibilidad en el Classpath del Entorno:

Se presentó un error de configuración con la referencia java.io.Serializable en tipos como String, el cual se solucionó ajustando la versión del JDK en el proyecto e invalidando la caché del entorno de desarrollo (IntelliJ IDEA).

Concepto Más Útil
El concepto más útil durante el desarrollo del taller fue Null Safety junto con el operador Elvis (?:).

A diferencia de otros lenguajes de programación, Kotlin integra la seguridad contra valores nulos directamente en su sistema de tipos. El uso de expresiones con manejo seguro de nulos permite escribir código más limpio, robusto y defensivo, reduciendo la necesidad de estructuras condicionales extensas para validar datos inexistentes.

Resumen de Ejercicios
A continuación se detallan los 10 ejercicios implementados en el proyecto (src/Main.kt):

Ejercicio 1: Saludo Personalizado (Uso de variables y manejo de nulos)

Ejercicio 2: Calculadora Básica (Operaciones aritméticas y validación de división por cero)

Ejercicio 3: Clasificador de Edad (Uso de la estructura when y evaluación de rangos)

Ejercicio 4: Contador Regresivo (Uso de variables mutables var y ciclo while)

Ejercicio 5: Promedio de 5 Notas (Uso de bucle for y cálculos con tipos Double)

Ejercicio 6: Validador de Datos (Null Safety avanzado con operadores ? y ?:)

Ejercicio 7: Datos Personales con Valores por Defecto (Parámetros opcionales y manejo de nulos)

Ejercicio 8: Tabla de Multiplicar (Uso del bucle for y rangos)

Ejercicio 9: Conversor de Temperatura (Fórmulas de conversión entre Celsius y Fahrenheit)

Ejercicio 10: Resumen Final (Integración de funciones, condicionales y formateo de texto)

Requisitos del Entorno
Lenguaje: Kotlin

JDK: Java SE 17 o superior

Entorno de Desarrollo: IntelliJ IDEA