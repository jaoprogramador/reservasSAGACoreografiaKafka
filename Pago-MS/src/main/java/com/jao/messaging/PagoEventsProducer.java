package com.jao.messaging;
import com.jao.common.KafkaConfigProperties;
import com.jao.events.BusAsientoReservadoEvent;
import com.jao.events.ReservaCreadaEvent;
import com.jao.events.ReservaPagoEvent;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PagoEventsProducer {
	private KafkaTemplate<String,ReservaPagoEvent> template;

    public PagoEventsProducer(KafkaTemplate<String, ReservaPagoEvent> template) {
        this.template = template;
    }

    public void publicarPagoOKEvent(BusAsientoReservadoEvent event){
        log.info("PagoEventsProducer::Publicando evento de pago OK ...");
        ReservaPagoEvent pagoEvent=new ReservaPagoEvent(event.reservaCodigo(),true,event.cantidad());
        template
                .send(KafkaConfigProperties.PAGO_EVENTS_TOPIC, event.reservaCodigo(),pagoEvent);

    }

    public void publicarPagoFailureEvent(BusAsientoReservadoEvent event){
        log.info("PagoEventsProducer::Publicando evento de pago FAILURE ...");
        ReservaPagoEvent paymentEvent=new ReservaPagoEvent(event.reservaCodigo(),false,event.cantidad());
        template
                .send(KafkaConfigProperties.PAGO_EVENTS_TOPIC, event.reservaCodigo(),paymentEvent);

    }
}