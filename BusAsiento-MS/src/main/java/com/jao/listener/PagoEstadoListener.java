package com.jao.listener;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.jao.events.ReservaPagoEvent;
import com.jao.service.BusAsientoService;

import static com.jao.common.KafkaConfigProperties.PAGO_EVENTS_TOPIC;
import static com.jao.common.KafkaConfigProperties.BUS_ASIENTO_GROUP;

@Component
@Slf4j
public class PagoEstadoListener {
	private BusAsientoService busAsientoService;

    public PagoEstadoListener(BusAsientoService busAsientoService) {
        this.busAsientoService = busAsientoService;
    }

    @KafkaListener(topics = PAGO_EVENTS_TOPIC, groupId = BUS_ASIENTO_GROUP)
    public void consumePaymentStatusEvents(ReservaPagoEvent event) {
     log.info("PagoEstadoListener:: Consumiento evento de estado de reserva de pago {}", event.reservaCodigo());


     if(event.pagoCompletado()){
         log.info("Pago satisfactorio para el ID: {}", event.reservaCodigo());
     }else{
         log.info("Pago fallido para el ID : {}, reasignando asientos.", event.reservaCodigo());
         busAsientoService.liberarAsientosSiFallaPago(event.reservaCodigo());
     }

    }

}
