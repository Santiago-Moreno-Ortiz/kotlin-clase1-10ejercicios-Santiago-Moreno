fun main() {
    println("=== EJERCICIOS CLASE 1 ===\n")

    ejercicio1SaludoPersonalizado()
    println()
    ejercicio2CalculadoraBasica()
    println()
    ejercicio3ClasificadorDeEdad()
    println()
    ejercicio4ContadorRegresivo()
    println()
    ejercicio5PromedioDe5Notas()
    println()
    ejercicio6ValidadorDeDatosNullSafety()
    println()
    ejercicio7Llamada()
    println()
    ejercicio8TablaDeMultiplicar()
    println()
    ejercicio9ConversorDeTemperatura()
    println()
    ejercicio10ResumenFinalIntegrador()
}

// =========================================================================
// EJERCICIOS
// =========================================================================

// Ejercicio 1: Saludo Personalizado
fun ejercicio1SaludoPersonalizado() {
    println("--- Ejercicio 1: Saludo Personalizado ---")
    print("Ingrese su nombre: ")
    val nombre: String? = readlnOrNull().takeIf { !it.isNullOrBlank() }
    print("Ingrese su edad: ")
    val edad: Int? = readlnOrNull()?.toIntOrNull()

    val nombreValido: String = nombre ?: "Usuario"
    val edadValida: Int = edad ?: 0
    println("Hola $nombreValido, bienvenido al programa. Tienes $edadValida años.")
}

// Ejercicio 2: Calculadora Básica
fun ejercicio2CalculadoraBasica() {
    println("--- Ejercicio 2: Calculadora Básica ---")
    print("Ingrese el primer número (a): ")
    val a: Double = readlnOrNull()?.toDoubleOrNull() ?: 0.0
    print("Ingrese el segundo número (b): ")
    val b: Double = readlnOrNull()?.toDoubleOrNull() ?: 0.0

    val sum = a + b
    val res = a - b
    val mult = a * b
    val div = if (b == 0.0) "No se puede dividir por cero" else (a / b).toString()

    println("""
        Suma: $a + $b = $sum
        Resta: $a - $b = $res
        Multiplicación: $a * $b = $mult
        División: $a / $b = $div
    """.trimIndent())
}

// Ejercicio 3: Clasificador de Edad
fun ejercicio3ClasificadorDeEdad() {
    println("--- Ejercicio 3: Clasificador de Edad ---")
    print("Ingrese una edad: ")
    val edad: Int = readlnOrNull()?.toIntOrNull() ?: 0

    val clasificacion = when (edad) {
        in 0..12 -> "Niño"
        in 13..17 -> "Adolescente"
        in 18..59 -> "Adulto"
        in 60..120 -> "Adulto Mayor"
        else -> "Edad fuera de rango válido"
    }
    println("Edad: $edad -> Clasificación: $clasificacion")
}

// Ejercicio 4: Contador Regresivo
fun ejercicio4ContadorRegresivo() {
    println("--- Ejercicio 4: Contador Regresivo ---")
    print("Ingrese número para la cuenta regresiva: ")
    val num: Int = readlnOrNull()?.toIntOrNull() ?: 0

    var contador = num
    println("Iniciando cuenta regresiva desde $contador:")
    while (contador >= 0) {
        println(contador)
        contador--
    }
    println("¡Despegue / Fin de la cuenta regresiva!")
}

// Ejercicio 5: Promedio de 5 Notas
fun ejercicio5PromedioDe5Notas() {
    println("--- Ejercicio 5: Promedio de 5 Notas ---")
    var sumaTotal = 0.0

    for (i in 1..5) {
        print("Ingrese la nota $i: ")
        val nota = readlnOrNull()?.toDoubleOrNull() ?: 0.0
        sumaTotal += nota
    }

    val promedio = sumaTotal / 5.0
    println("El promedio final de las 5 notas es: $promedio")
}

// Ejercicio 6: Validador de Datos (Null Safety)
fun ejercicio6ValidadorDeDatosNullSafety() {
    println("--- Ejercicio 6: Validador de Datos (Null Safety) ---")
    print("Ingrese nombre (opcional): ")
    val nombre: String? = readlnOrNull().takeIf { !it.isNullOrBlank() }
    print("Ingrese edad (opcional): ")
    val edad: Int? = readlnOrNull()?.toIntOrNull()
    print("Ingrese altura en cm (opcional): ")
    val altura: Double? = readlnOrNull()?.toDoubleOrNull()

    val nombreValido = nombre ?: "No proporcionado"
    val edadValida = edad?.toString() ?: "No proporcionada"
    val alturaValida = altura?.let { "$it cm" } ?: "No proporcionada"

    println("""
        Datos registrados:
        - Nombre: $nombreValido
        - Edad: $edadValida
        - Altura: $alturaValida
    """.trimIndent())
}

