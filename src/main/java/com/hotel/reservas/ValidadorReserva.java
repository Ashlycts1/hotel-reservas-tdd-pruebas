package com.hotel.reservas;

import java.time.LocalDate;

public class ValidadorReserva {

    public String validar(SolicitudReserva solicitud, LocalDate hoy) {
        if (hayVacios(solicitud)) {
            return Mensaje.VACIO.getTexto();
        }
        return "";
    }

    private boolean hayVacios(SolicitudReserva s) {
        return s.habitacion().isBlank() || s.cliente().isBlank() || s.fecha().isBlank();
    }
}