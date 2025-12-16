package com.jao.response;

import com.jao.enums.EstadoReserva;

public record ReservaResponse(String reservaId,EstadoReserva estado) {
}
