package com.example.agenda

fun main()
{
    val miAgenda = Agenda()
    var opcion: Int

    do {
        println("\n Agenda")
        println("1. Aniadir nuevo contacto")
        println("2. Mostrar todos los contactos")
        println("3. Buscar contacto")
        println("4. Salir")
        print("Elige una opcion:")

        opcion = try
        {
            readln().toIntOrNull() ?: 0
        }
        catch (e: Exception)
        {
            0
        }

        when (opcion) {
            1 -> {
                miAgenda.agregarContacto()
            }
            2 -> {
                miAgenda.mostrarTodosLosContactos()
            }
            3 -> {
                print("Ingresa el nombre del contacto a buscar: ")
                val nombreABuscar = readln();
                val contactoEncontrado = miAgenda.buscarContacto(nombreABuscar)
                if (contactoEncontrado != null) {
                    println("Contacto encontrado:")
                    println("Nombre: ${contactoEncontrado.nombre}  Telefono: ${contactoEncontrado.telefono}")
                } else {
                    println("No se encontro el contacto.")
                }
            }
            4 -> {
                println("Saliendo del programa")
            }
            else -> {
                println("Opcion no valida.")
            }
        }
    } while (opcion != 4)
}