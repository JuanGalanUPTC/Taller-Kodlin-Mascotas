package persistencia

import java.io.File
import model.Usuario

object ArchivoUsuarios {
    private const val FILE_PATH = "C:\\Users\\Juan Esteban\\IdeaProjects\\TallerKotlin\\src\\persistence\\users.txt"

    fun cargar(): MutableList<Usuario> {
        val file = File(FILE_PATH)
        if (!file.exists()) file.createNewFile()
        val lista = mutableListOf<Usuario>()
        file.forEachLine { line ->
            Usuario.fromLine(line.trim())?.let { lista.add(it) }
        }
        return lista
    }

    fun guardar(lista: List<Usuario>) {
        File(FILE_PATH).printWriter().use { out ->
            lista.forEach { out.println(it.toString()) }
        }
    }
}
