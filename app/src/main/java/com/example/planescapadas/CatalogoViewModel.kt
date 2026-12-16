package com.example.planescapadas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EstadoCatalogo(val datos: List<Plan> = emptyList(), val cargando: Boolean = false, val error: String? = null)

class CatalogoViewModel : ViewModel() {
    private val repo = CatalogoRepository()
    private val _estado = MutableStateFlow(EstadoCatalogo())
    val estado = _estado.asStateFlow()

    fun buscar(consulta: String) = viewModelScope.launch {
        //ponemos la carga y los datos y los errores anteriores quedan vacios
        _estado.value = EstadoCatalogo(cargando = true)
        try {
            val datos = repo.buscar(consulta, "demo")
            _estado.value = EstadoCatalogo(datos = datos)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            //hacemos que si falle se muestre un mensaje de error al terminar la carga
            _estado.value = EstadoCatalogo(error = "No se pudo cargar el catálogo")
        }
    }
}
