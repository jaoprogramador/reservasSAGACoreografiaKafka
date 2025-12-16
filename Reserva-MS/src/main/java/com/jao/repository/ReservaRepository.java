package com.jao.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jao.entity.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {
	Reserva findByReservaCodigo(String reservaCodigo);
}
