package com.jao.messaging;
import static com.jao.common.KafkaConfigProperties.BUS_ASIENTO_RESERVADO_EVENTS_TOPIC;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.jao.events.BusAsientoReservadoEvent;
import com.jao.events.ReservaCreadaEvent;

import lombok.extern.slf4j.Slf4j;
@Component
@Slf4j
public class BusAsientoReservaProducer {
	private KafkaTemplate<String, BusAsientoReservadoEvent> template;

    public BusAsientoReservaProducer(KafkaTemplate<String, BusAsientoReservadoEvent> template) {
        this.template = template;
    }

    public void publishReservaAsientoEvents(BusAsientoReservadoEvent reservadoEvent) {
        try {
            log.info("BusAsientoReservaProducer:: Publicar asiento reservado para el reservaCodigo : {}", reservadoEvent.reservaCodigo());
            
            template.send(BUS_ASIENTO_RESERVADO_EVENTS_TOPIC, reservadoEvent.reservaCodigo()+"", reservadoEvent);
        } catch (Exception e) {
            log.error("BusAsientoReservaProducer::Error mientras publicamos el evento de asiento reservado para reservaCodigo: {}",
            		reservadoEvent.reservaCodigo(), e);
        }
    }

}
