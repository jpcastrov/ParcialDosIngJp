package com.parcial2.factorymethod;
public abstract class Producto {
    protected int numero;
    public Producto(int numero) { this.numero = numero; }
    public int getNumero() { return numero; }
    public abstract double getPrecio();
    public abstract void mostrarDetalles();
}