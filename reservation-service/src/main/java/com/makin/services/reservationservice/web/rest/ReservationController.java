package com.makin.services.reservationservice.web.rest;


import com.makin.services.reservationservice.model.ReservationReq;
import com.makin.services.reservationservice.model.ReservationSearch;
import com.makin.services.reservationservice.service.ReservationService;
import com.makin.services.reservationservice.service.dto.ReservationDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity<ReservationDto> createReservation(@Valid @RequestBody ReservationReq req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationService.createReservation(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservationDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(reservationService.getReservation(id));
    }

    @PostMapping("/filter")
    public ResponseEntity<List<ReservationDto>> getAll(@RequestBody ReservationSearch search) {
        return ResponseEntity.ok(reservationService.getAllReservations(search));
    }
}