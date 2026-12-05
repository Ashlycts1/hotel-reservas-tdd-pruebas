package com.hotel.reservas;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class ValidadorReserva {

    public String validar(SolicitudReserva solicitud, LocalDate hoy) {
        if (hayCamposVacios(solicitud)) {
            return Mensaje.VACIO.getTexto();
        }
        if (!habitacionValida(solicitud.habitacion())) {
            return Mensaje.HABITACION.getTexto();
        }
        if (!nombreValido(solicitud.cliente())) {
            return Mensaje.NOMBRE.getTexto();
        }
        if (!fechaValida(solicitud.fecha(), hoy)) {
            return Mensaje.FECHA.getTexto();
        }
        return Mensaje.EXITO.getTexto();
    }

    private boolean hayCamposVacios(SolicitudReserva s) {
        return s.habitacion().isBlank() || s.cliente().isBlank() || s.fecha().isBlank();
    }

    private boolean habitacionValida(String habitacion) {
        return habitacion.matches("[123]\\d{2}");
    }

    private boolean nombreValido(String cliente) {
        return cliente.chars().filter(Character::isLetter).count() >= 4;
    }

    private boolean fechaValida(String texto, LocalDate hoy) {
        try {
            return LocalDate.parse(texto).isAfter(hoy);
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}