package com.jao.events;

public record BusAsientoReservadoEvent (String reservaCodigo, boolean reservado, long cantidad) {

}
