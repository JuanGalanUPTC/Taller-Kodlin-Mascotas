package persistencia

import java.io.File
import model.Propietario


object ArchivoPropietarios {
    private const val FILE_PATH = "C:\\Users\\Juan Esteban\\IdeaProjects\\TallerKotlin\\src\\persistence\\propietarios.txt"

    fun cargar(): MutableList<Propietario> {
        val file = File(FILE_PATH)
        if (!file.exists()) file.createNewFile()
        val lista = mutableListOf<Propietario>()
        file.forEachLine { line ->
            Propietario.fromLine(line.trim())?.let { lista.add(it) }
        }
        lista.sortBy { it.id }
        return lista
    }

    fun guardar(lista: List<Propietario>) {
        File(FILE_PATH).printWriter().use { out ->
            lista.forEach { out.println(it.toString()) }
        }
    }
}
