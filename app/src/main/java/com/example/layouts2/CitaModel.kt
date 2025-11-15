package com.example.layouts2
class CitaModel {

    private val listaDeCitas = listOf(
        "El único modo de hacer un gran trabajo es amar lo que haces. - Steve Jobs",
        "La vida es lo que pasa mientras estás ocupado haciendo otros planes. - John Lennon",
        "He fallado una y otra vez en mi vida, y esa es la razón por la que tengo éxito. - Michael Jordan",
        "Pregúntate si lo que estás haciendo hoy te acerca al lugar en el que quieres estar mañana. - Walt Disney"
    )

    fun getNuevaCita(): String {
        return listaDeCitas.random()
    }
}