package com.parcial2.factorymethod;
import java.util.*;
public class Impresion extends Producto {
    private String color; private List<Foto> fotos = new ArrayList<>(); private double precioPorFoto;
    public Impresion(int numero, String color, double precioPorFoto) {
        super(numero); this.color = color; this.precioPorFoto = precioPorFoto;
    }
    public void agregarFoto(Foto f) { fotos.add(f); }
    public double getPrecio() { return fotos.size() * precioPorFoto; }
    public void mostrarDetalles() {
        System.out.printf("Impresión [%d]: color=%s, fotos=%d, total=$%.2f%n", numero, color, fotos.size(), getPrecio());
    }
    public void imprimirTodas() { for (Foto f : fotos) f.print(); }
}