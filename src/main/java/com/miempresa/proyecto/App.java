package com.miempresa.proyecto;

import com.miempresa.proyecto.dao.UsuarioDAO;
import com.miempresa.proyecto.modelo.Usuario;

import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner sc = new Scanner(System.in);
    private static final UsuarioDAO dao = new UsuarioDAO();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            switch (opcion) {
                case 1 -> insertarUsuario();
                case 2 -> listarUsuarios();
                case 3 -> actualizarUsuario();
                case 4 -> eliminarUsuario();
                case 5 -> buscarUsuario();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=== MENÚ USUARIOS ===");
        System.out.println("1. Insertar");
        System.out.println("2. Listar");
        System.out.println("3. Actualizar");
        System.out.println("4. Eliminar");
        System.out.println("5. Buscar por ID");
        System.out.println("0. Salir");
    }

    private static void insertarUsuario() {
        System.out.println("\n-- Insertar --");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Correo: ");
        String correo = sc.nextLine().trim();

        int id = dao.insertar(new Usuario(nombre, correo));
        if (id > 0) System.out.println("Insertado con ID: " + id);
        else System.out.println("No se pudo insertar (¿correo duplicado?).");
    }

    private static void listarUsuarios() {
        System.out.println("\n-- Listar --");
        List<Usuario> usuarios = dao.listar();
        if (usuarios.isEmpty()) System.out.println("No hay registros.");
        else usuarios.forEach(System.out::println);
    }

    private static void actualizarUsuario() {
        System.out.println("\n-- Actualizar --");
        int id = leerEntero("ID a actualizar: ");
        Usuario actual = dao.buscarPorId(id);
        if (actual == null) {
            System.out.println("No existe un usuario con ese ID.");
            return;
        }
        System.out.print("Nuevo nombre (" + actual.getNombre() + "): ");
        String nombre = sc.nextLine().trim();
        if (nombre.isEmpty()) nombre = actual.getNombre();

        System.out.print("Nuevo correo (" + actual.getCorreo() + "): ");
        String correo = sc.nextLine().trim();
        if (correo.isEmpty()) correo = actual.getCorreo();

        boolean ok = dao.actualizar(new Usuario(id, nombre, correo));
        System.out.println(ok ? "Actualizado." : "No se pudo actualizar.");
    }

    private static void eliminarUsuario() {
        System.out.println("\n-- Eliminar --");
        int id = leerEntero("ID a eliminar: ");
        boolean ok = dao.eliminar(id);
        System.out.println(ok ? "Eliminado." : "No se pudo eliminar.");
    }

    private static void buscarUsuario() {
        System.out.println("\n-- Buscar por ID --");
        int id = leerEntero("ID: ");
        Usuario u = dao.buscarPorId(id);
        System.out.println(u != null ? u : "No encontrado.");
    }

    private static int leerEntero(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }
}
