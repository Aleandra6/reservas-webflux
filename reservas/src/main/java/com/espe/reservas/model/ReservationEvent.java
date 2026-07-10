package com.espe.reservas.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Modelo inmutable de un evento de reserva
 */
public final class ReservationEvent {

	private final String id;
	private final String passengerName;
	private final double price;
	private final List<String> emails;

	public ReservationEvent(String id, String passengerName, double price, List<String> emails) {
		this.id = id;
		this.passengerName = passengerName;
		this.price = price;
		this.emails = new ArrayList<>(emails);
	}

	public String getId() {
		return id;
	}

	public String getPassengerName() {
		return passengerName;
	}

	public double getPrice() {
		return price;
	}

	public List<String> getEmails() {
		return Collections.unmodifiableList(emails);
	}

	@Override
	public String toString() {
		return "ReservationEvent{" +
				"id='" + id + '\'' +
				", passengerName='" + passengerName + '\'' +
				", price=" + price +
				", emails=" + emails +
				'}';
	}
}