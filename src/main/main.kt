package main

import control.UsuarioController
import control.PropietarioController
import control.MascotaController
import java.util.Scanner
import kotlin.system.exitProcess

fun main() {
    val sc = Scanner(System.`in`)
    println("=== SISTEMA DE GESTIÓN DE MASCOTAS ===")

    while (true) {
        println("\n1. Registrar nuevo usuario")
        println("2. Iniciar sesión")
        println("0. Salir")
        print("Opción: ")
        when (sc.nextLine().trim()) {
            "1" -> registrarUsuario(sc)
            "2" -> {
                val user = iniciarSesion(sc)
                if (user != null) {
                    menuPrincipal(sc)
                }
            }
            "0" -> {
                println("Saliendo del sistema.")
                exitProcess(0)
            }
            else -> println("Opción inválida.")
        }
    }
}

fun registrarUsuario(sc: Scanner) {
    print("Nombre de usuario: ")
    val username = sc.nextLine()
    print("Contraseña: ")
    val password = sc.nextLine()
    print("Pregunta de seguridad: ")
    val pregunta = sc.nextLine()
    print("Respuesta: ")
    val respuesta = sc.nextLine()
    UsuarioController.agregarUsuario(username, password, pregunta, respuesta)
}

fun iniciarSesion(sc: Scanner): Any? {
    print("Usuario: ")
    val username = sc.nextLine()
    print("Contraseña: ")
    val password = sc.nextLine()
    return UsuarioController.login(username, password)
}

fun menuPrincipal(sc: Scanner) {
    while (true) {
        println("\n===== MENÚ PRINCIPAL =====")
        println("1. Gestión de usuarios")
        println("2. Propietarios")
        println("3. Mascotas")
        println("0. Cerrar sesión")
        print("Opción: ")
        when (sc.nextLine().trim()) {
            "1" -> menuUsuarios(sc)
            "2" -> menuPropietarios(sc)
            "3" -> menuMascotas(sc)
            "0" -> {
                println("Sesión cerrada.")
                return
            }
            else -> println("Opción inválida.")
        }
    }
}

fun menuUsuarios(sc: Scanner) {
    while (true) {
        println("\n--- GESTIÓN DE USUARIOS ---")
        println("1. Listar usuarios")
        println("2. Cambiar contraseña")
        println("3. Eliminar usuario")
        println("0. Volver")
        print("Opción: ")
        when (sc.nextLine().trim()) {
            "1" -> UsuarioController.listarUsuarios()
            "2" -> {
                print("Usuario: ")
                val u = sc.nextLine()
                print("Respuesta de seguridad: ")
                val r = sc.nextLine()
                print("Nueva contraseña: ")
                val n = sc.nextLine()
                UsuarioController.actualizarContrasena(u, r, n)
            }
            "3" -> {
                print("Usuario a eliminar: ")
                val u = sc.nextLine()
                UsuarioController.eliminarUsuario(u)
            }
            "0" -> return
            else -> println("Opción inválida.")
        }
    }
}

fun menuPropietarios(sc: Scanner) {
    while (true) {
        println("\n--- GESTIÓN DE PROPIETARIOS ---")
        println("1. Agregar propietario")
        println("2. Listar propietarios")
        println("3. Actualizar propietario")
        println("4. Eliminar propietario")
        println("0. Volver")
        print("Opción: ")
        when (sc.nextLine().trim()) {
            "1" -> {
                print("Nombre: ")
                val n = sc.nextLine()
                print("Teléfono: ")
                val t = sc.nextLine()
                print("Dirección: ")
                val d = sc.nextLine()
                PropietarioController.agregar(n, t, d)
            }
            "2" -> PropietarioController.listar()
            "3" -> {
                print("ID propietario: ")
                val id = sc.nextLine().toIntOrNull() ?: -1
                print("Nuevo nombre (ENTER para mantener): ")
                val n = sc.nextLine()
                print("Nuevo teléfono (ENTER para mantener): ")
                val t = sc.nextLine()
                print("Nueva dirección (ENTER para mantener): ")
                val d = sc.nextLine()
                PropietarioController.actualizar(
                    id,
                    if (n.isBlank()) null else n,
                    if (t.isBlank()) null else t,
                    if (d.isBlank()) null else d
                )
            }
            "4" -> {
                print("ID propietario: ")
                val id = sc.nextLine().toIntOrNull() ?: -1
                PropietarioController.eliminar(id)
            }
            "0" -> return
            else -> println("Opción inválida.")
        }
    }
}

fun menuMascotas(sc: Scanner) {
    while (true) {
        println("\n--- GESTIÓN DE MASCOTAS ---")
        println("1. Agregar mascota")
        println("2. Listar mascotas")
        println("3. Buscar mascota")
        println("4. Actualizar mascota")
        println("5. Eliminar mascota")
        println("0. Volver")
        print("Opción: ")
        when (sc.nextLine().trim()) {
            "1" -> {
                print("Nombre: ")
                val n = sc.nextLine()
                print("Especie: ")
                val e = sc.nextLine()
                print("Raza: ")
                val r = sc.nextLine()
                print("Edad: ")
                val edad = sc.nextLine().toIntOrNull() ?: 0
                print("ID del propietario: ")
                val pid = sc.nextLine().toIntOrNull() ?: -1
                if (!control.PropietarioController.existe(pid)) {
                    println("El propietario no existe. Registre uno primero.")
                } else {
                    MascotaController.agregar(n, e, r, edad, pid)
                }
            }
            "2" -> MascotaController.listar()
            "3" -> {
                print("ID de la mascota: ")
                val id = sc.nextLine().toIntOrNull() ?: -1
                MascotaController.buscar(id)
            }
            "4" -> {
                print("ID de la mascota: ")
                val id = sc.nextLine().toIntOrNull() ?: -1
                print("Nuevo nombre (ENTER para mantener): ")
                val n = sc.nextLine()
                print("Nueva especie (ENTER para mantener): ")
                val e = sc.nextLine()
                print("Nueva raza (ENTER para mantener): ")
                val r = sc.nextLine()
                print("Nueva edad (ENTER para mantener): ")
                val ed = sc.nextLine()
                print("Nuevo ID de propietario (ENTER para mantener): ")
                val pid = sc.nextLine()

                MascotaController.actualizar(
                    id,
                    if (n.isBlank()) null else n,
                    if (e.isBlank()) null else e,
                    if (r.isBlank()) null else r,
                    if (ed.isBlank()) null else ed.toIntOrNull(),
                    if (pid.isBlank()) null else pid.toIntOrNull()
                )
            }
            "5" -> {
                print("ID de la mascota: ")
                val id = sc.nextLine().toIntOrNull() ?: -1
                MascotaController.eliminar(id)
            }
            "0" -> return
            else -> println("Opción inválida.")
        }
    }
}
