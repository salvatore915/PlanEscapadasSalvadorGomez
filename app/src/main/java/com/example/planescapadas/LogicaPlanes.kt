package com.example.planescapadas

object LogicaPlanes {
    fun esValido(titulo: String, ciudad: String): Boolean {
        //el titulo necesita al menos 3 letras o mas y la ciudad no puede estar vacia
        return titulo.trim().length >= 3 && ciudad.isNotBlank()
    }

    fun filtrar(planes: List<Plan>, consulta: String): List<Plan> {
        //buscar por titulo o ciudad, sin importar mayusculas ni espacios en los extremos
        val texto = consulta.trim()
        if (texto.isEmpty()) return planes
        return planes.filter {
            it.titulo.contains(texto, ignoreCase = true) || it.ciudad.contains(texto, ignoreCase = true)
        }
    }
}
 