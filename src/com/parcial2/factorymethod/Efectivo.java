package com.parcial2.factorymethod;
public class Efectivo extends FormaPago {
    public boolean procesarPago(double monto) {
        System.out.printf("Pago en efectivo por $%.2f%n", monto); return true;
    }
    public String obtenerDescripcion() { return "Efectivo"; }
}