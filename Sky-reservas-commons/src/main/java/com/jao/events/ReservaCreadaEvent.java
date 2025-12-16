package com.jao.events;

import java.time.Instant;
import java.util.List;

import com.jao.enums.EstadoReserva;

public record ReservaCreadaEvent (String reservaCodigo,EstadoReserva estado,String destino,
		String usuarioId,String nombre, String apellidos, Instant fechaViaje,Double totalMonto,
		String rutaId,
		List<String> asientoIds ,Instant fechaCreacion){

}
