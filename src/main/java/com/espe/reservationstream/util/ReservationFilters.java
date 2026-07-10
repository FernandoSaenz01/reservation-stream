package com.espe.reservationstream.util;

import com.espe.reservationstream.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class ReservationFilters {

    public static final Predicate<ReservationEvent> VALID_RESERVATION =
            reservation ->
                    reservation.getPrice() > 0 &&
                            !reservation.getEmails().isEmpty();

    public static final Consumer<ReservationEvent> PRINT_RESERVATION =
            reservation ->
                    System.out.println("Evento procesado: " + reservation.getPassengerName());

}