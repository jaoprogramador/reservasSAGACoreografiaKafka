package com.jao.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jao.request.ReservaRequest;
import com.jao.response.ReservaResponse;
import com.jao.service.ReservaService;

@RestController
@RequestMapping("/reserva-service")
public class ReservaController {
	private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

 
    @PostMapping("/reservarAsiento")
    public ResponseEntity<?> reservarAsiento(@RequestBody ReservaRequest request) {
        ReservaResponse response = reservaService.reservarAsientos(request);
        return ResponseEntity.ok(response);
    }
}
