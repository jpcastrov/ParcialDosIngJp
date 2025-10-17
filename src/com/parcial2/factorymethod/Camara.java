package com.parcial2.factorymethod;
public class Camara extends Producto {
    private String marca, modelo; private double precio;
    public Camara(int numero, String marca, String modelo, double precio) {
        super(numero); this.marca = marca; this.modelo = modelo; this.precio = precio;
    }
    public double getPrecio() { return precio; }
    public void mostrarDetalles() {
        System.out.printf("Cámara [%d]: %s %s - Precio: $%.2f%n", numero, marca, modelo, precio);
    }
}