package com.hotel.reservas;



import java.time.LocalDate;



public class ValidadorReserva {



    public String validar(SolicitudReserva solicitud, LocalDate hoy) {

        if (hayVacios(solicitud)) {

            return Mensaje.VACIO.getTexto();

        }

        if (!solicitud.habitacion().matches("[123]\\d{2}")) {

            return Mensaje.HABITACION.getTexto();

        }

        return "";

    }



    private boolean hayVacios(SolicitudReserva s) {

        return s.habitacion().isBlank() || s.cliente().isBlank() || s.fecha().isBlank();

    }

}