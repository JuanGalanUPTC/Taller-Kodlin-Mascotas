package control

import model.Propietario
import persistencia.ArchivoPropietarios

object PropietarioController {

    private fun buscarPorId(id: Int, lista: List<Propietario>): Int {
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

    fun agregar(nombre: String, telefono: String, direccion: String) {
        val lista = ArchivoPropietarios.cargar()
        val nuevoId = if (lista.isEmpty()) 1 else lista.maxOf { it.id } + 1
        lista.add(Propietario(nuevoId, nombre, telefono, direccion))
        lista.sortBy { it.id }
        ArchivoPropietarios.guardar(lista)
        println("Propietario agregado con ID $nuevoId")
    }

    fun listar() {
        val lista = ArchivoPropietarios.cargar()
        if (lista.isEmpty()) println("No hay propietarios registrados.")
        else lista.forEach { println(it) }
    }

    fun actualizar(id: Int, nombre: String?, telefono: String?, direccion: String?) {
        val lista = ArchivoPropietarios.cargar()
        val idx = buscarPorId(id, lista)
        if (idx == -1) {
            println("Propietario no encontrado.")
            return
        }
        val p = lista[idx]
        if (!nombre.isNullOrBlank()) p.nombre = nombre
        if (!telefono.isNullOrBlank()) p.telefono = telefono
        if (!direccion.isNullOrBlank()) p.direccion = direccion
        ArchivoPropietarios.guardar(lista)
        println("Propietario actualizado correctamente.")
    }

    fun eliminar(id: Int) {
        val lista = ArchivoPropietarios.cargar()
        val idx = buscarPorId(id, lista)
        if (idx == -1) {
            println("No se encontró el propietario.")
            return
        }
        lista.removeAt(idx)
        ArchivoPropietarios.guardar(lista)
        println("Propietario eliminado.")
    }

    fun existe(id: Int): Boolean {
        val lista = ArchivoPropietarios.cargar()
        return buscarPorId(id, lista) != -1
    }
}
