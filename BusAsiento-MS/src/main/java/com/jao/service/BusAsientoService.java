package com.jao.service;

import com.jao.entity.AsientoBus;
import com.jao.events.BusAsientoReservadoEvent;
import com.jao.events.ReservaCreadaEvent;
import com.jao.messaging.BusAsientoReservaProducer;
import com.jao.repository.BusAsientoRepository;
import com.jao.utils.enums.AsientosEstado;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Slf4j
public class BusAsientoService {

    private final BusAsientoRepository busAsientoRepository;
    private final BusAsientoReservaProducer busAsientoReservaProducer;

    public BusAsientoService(BusAsientoRepository busAsientoRepository,
    		BusAsientoReservaProducer busAsientoReservaProducer) {
        this.busAsientoReservaProducer = busAsientoReservaProducer;
        this.busAsientoRepository = busAsientoRepository;
    }


    // Add service methods to manage seat inventory

    public void handleReserva(ReservaCreadaEvent event) {

        log.info("BusAsientoService:: Procesando reserva creada para reservaCodigo {}", event.reservaCodigo());

        // Fetch seat inventories for the given show and seat numbers
        List<AsientoBus> seats = busAsientoRepository
                .findByRouteIdAndSeatNumberIn(event.rutaId(), event.asientoIds());

        // Check if all seats are available
        boolean allAvailable = seats.stream()
                .allMatch(s -> s.getEstado().equals(AsientosEstado.DISPONIBLE));

        if (allAvailable) {
            // Update seat status to LOCKED and set current booking ID
            seats.forEach(s -> {
                s.setEstado(AsientosEstado.CERRADO);
                s.setReservaCodigo(event.reservaCodigo());
            });
            busAsientoRepository.saveAll(seats);
            // Publish seat reserved event
            busAsientoReservaProducer.publishReservaAsientoEvents(new BusAsientoReservadoEvent(event.reservaCodigo(), true, event.totalMonto().longValue()));
                    //.publishReservaAsientoEvents(new BusAsientoReservadoEvent(event.id(), true, event.totalMonto()));
            log.info("BusAsientoService:: Asientos reservado OK para reservaCodigo {}", event.reservaCodigo());
        }else{
            log.warn("BusAsientoService:: Error en la reserva del asiento para la reservaId {}. Algunos asientos no están disponibles..", event.reservaCodigo());
            // Publish seat reserved event with failure
            busAsientoReservaProducer.publishReservaAsientoEvents(new BusAsientoReservadoEvent(event.reservaCodigo(), false, event.totalMonto().longValue()));
        }
    }

    public void liberarAsientosSiFallaPago(String reservaCodigo) {
        log.info("BusAsientoService:: Reasignando asiento para el ID {}", reservaCodigo);

        List<AsientoBus> bookingSeats = busAsientoRepository.findByreservaCodigo(reservaCodigo);

        bookingSeats.forEach(s -> {
            s.setEstado(AsientosEstado.DISPONIBLE);
            s.setId(null);
        });

        busAsientoRepository.saveAll(bookingSeats);
        log.info("BusAsientoService:: Asiento liberado para el reservaCodigo {}", reservaCodigo);

        //send failed event to downstream (booking-service)

        busAsientoReservaProducer.publishReservaAsientoEvents(new BusAsientoReservadoEvent(reservaCodigo, false, 0));
                //.publishSeatReserveEvents(new SeatReservedEvent(bookingId, false, 0));
    }
}
