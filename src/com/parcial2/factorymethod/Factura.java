package com.parcial2.factorymethod;
import java.util.Date;
public class Factura {
    private Cliente cliente; private double total; private Date fecha = new Date();
    public Factura(Cliente cliente, double total) { this.cliente = cliente; this.total = total; }
    public void generar() {
        System.out.println("===== FACTURA =====");
        System.out.println("Cliente: " + cliente.getNombre() + " (" + cliente.getCedula() + ")");
        System.out.printf("Total: $%.2f%n", total);
        System.out.println("Fecha: " + fecha);
    }
}