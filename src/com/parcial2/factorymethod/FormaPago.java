package com.parcial2.factorymethod;
public abstract class FormaPago {
    public abstract boolean procesarPago(double monto);
    public abstract String obtenerDescripcion();
}