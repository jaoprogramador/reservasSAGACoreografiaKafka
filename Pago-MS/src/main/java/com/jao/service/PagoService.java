package com.jao.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.jao.common.KafkaConfigProperties;
import com.jao.events.BusAsientoReservadoEvent;
import com.jao.events.ReservaPagoEvent;
import com.jao.exception.PagoServiceException;
import com.jao.messaging.PagoEventsProducer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PagoService {
	private final KafkaTemplate<String, Object> kafkaTemplate;

    @Autowired
    private PagoEventsProducer eventsProducer;
    
    public void processPayment(BusAsientoReservadoEvent event) {

        try {
            log.info("PagoService::Procesando el pago para el reservaCodigo: {}", event.reservaCodigo());

            // Simulate payment failure scenario
            if (event.cantidad() > 2000) {
                log.info("EL pago excede el límite para el reservaCodigo: {}", event.reservaCodigo());
                // failure events
                eventsProducer.publicarPagoFailureEvent(event);
                //throw new RuntimeException("Payment amount exceeds limit");
            }else{
                // success event
                kafkaTemplate.send(KafkaConfigProperties.PAGO_EVENTS_TOPIC,
                        new ReservaPagoEvent(event.reservaCodigo(), true, event.cantidad()));
                eventsProducer.publicarPagoOKEvent(event);
                log.info("✅ Pago realizado OK para el reservaCodigo: {}", event.reservaCodigo());

            }


        }catch (Exception e){
            log.error("❌ Pago ERROR para idReserva: {}. Debido: {}", event.reservaCodigo(), e.getMessage());
            throw new PagoServiceException("Pago procesado erroneamente para reservaCodigo: " + event.reservaCodigo());
        }
    }

}
