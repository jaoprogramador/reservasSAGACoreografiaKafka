package com.jao.messaging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.jao.events.BusAsientoReservadoEvent;
import com.jao.service.ReservaService;

import static com.jao.common.KafkaConfigProperties.SKY_RESERVA_GROUP;
import static com.jao.common.KafkaConfigProperties.BUS_ASIENTO_RESERVADO_EVENTS_TOPIC;

@Component
@Slf4j
public class ReservaBusListener {


    private ReservaService service;

    public ReservaBusListener(ReservaService service) {
        this.service = service;
    }

    @KafkaListener(topics = BUS_ASIENTO_RESERVADO_EVENTS_TOPIC, groupId = SKY_RESERVA_GROUP)
    public void consumeSeatReserveEvents(BusAsientoReservadoEvent event){

        log.info("ReservaBusListener:: Consumidor asiento bus redervado event");

        if(event.reservado()){
            log.info("Reserva completada para reservaCodigo: {}", event.reservaCodigo());
        }else{
            //rollback
            log.info("Asiento de reserva fallado prara:reservaCodigo {}", event.reservaCodigo());
            service.handleReservaEnAsientoErroneo(event.reservaCodigo());
        }

    }
}
