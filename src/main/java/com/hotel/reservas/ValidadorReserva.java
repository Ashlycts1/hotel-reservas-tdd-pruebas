package com.hotel.reservas;

import java.time.LocalDate;

public class ValidadorReserva {

    public String validar(SolicitudReserva solicitud, LocalDate hoy) {
        if (solicitud.cliente().isBlank()) {
            return "Debe ingresar los datos requeridos";
        }
        return "";
    }
}