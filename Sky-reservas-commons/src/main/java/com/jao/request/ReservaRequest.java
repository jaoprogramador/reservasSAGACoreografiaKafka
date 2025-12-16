package com.jao.request;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

public record ReservaRequest (Long id,String reservaCodigo,String estado,String destino,
		String usuarioId,String nombre, String apellidos, Instant fechaViaje, Double totalMonto,
		List<String>  asientoIds,Instant fechaCreacion) {

}

