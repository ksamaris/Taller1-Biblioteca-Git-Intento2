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

}
