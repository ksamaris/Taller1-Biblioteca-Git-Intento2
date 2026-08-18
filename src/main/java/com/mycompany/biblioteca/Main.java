package com.mycompany.biblioteca;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<Cliente> clientes = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // Aquí irá el menú (Fase 8)
    }

    static void crearCliente() {
        System.out.println("=== CREAR CLIENTE ===");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Apellido: ");
        String apellido = sc.nextLine();

        System.out.print("Documento: ");
        String documento = sc.nextLine();

        System.out.print("Edad: ");
        int edad = Integer.parseInt(sc.nextLine());

        System.out.print("Código del cliente: ");
        int codigoCliente = Integer.parseInt(sc.nextLine());

        Cliente cliente = new Cliente(
                nombre,
                apellido,
                documento,
                edad,
                codigoCliente
        );

        clientes.add(cliente);

        System.out.println("Cliente creado correctamente.");
    }

    static void listarClientes() {
        System.out.println("=== LISTA DE CLIENTES ===");

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }

        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }
    }

    static void buscarCliente() {
        System.out.println("=== BUSCAR CLIENTE ===");

        System.out.print("Ingrese el documento del cliente: ");
        String documento = sc.nextLine();

        for (Cliente cliente : clientes) {
            if (cliente.getDocumento().equals(documento)) {
                System.out.println("Cliente encontrado:");
                System.out.println(cliente);
                return;
            }
        }

        System.out.println("Cliente no encontrado.");
    }

    static void actualizarCliente() {
        System.out.println("=== ACTUALIZAR CLIENTE ===");

        System.out.print("Ingrese el documento del cliente a actualizar: ");
        String documento = sc.nextLine();

        for (Cliente cliente : clientes) {
            if (cliente.getDocumento().equals(documento)) {

                System.out.print("Nuevo nombre: ");
                cliente.setNombre(sc.nextLine());

                System.out.print("Nuevo apellido: ");
                cliente.setApellido(sc.nextLine());

                System.out.print("Nueva edad: ");
                cliente.setEdad(Integer.parseInt(sc.nextLine()));

                System.out.print("Nuevo código de cliente: ");
                cliente.setCodigoCliente(Integer.parseInt(sc.nextLine()));

                System.out.println("Cliente actualizado correctamente.");
                return;
            }
        }

        System.out.println("Cliente no encontrado.");
    }

    static void eliminarCliente() {
        System.out.println("=== ELIMINAR CLIENTE ===");

        System.out.print("Ingrese el documento del cliente a eliminar: ");
        String documento = sc.nextLine();

        for (Cliente cliente : clientes) {
            if (cliente.getDocumento().equals(documento)) {
                clientes.remove(cliente);
                System.out.println("Cliente eliminado correctamente.");
                return;
            }
        }

        System.out.println("Cliente no encontrado.");
    }

}
