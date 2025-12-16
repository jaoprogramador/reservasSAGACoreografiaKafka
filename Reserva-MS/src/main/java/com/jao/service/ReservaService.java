package com.jao.service;
import org.springframework.stereotype.Service;

import com.jao.entity.Reserva;
import com.jao.enums.EstadoReserva;
import com.jao.events.ReservaCreadaEvent;
import com.jao.messaging.ReservaEventProducer;
import com.jao.repository.ReservaRepository;
import com.jao.request.ReservaRequest;
import com.jao.response.ReservaResponse;
import com.jao.utils.mapper.EntityToReservaResponseMapper;
import com.jao.utils.mapper.ReservaRequestToEntityMapper;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ReservaService {
	/**
     * Reserves seats for a given show and user.
     * Validates the request, maps it to an entity, persists it and returns a response DTO.
     *
     * @param request the seat reservation request
     * @return SeatReserveResponse containing reservation details
     * @throws IllegalArgumentException if the request is invalid
     */

	private final ReservaRepository reservaRepository;

    private final ReservaEventProducer reservaEventProducer;
    
    public ReservaService(ReservaRepository reservaRepository, ReservaEventProducer reservaEventProducer) {
        this.reservaEventProducer = reservaEventProducer;
        this.reservaRepository = reservaRepository;
    }



    public ReservaResponse reservarAsientos(ReservaRequest request) {

        log.info("Reserva asiento para el usuario {} para el {}", request.usuarioId(), request.id());

        // Map request -> entity
        var reservationEntity = ReservaRequestToEntityMapper.map(request);

        // Persist and map to response
        var savedReservation = reservaRepository.save(reservationEntity);

        // Publish booking created event
        var reservaCreadaEvent = buildReservaCreateEvents(savedReservation);
        reservaEventProducer.publishReservaEvents(reservaCreadaEvent);

        var response = EntityToReservaResponseMapper.map(savedReservation);

        log.info("Asiento confirmado con la reserva {}", response.reservaId());
        return response;
    }

    private ReservaCreadaEvent buildReservaCreateEvents(Reserva guardarReserva) {
        
        
        return new ReservaCreadaEvent(guardarReserva.getReservaCodigo(),guardarReserva.getEstado(), guardarReserva.getDestino(),
        		guardarReserva.getUsuarioId(),guardarReserva.getNombre(), guardarReserva.getApellidos(), guardarReserva.getFechaViaje(),guardarReserva.getTotalMonto(),
        		guardarReserva.getDestino(), guardarReserva.getAsientoIds(), guardarReserva.getFechaCreacion());
    }
    public void handleReservaEnAsientoErroneo(String reservaCodigo) {
        log.info("ReservaService:: Gestión de fallos de reserva para reservaCodigo {}", reservaCodigo);
        var reservaDetalles=reservaRepository.findByReservaCodigo(reservaCodigo);
        if(reservaDetalles!=null){
        	reservaDetalles.setEstado(EstadoReserva.FAILED);
        	reservaRepository.save(reservaDetalles);
            log.info("ReservaService:: Reserva marcada como FAILED para el  reservaCodigo {}", reservaCodigo);
        }else{
            log.warn("ReservaService:: No hay reserva para el reservaCodigo {}", reservaCodigo);
        }

    }


    
}
