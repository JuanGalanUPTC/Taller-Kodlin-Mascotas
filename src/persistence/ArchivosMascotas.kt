package persistencia

import java.io.File
import model.Mascota

object ArchivoMascotas {
    private const val FILE_PATH = "C:\\Users\\Juan Esteban\\IdeaProjects\\TallerKotlin\\src\\persistence\\mascotas.txt"

    fun cargar(): MutableList<Mascota> {
        val file = File(FILE_PATH)
        if (!file.exists()) file.createNewFile()
        val lista = mutableListOf<Mascota>()
        file.forEachLine { line ->
            Mascota.fromLine(line.trim())?.let { lista.add(it) }
        }
        lista.sortBy { it.id }
        return lista
    }

    fun guardar(lista: List<Mascota>) {
        File(FILE_PATH).printWriter().use { out ->
            lista.forEach { out.println(it.toString()) }
        }
    }
}
