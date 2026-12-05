package com.hotel.reservas;

public enum Mensaje {
    VACIO("Debe ingresar los datos requeridos"),
    HABITACION("Ingrese una habitación valida"),
    NOMBRE("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres"),
    FECHA("Debe ingresar una fecha valida"),
    EXITO("El registro ha sido exitoso");

    private final String texto;

    Mensaje(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }
}