package com.jao.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jao.entity.AsientoBus;

public interface BusAsientoRepository extends JpaRepository<AsientoBus, Long> {
	List<AsientoBus> findByRouteIdAndSeatNumberIn(String routeId, List<String> seatNumber);

    List<AsientoBus> findByreservaCodigo(String reservaCodigo);


}
