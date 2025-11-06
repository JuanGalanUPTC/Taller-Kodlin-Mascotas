package control

import model.Usuario
import persistencia.ArchivoUsuarios

object UsuarioController {

    fun agregarUsuario(username: String, password: String, pregunta: String, respuesta: String): Boolean {
        val usuarios = ArchivoUsuarios.cargar()
        if (usuarios.any { it.username.equals(username, ignoreCase = true) }) {
            println("El usuario ya existe.")
            return false
        }
        usuarios.add(Usuario(username, password, pregunta, respuesta))
        ArchivoUsuarios.guardar(usuarios)
        println("Usuario creado correctamente.")
        return true
    }

    fun login(username: String, password: String): Usuario? {
        val usuarios = ArchivoUsuarios.cargar()
        val user = usuarios.find { it.username.equals(username, true) && it.password == password }
        if (user == null) {
            println("Usuario o contraseña incorrectos.")
            return null
        }
        println(" Bienvenido ${user.username}")
        return user
    }

    fun listarUsuarios() {
        val usuarios = ArchivoUsuarios.cargar()
        if (usuarios.isEmpty()) println("No hay usuarios registrados.")
        else usuarios.forEach { println("${it.username} - Pregunta: ${it.securityQuestion}") }
    }

    fun actualizarContrasena(username: String, respuesta: String, nuevaContrasena: String) {
        val usuarios = ArchivoUsuarios.cargar()
        val user = usuarios.find { it.username.equals(username, true) }
        if (user == null) {
            println("Usuario no encontrado.")
            return
        }
        if (user.securityAnswer != respuesta) {
            println("Respuesta de seguridad incorrecta.")
            return
        }
        user.password = nuevaContrasena
        ArchivoUsuarios.guardar(usuarios)
        println("Contraseña actualizada correctamente.")
    }

    fun eliminarUsuario(username: String) {
        val usuarios = ArchivoUsuarios.cargar()
        val eliminado = usuarios.removeIf { it.username.equals(username, true) }
        if (eliminado) {
            ArchivoUsuarios.guardar(usuarios)
            println("Usuario eliminado.")
        } else {
            println("No se encontró el usuario.")
        }
    }
}
