package com.jao.entity;

import java.time.Instant;
import java.util.List;

import com.jao.enums.EstadoReserva;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "reservas")
@Data // Genera getters, setters, toString, equals y hashCode
@NoArgsConstructor // Genera un constructor sin argumentos (necesario para JPA)
@AllArgsConstructor // Genera un constructor con todos los argumentos

public class Reserva {
	
	@Id
	private Long id;
	
	@Column(nullable = false)
    private String reservaCodigo;

    // --- Datos de la Transacción (Saga) ---
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoReserva estado;// PENDING, CONFIRMED, CANCELLED

    // --- Detalles del Viaje ---
    @Column(nullable = false)
    private String destino;//Mongie, Formigal Astun
    
    @Column(nullable = true)
    private String usuarioId;
    
    @Column(nullable = true)
    private String nombre;
    
    @Column(nullable = true)
    private String apellidos;
    
    @Column(nullable = false)
    private Instant fechaViaje; // Fecha del viaje a la estación de esquí
    
    @Column(nullable = false)
    private Instant fechaCreacion;
    
    @Column(nullable = false)
    private Double totalMonto; // Monto total a pagar (autobús + equipo + seguro)

    // --- Referencias a Otros Servicios ---
    
    @ElementCollection // Indica que es una colección de tipos básicos/embebidos
    @CollectionTable(
        name = "reserva_asientos", // 👈 Nombre de la nueva tabla que se creará
        joinColumns = @JoinColumn(name = "reserva_id") // 👈 Columna que enlaza con la PK de 'reservas'
    )
    @Column(name = "asiento_id") // 👈 Nombre de la columna que contendrá el valor (el String)
    private List<String> asientoIds;
    

    //
    
}