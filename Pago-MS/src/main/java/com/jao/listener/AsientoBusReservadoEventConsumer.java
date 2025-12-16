package com.jao.listener;

import static com.jao.common.KafkaConfigProperties.BUS_ASIENTO_RESERVADO_EVENTS_TOPIC;
import static com.jao.common.KafkaConfigProperties.PAGO_GROUP;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.jao.events.BusAsientoReservadoEvent;
import com.jao.service.PagoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
@RequiredArgsConstructor
public class AsientoBusReservadoEventConsumer {
	private final PagoService pagoService;

	 @KafkaListener(topics = BUS_ASIENTO_RESERVADO_EVENTS_TOPIC, groupId = PAGO_GROUP)
	    public void consume(BusAsientoReservadoEvent event) {
	        try {
	            log.info("Consumido BusAsientoReservadoEvent para reservaCodigo: {} and event {}", event.reservaCodigo(), event);
	            if(event.reservado()) {
	            	pagoService.processPayment(event);
	            }else{
	                log.info("Omitiendo el procesamiento del pago debido a que la reserva de asiento falló para bookingId{}" , event.reservaCodigo());
	            }
	        } catch (Exception e) {
	            log.error("Error al procesar BusAsientoReservadoEvent para reservaCodigo {}: {}", event.reservaCodigo(), e.getMessage());
	        }
	    }
}
