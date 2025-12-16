package com.jao.entity;

import java.time.Instant;

import com.jao.utils.enums.AsientosEstado;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "AsientoBus")
@Data // Genera getters, setters, toString, equals y hashCode
@NoArgsConstructor // Genera un constructor sin argumentos (necesario para JPA)
@AllArgsConstructor // Genera un constructor con todos los argumentos

public class AsientoBus {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(nullable = false)
	private String reservaCodigo;
	
	@Column(nullable = false)
    private String usuarioId;

	@Column
    String routeId;
	
	@Column
    private Instant reservadoEn;
	
	@Column
    String seatNumber;
	
	@Enumerated(EnumType.STRING)
	private AsientosEstado estado;  // RESERVED, CANCELLED


}
