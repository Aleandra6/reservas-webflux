package com.espe.reservas.util;

import com.espe.reservas.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

/**
 * Contiene las reglas funcionales para validar reservas
 */
public class ReservationFilters {

	public static final Predicate<ReservationEvent> VALID_RESERVATION =
			reservation -> reservation.getPrice() > 0
					&& reservation.getEmails() != null
					&& !reservation.getEmails().isEmpty();

	public static final Consumer<ReservationEvent> PRINT_RESERVATION =
			reservation -> System.out.println("Evento procesado: " + reservation);
}