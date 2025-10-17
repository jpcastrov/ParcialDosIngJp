package com.parcial2.factorymethod;
import java.util.*;
public class Pedido {
    private Cliente cliente; private List<Producto> productos = new ArrayList<>(); private FormaPago formaPago; private Date fecha = new Date();
    public Pedido(Cliente cliente, FormaPago formaPago) { this.cliente = cliente; this.formaPago = formaPago; }
    public void agregarProducto(Producto p) { productos.add(p); }
    public double calcularTotal() { return productos.stream().mapToDouble(Producto::getPrecio).sum(); }
    public Factura facturar() {
        double total = calcularTotal();
        Factura f = new Factura(cliente, total);
        f.generar();
        formaPago.procesarPago(total);
        System.out.println("Forma de pago: " + formaPago.obtenerDescripcion());
        return f;
    }
    public List<Producto> getProductos() { return productos; }
    public void mostrarProductos() { for (Producto p : productos) p.mostrarDetalles(); }
}