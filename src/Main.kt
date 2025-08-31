fun main() {
    val transportes = mutableListOf<TransporteCarga>()

    while (true) {
        println("\n--- Menú Principal ---")
        println("1. Registrar un vehículo")
        println("2. Ver arriendos registrados")
        println("3. Salir")
        print("Seleccione una opción: ")
        val opcion = readLine()?.toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                println("\n--- Registro de transporte ---")
                println("Seleccione tipo (1=Camión, 2=Camioneta, 3=Dron): ")
                val tipo = readLine()?.toIntOrNull() ?: continue

                print("Ingrese marca: ")
                val marca = readLine().orEmpty()

                print("Ingrese modelo: ")
                val modelo = readLine().orEmpty()

                print("Ingrese patente/ID: ")
                val patente = readLine().orEmpty()

                print("Ingrese capacidad (kg): ")
                val capacidad = readLine()?.toIntOrNull() ?: 0

                print("Ingrese Dias de arriendo: ")
                val precio = readLine()?.toIntOrNull() ?: 0

                val resultado = runCatching {
                    if (patente.isBlank()) throw IllegalArgumentException(" La patente no puede estar vacía")
                    if (capacidad <= 0) throw IllegalArgumentException(" La capacidad debe ser mayor que 0")
                    if (precio <= 0) throw IllegalArgumentException(" El precio debe ser mayor que 0")

                    when (tipo) {
                        1 -> Camion(marca, modelo, patente, capacidad, precio)
                        2 -> Camioneta(marca, modelo, patente, capacidad, precio)
                        3 -> Dron(marca, modelo, capacidad, precio)
                        else -> throw IllegalArgumentException(" Tipo inválido")
                    }
                }

                resultado.onSuccess { transporte ->
                    println(" Transporte registrado correctamente.")
                    transportes.add(transporte)
                }.onFailure { error ->
                    println(" Error: ${error.message}")
                }
            }

            2 -> {
                if (transportes.isEmpty()) {
                    println(" No hay vehículos registrados todavía.")
                } else {
                    println("\n--- Arriendos registrados ---")
                    transportes.forEach { t ->
                        println(t.descripcion())

                        try {
                            val costo = t.precioRenta()
                            println("💰 Costo de envío: $costo CLP")
                        } catch (e: Exception) {
                            println("⚠️ Error en el cálculo: ${e.message}")
                        }
                        println("---------------------------------------------------")
                    }
                }
            }

            3 -> {
                println(" Saliendo del sistema...")
                break
            }

            else -> println(" Opción inválida, intente de nuevo.")
        }
    }
}

