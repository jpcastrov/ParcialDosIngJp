package com.parcial2.factorymethod;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== SISTEMA DE PEDIDOS (Factory Method) =====");
        System.out.print("Ingrese nombre del cliente: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese cédula del cliente: ");
        String cedula = sc.nextLine();
        Cliente cliente = new Cliente(cedula, nombre);
        System.out.println("\nSeleccione forma de pago:");
        System.out.println("1. Tarjeta de crédito");
        System.out.println("2. Efectivo");
        System.out.print("Opción: ");
        int opPago = sc.nextInt();
        sc.nextLine();
        FormaPago formaPago;
        if (opPago == 1) {
            System.out.print("Número de tarjeta: ");
            String numTarjeta = sc.nextLine();
            System.out.print("Fecha de expiración (MM/AA): ");
            String fecha = sc.nextLine();
            formaPago = new TarjetaCredito(numTarjeta, fecha);
        } else {
            formaPago = new Efectivo();
        }
        Pedido pedido = new Pedido(cliente, formaPago);
        boolean continuar = true;
        int contador = 1;
        while (continuar) {
            System.out.println("\nSeleccione producto a agregar:");
            System.out.println("1. Cámara");
            System.out.println("2. Impresión");
            System.out.println("3. Finalizar pedido");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1:
                    System.out.print("Marca de la cámara: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo de la cámara: ");
                    String modelo = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();
                    CreadorProducto creadorCam = new CreadorCamara(contador++, marca, modelo, precio);
                    pedido.agregarProducto(creadorCam.crearProducto());
                    break;
                case 2:
                    System.out.print("Color de la impresión: ");
                    String color = sc.nextLine();
                    System.out.print("Precio por foto: ");
                    double precioFoto = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("¿Cuántas fotos desea agregar? ");
                    int cant = sc.nextInt();
                    sc.nextLine();
                    String[] archivos = new String[cant];
                    for (int i = 0; i < cant; i++) {
                        System.out.print("Nombre del archivo " + (i + 1) + ": ");
                        archivos[i] = sc.nextLine();
                    }
                    CreadorProducto creadorImp = new CreadorImpresion(contador++, color, precioFoto, archivos);
                    pedido.agregarProducto(creadorImp.crearProducto());
                    break;
                case 3:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        System.out.println("\n=== FACTURANDO PEDIDO ===");
        pedido.facturar();
        System.out.println("\n=== DETALLES DE PRODUCTOS ===");
        pedido.mostrarProductos();
        for (Producto p : pedido.getProductos()) {
            if (p instanceof Impresion) {
                System.out.println("\nImprimiendo fotos del producto #" + p.getNumero() + "...");
                ((Impresion) p).imprimirTodas();
            }
        }
        System.out.println("\nGracias por su compra, " + cliente.getNombre() + "!");
        System.out.println("==============================================");
    }
}