// Ejercicio 7: Función con Parámetros por Defecto
fun imprimirDatosPersonales(
    nombre: String = "Desconocido",
    edad: Int = 0,
    ciudad: String = "No especificada"
) {
    println("Nombre: $nombre | Edad: $edad | Ciudad: $ciudad")
}

fun ejercicio7Llamada() {
    println("--- Ejercicio 7: Función con Parámetros por Defecto ---")
    print("Ingrese nombre (deje vacío para usar por defecto): ")
    val nombreInput = readlnOrNull().takeIf { !it.isNullOrBlank() }
    print("Ingrese edad (deje vacío para usar por defecto): ")
    val edadInput = readlnOrNull()?.toIntOrNull()
    print("Ingrese ciudad (deje vacío para usar por defecto): ")
    val ciudadInput = readlnOrNull().takeIf { !it.isNullOrBlank() }

    println("\nLlamada con datos ingresados o por defecto:")
    if (nombreInput != null && edadInput != null && ciudadInput != null) {
        imprimirDatosPersonales(nombreInput, edadInput, ciudadInput)
    } else {
        // Ejemplo de uso directo demostrando los valores por defecto
        imprimirDatosPersonales()
    }
}

// Ejercicio 8: Tabla de Multiplicar
fun ejercicio8TablaDeMultiplicar() {
    println("--- Ejercicio 8: Tabla de Multiplicar ---")
    print("Ingrese el número de la tabla: ")
    val num: Int = readlnOrNull()?.toIntOrNull() ?: 1

    println("Tabla de multiplicar del $num:")
    for (i in 1..10) {
        println("$num x $i = ${num * i}")
    }
}

// Ejercicio 9: Conversor de Temperatura (Con menú de selección)
fun ejercicio9ConversorDeTemperatura() {
    println("--- Ejercicio 9: Conversor de Temperatura ---")
    println("1. Celsius a Fahrenheit")
    println("2. Fahrenheit a Celsius")
    print("Seleccione una opción (1 o 2): ")
    val opcion = readlnOrNull()?.toIntOrNull() ?: 1

    if (opcion == 1) {
        print("Ingrese grados Celsius: ")
        val c = readlnOrNull()?.toDoubleOrNull() ?: 0.0
        val f = (c * 1.8) + 32
        println("$c °C equivalen a $f °F")
    } else {
        print("Ingrese grados Fahrenheit: ")
        val f = readlnOrNull()?.toDoubleOrNull() ?: 0.0
        val c = (f - 32) / 1.8
        println("$f °F equivalen a $c °C")
    }
}

// Ejercicio 10: Resumen Final (Integrador)
fun ejercicio10ResumenFinalIntegrador() {
    println("--- Ejercicio 10: Resumen Final (Integrador) ---")
    print("Ingrese nombre: ")
    val nombre = readlnOrNull().orEmpty().ifBlank { "Usuario" }
    print("Ingrese edad: ")
    val edad = readlnOrNull()?.toIntOrNull() ?: 0
    print("Ingrese ciudad: ")
    val ciudad = readlnOrNull().orEmpty().ifBlank { "Desconocida" }

    val categoriaEdad = when (edad) {
        in 0..12 -> "Niño"
        in 13..17 -> "Adolescente"
        in 18..59 -> "Adulto"
        in 60..120 -> "Adulto Mayor"
        else -> "Desconocido"
    }

    val mensajePersonalizado = when (categoriaEdad) {
        "Niño" -> "¡Sigue explorando y aprendiendo!"
        "Adolescente" -> "Sigue desarrollando tus habilidades tecnológicas."
        "Adulto" -> "Sigue construyendo grandes proyectos profesionales."
        "Adulto Mayor" -> "Tu experiencia y sabiduría son invaluables."
        else -> "Bienvenido al sistema."
    }

    println("\n================ RESUMEN DEL USUARIO ================")
    println("Nombre: $nombre")
    println("Edad: $edad ($categoriaEdad)")
    println("Ciudad: $ciudad")
    println("Mensaje: $mensajePersonalizado")
    println("====================================================")
}