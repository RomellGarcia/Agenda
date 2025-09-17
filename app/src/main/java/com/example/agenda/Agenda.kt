package com.example.agenda

class Agenda {
    private val contactos = mutableListOf<Contacto>()

    fun agregarContacto() {
        print("Ingresa el nombre del contacto: ")
        val nombre = readln();
        print("Ingresa el numero de telefono: ")
        val telefono = readln();
        contactos.add(Contacto(nombre, telefono))
        println("Contacto agregado")
    }

    fun mostrarTodosLosContactos() {
        if (contactos.isEmpty()) {
            println("\nNo hay contactos en la agenda.")
        } else {
            println("\nLista de Contactos:")
            for (contacto in contactos) {
                println("Nombre: ${contacto.nombre} - Telefono: ${contacto.telefono}")
            }
        }
    }

    fun buscarContacto(nombre: String): Contacto? {
        for (contacto in contactos) {
            if (contacto.nombre.equals(nombre, ignoreCase = true)) {
                return contacto
            }
        }
        return null
    }
}