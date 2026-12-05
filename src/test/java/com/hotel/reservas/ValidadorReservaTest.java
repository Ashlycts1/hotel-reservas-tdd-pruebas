package com.hotel.reservas;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidadorReservaTest {

    private static final LocalDate HOY = LocalDate.of(2026, 12, 4);
    private final ValidadorReserva validador = new ValidadorReserva();

    @Test
    void test1_clienteEnBlanco_pideDatosRequeridos() {
        SolicitudReserva s = new SolicitudReserva("205", "", "2026-12-20");
        assertEquals("Debe ingresar los datos requeridos", validador.validar(s, HOY));
    }
    @Test
    void test2_habitacionConLetra_esInvalida() {
        SolicitudReserva s = new SolicitudReserva("1A5", "Maria", "2026-12-20");
        assertEquals("Ingrese una habitación valida", validador.validar(s, HOY));
    }
    @Test
    void test3_nombreConTresLetras_esInvalido() {
        SolicitudReserva s = new SolicitudReserva("205", "Li2o", "2026-12-20");
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres",
                validador.validar(s, HOY));
    }
    @Test
    void test4_fechaPasada_esInvalida() {
        SolicitudReserva s = new SolicitudReserva("205", "Maria", "2026-12-03");
        assertEquals("Debe ingresar una fecha valida", validador.validar(s, HOY));
    }
    @Test
    void test5_datosCorrectos_registroExitoso() {
        SolicitudReserva s = new SolicitudReserva("305", "Maria", "2026-12-20");
        assertEquals("El registro ha sido exitoso", validador.validar(s, HOY));
    }
}