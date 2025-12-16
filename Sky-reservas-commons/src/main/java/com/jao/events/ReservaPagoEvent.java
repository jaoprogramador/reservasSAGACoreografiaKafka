package com.jao.events;

public record ReservaPagoEvent 
	(String reservaCodigo, boolean pagoCompletado, long totalMonto) {
}
