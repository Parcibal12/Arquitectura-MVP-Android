package com.example.layouts2
class CitaPresenter(
    private val model: CitaModel
) : CitaContract.Presenter {

    private var view: CitaContract.View? = null

    override fun attachView(view: CitaContract.View) {
        this.view = view
    }

    override fun detachView() {
        this.view = null
    }

    override fun onNuevaCitaClicked() {
        val nuevaCita = model.getNuevaCita()

        view?.mostrarCita(nuevaCita)
    }
}