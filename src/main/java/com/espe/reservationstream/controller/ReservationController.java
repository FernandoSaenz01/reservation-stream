package com.espe.reservationstream.controller;

import com.espe.reservationstream.model.ReservationEvent;
import com.espe.reservationstream.util.ReservationFilters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    @GetMapping("/stream")
    public Flux<ReservationEvent> getReservations() {

        return Flux.just(
                        new ReservationEvent("1", "Fernando", 120.0,
                                List.of("fernando@gmail.com")),

                        new ReservationEvent("2", "María", -50.0,
                                List.of("maria@gmail.com")),

                        new ReservationEvent("3", "Carlos", 200.0,
                                List.of()),

                        new ReservationEvent("4", "Ana", 180.0,
                                List.of("ana@gmail.com")),

                        new ReservationEvent("5", "Luis", 95.0,
                                List.of("luis@gmail.com"))
                )
                .filter(ReservationFilters.VALID_RESERVATION)
                .doOnNext(ReservationFilters.PRINT_RESERVATION)
                .defaultIfEmpty(
                        new ReservationEvent(
                                "0",
                                "Reserva por defecto",
                                0.0,
                                List.of("default@gmail.com")
                        )
                );
    }
}