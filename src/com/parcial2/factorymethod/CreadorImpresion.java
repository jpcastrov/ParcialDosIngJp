package com.parcial2.factorymethod;
public class CreadorImpresion extends CreadorProducto {
    private int numero; private String color; private double precioPorFoto; private String[] archivosFotos;
    public CreadorImpresion(int numero, String color, double precioPorFoto, String[] archivosFotos) {
        this.numero = numero; this.color = color; this.precioPorFoto = precioPorFoto; this.archivosFotos = archivosFotos;
    }
    public Producto crearProducto() {
        Impresion imp = new Impresion(numero, color, precioPorFoto);
        if (archivosFotos != null) for (String f : archivosFotos) imp.agregarFoto(new Foto(f));
        return imp;
    }
}