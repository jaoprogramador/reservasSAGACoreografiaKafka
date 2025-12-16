package com.jao.messaging;
import static com.jao.common.KafkaConfigProperties.SKY_RESERVA_EVENTS_TOPIC;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.jao.events.ReservaCreadaEvent;

import lombok.extern.slf4j.Slf4j;
@Component
@Slf4j
public class ReservaEventProducer {
	private final KafkaTemplate<String, ReservaCreadaEvent> template;

    public ReservaEventProducer(KafkaTemplate<String, ReservaCreadaEvent> template) {
        this.template = template;
    }

    public void publishReservaEvents(ReservaCreadaEvent createdEvent) {
        try {
            log.info("Publicando reserva event con reservaCodigo : {}", createdEvent.reservaCodigo());
            
            template.send(SKY_RESERVA_EVENTS_TOPIC, createdEvent.reservaCodigo(), createdEvent);
        } catch (Exception e) {
            log.error("Error mientras publicamos la reserva event para el reservaCodigo : {}",
                    createdEvent.reservaCodigo(), e);
        }
    }

}
