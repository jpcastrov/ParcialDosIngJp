package com.parcial2.factorymethod;
public class TarjetaCredito extends FormaPago {
    private String numeroTarjeta, fechaExp;
    public TarjetaCredito(String numeroTarjeta, String fechaExp) {
        this.numeroTarjeta = numeroTarjeta; this.fechaExp = fechaExp;
    }
    public boolean procesarPago(double monto) {
        System.out.printf("Pago con tarjeta %s por $%.2f (exp: %s)%n", numeroTarjeta, monto, fechaExp);
        return true;
    }
    public String obtenerDescripcion() { return "Tarjeta Crédito ****" + numeroTarjeta.substring(numeroTarjeta.length()-4); }
}