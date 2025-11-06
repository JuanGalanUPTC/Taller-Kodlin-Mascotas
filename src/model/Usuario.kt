package model

data class Usuario(
    val username: String,
    var password: String,
    var securityQuestion: String,
    var securityAnswer: String
) {
    // Para guardar en archivo TXT
    override fun toString(): String {
        return "$username,$password,${securityQuestion.replace(",", ";;")},${securityAnswer.replace(",", ";;")}"
    }

    companion object {
        // Para cargar desde línea de texto
        fun fromLine(line: String): Usuario? {
            val parts = line.split(",")
            if (parts.size < 4) return null
            val username = parts[0]
            val password = parts[1]
            val question = parts[2].replace(";;", ",")
            val answer = parts.subList(3, parts.size).joinToString(",").replace(";;", ",")
            return Usuario(username, password, question, answer)
        }
    }
}
