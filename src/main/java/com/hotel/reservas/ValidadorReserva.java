package com.hotel.reservas;

import java.time.LocalDate;

public class ValidadorReserva {

    public String validar(SolicitudReserva solicitud, LocalDate hoy) {
        if (hayVacios(solicitud)) {
            return Mensaje.VACIO.getTexto();
        }
        if (!habitacionValida(solicitud.habitacion())) {
            return Mensaje.HABITACION.getTexto();
        }
        if (solicitud.cliente().chars().filter(Character::isLetter).count() < 4) {
            return Mensaje.NOMBRE.getTexto();
        }
        return "";
    }

    private boolean hayVacios(SolicitudReserva s) {
        return s.habitacion().isBlank() || s.cliente().isBlank() || s.fecha().isBlank();
    }

    private boolean habitacionValida(String habitacion) {
        return habitacion.matches("[123]\\d{2}");
    }
}