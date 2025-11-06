package model

data class Mascota(
    var id: Int,
    var nombre: String,
    var especie: String,
    var raza: String,
    var edad: Int,
    var propietarioId: Int
) {
    override fun toString(): String {
        return "$id,$nombre,$especie,$raza,$edad,$propietarioId"
    }

    companion object {
        fun fromLine(line: String): Mascota? {
            val parts = line.split(",")
            if (parts.size != 6) return null
            return Mascota(
                id = parts[0].toInt(),
                nombre = parts[1],
                especie = parts[2],
                raza = parts[3],
                edad = parts[4].toInt(),
                propietarioId = parts[5].toInt()
            )
        }
    }
}
