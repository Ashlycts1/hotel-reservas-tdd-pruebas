package com.hotel.reservas;

public enum Mensaje {
    VACIO("Debe ingresar los datos requeridos"),
    HABITACION("Ingrese una habitación valida");

    private final String texto;

    Mensaje(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }
}