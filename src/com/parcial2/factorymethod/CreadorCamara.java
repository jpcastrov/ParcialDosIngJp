package com.parcial2.factorymethod;
public class CreadorCamara extends CreadorProducto {
    private int numero; private String marca, modelo; private double precio;
    public CreadorCamara(int numero, String marca, String modelo, double precio) {
        this.numero = numero; this.marca = marca; this.modelo = modelo; this.precio = precio;
    }
    public Producto crearProducto() { return new Camara(numero, marca, modelo, precio); }
}