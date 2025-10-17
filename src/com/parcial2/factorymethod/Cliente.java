package com.parcial2.factorymethod;
public class Cliente {
    private String cedula, nombre;
    public Cliente(String cedula, String nombre) { this.cedula = cedula; this.nombre = nombre; }
    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
}