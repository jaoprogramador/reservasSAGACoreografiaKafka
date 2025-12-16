package com.jao.utils.mapper;

import com.jao.entity.Reserva;
import com.jao.response.ReservaResponse;

public class EntityToReservaResponseMapper {
	 public static ReservaResponse map(Reserva reserva) {
	        return new ReservaResponse(reserva.getReservaCodigo(),
	        		reserva.getEstado());
	    }
}
