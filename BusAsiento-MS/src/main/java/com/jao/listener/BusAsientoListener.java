package com.jao.listener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.jao.events.ReservaCreadaEvent;
import com.jao.service.BusAsientoService;

import static com.jao.common.KafkaConfigProperties.SKY_RESERVA_EVENTS_TOPIC;
import static com.jao.common.KafkaConfigProperties.BUS_ASIENTO_GROUP;

@Component
@Slf4j
public class BusAsientoListener {
	private final BusAsientoService busAsientoService;
	public BusAsientoListener(BusAsientoService busAsientoService) {
        this.busAsientoService = busAsientoService;
    }

    @KafkaListener(topics = SKY_RESERVA_EVENTS_TOPIC, groupId = BUS_ASIENTO_GROUP)
    public void consumeBookingEvents(ReservaCreadaEvent event) {
        // Logic to update seat inventory based on booking event
        log.info("BusAsientoListener:: Consumiendo evento reserva creada para la reserva {}", event.reservaCodigo());
        busAsientoService.handleReserva(event);
    }


}
