package com.espe.reservas.controller;

import com.espe.reservas.model.ReservationEvent;
import com.espe.reservas.util.ReservationFilters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

/**
 * Endpoint reactivo para el procesamiento de reservas
 */
@RestController
public class ReservationController {

	@GetMapping("/api/reservations/stream")
	public Flux<ReservationEvent> streamReservations() {

		ReservationEvent defaultReservation = new ReservationEvent(
				"DEFAULT",
				"Reserva Genérica",
				100.00,
				List.of("default@email.com")
		);

		return Flux.just(
						new ReservationEvent("R001", "Ana Rosero", 250.50, List.of("ana3@hotmail.com")),
						new ReservationEvent("R002", "Carlos Pérez", 0.00, List.of("carlos34@gmail.com")),
						new ReservationEvent("R003", "María López", 320.75, List.of("maria2@hotmail.com")),
						new ReservationEvent("R004", "Luis Gómez", 180.00, List.of()),
						new ReservationEvent("R005", "Sofía Torres", 450.00, List.of("sofia67@outlook.com"))
				)
				.delayElements(Duration.ofSeconds(1))
				.filter(ReservationFilters.VALID_RESERVATION)
				.doOnNext(ReservationFilters.PRINT_RESERVATION)
				.defaultIfEmpty(defaultReservation);
	}
}