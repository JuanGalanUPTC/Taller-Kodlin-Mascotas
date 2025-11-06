package model

data class Propietario(
    var id: Int,
    var nombre: String,
    var telefono: String,
    var direccion: String
) {
    override fun toString(): String {
        return "$id,$nombre,$telefono,${direccion.replace(",", ";;")}"
    }

    companion object {
        fun fromLine(line: String): Propietario? {
            val parts = line.split(",")
            if (parts.size < 4) return null
            val id = parts[0].toInt()
            val nombre = parts[1]
            val telefono = parts[2]
            val direccion = parts.subList(3, parts.size).joinToString(",").replace(";;", ",")
            return Propietario(id, nombre, telefono, direccion)
        }
    }
}
