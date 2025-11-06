package control

import model.Mascota
import persistencia.ArchivoMascotas

object MascotaController {

    private fun buscarPorId(id: Int, lista: List<Mascota>): Int {
        var low = 0
        var high = lista.size - 1
        while (low <= high) {
            val mid = (low + high) ushr 1
            when {
                lista[mid].id == id -> return mid
                lista[mid].id < id -> low = mid + 1
                else -> high = mid - 1
            }
        }
        return -1
    }

    fun agregar(nombre: String, especie: String, raza: String, edad: Int, propietarioId: Int) {
        val lista = ArchivoMascotas.cargar()
        val nuevoId = if (lista.isEmpty()) 1 else lista.maxOf { it.id } + 1
        lista.add(Mascota(nuevoId, nombre, especie, raza, edad, propietarioId))
        lista.sortBy { it.id }
        ArchivoMascotas.guardar(lista)
        println("Mascota agregada con ID $nuevoId")
    }

    fun listar() {
        val lista = ArchivoMascotas.cargar()
        if (lista.isEmpty()) println("No hay mascotas registradas.")
        else lista.forEach { println(it) }
    }

    fun buscar(id: Int) {
        val lista = ArchivoMascotas.cargar()
        val idx = buscarPorId(id, lista)
        if (idx == -1) println("No se encontró la mascota.")
        else println("Mascota encontrada: ${lista[idx]}")
    }

    fun actualizar(id: Int, nombre: String?, especie: String?, raza: String?, edad: Int?, propietarioId: Int?) {
        val lista = ArchivoMascotas.cargar()
        val idx = buscarPorId(id, lista)
        if (idx == -1) {
            println("Mascota no encontrada.")
            return
        }
        val m = lista[idx]
        if (!nombre.isNullOrBlank()) m.nombre = nombre
        if (!especie.isNullOrBlank()) m.especie = especie
        if (!raza.isNullOrBlank()) m.raza = raza
        if (edad != null) m.edad = edad
        if (propietarioId != null) m.propietarioId = propietarioId
        ArchivoMascotas.guardar(lista)
        println("Mascota actualizada correctamente.")
    }

    fun eliminar(id: Int) {
        val lista = ArchivoMascotas.cargar()
        val idx = buscarPorId(id, lista)
        if (idx == -1) {
            println("No se encontró la mascota.")
            return
        }
        lista.removeAt(idx)
        ArchivoMascotas.guardar(lista)
        println("Mascota eliminada.")
    }
}
