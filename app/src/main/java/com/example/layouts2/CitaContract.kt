package com.example.layouts2
interface CitaContract {


    interface View {
        fun mostrarCita(cita: String)
    }

    interface Presenter {
        fun attachView(view: View)
        fun detachView()
        fun onNuevaCitaClicked()
    }
}