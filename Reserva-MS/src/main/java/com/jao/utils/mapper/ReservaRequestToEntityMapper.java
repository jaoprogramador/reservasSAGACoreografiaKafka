package com.jao.utils.mapper;

import java.util.List;
import java.util.UUID;

import com.jao.entity.Reserva;
import com.jao.enums.EstadoReserva;
import com.jao.request.ReservaRequest;

public class ReservaRequestToEntityMapper {
	public static Reserva map(ReservaRequest request) {
        var reservaCodigo = UUID.randomUUID().toString().split("-")[0];
        Reserva reserva = new Reserva();
        reserva.setReservaCodigo(reservaCodigo);
        reserva.setId(System.currentTimeMillis());
        reserva.setAsientoIds(List.of(request.asientoIds()+""));
        reserva.setUsuarioId(request.usuarioId());
        reserva.setNombre(request.nombre());
        reserva.setApellidos(request.apellidos());
        reserva.setEstado(EstadoReserva.CONFIRMED);
        reserva.setDestino(request.destino());
        reserva.setFechaCreacion(java.time.Instant.now());
        reserva.setFechaViaje(request.fechaViaje());
        reserva.setTotalMonto(request.totalMonto());
        //booking.setAmount(request.amount());
        return reserva;
    }

}
