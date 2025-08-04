package com.makin.services.reservationservice.service;

import com.makin.base.servicecore.model.BaseUser;
import com.makin.base.servicecore.model.events.ReservationCreatedEvent;
import com.makin.base.servicecore.exception.BusinessException;
import com.makin.base.servicecore.exception.ResourceNotFoundException;
import com.makin.base.servicecore.model.Destination;
import com.makin.base.servicecore.service.EventSenderService;
import com.makin.services.reservationservice.entity.Reservation;
import com.makin.services.reservationservice.model.ReservationReq;
import com.makin.services.reservationservice.model.ReservationSearch;
import com.makin.services.reservationservice.repository.ReservationRepository;
import com.makin.services.reservationservice.repository.spec.ReservationSpecification;
import com.makin.services.reservationservice.service.dto.ReservationDto;
import com.makin.services.reservationservice.service.mapper.ReservationMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final EventSenderService eventSenderService;
    private final ReservationMapper reservationMapper;

    @Transactional
    public ReservationDto createReservation(ReservationReq req) {

        List<Reservation> conflicts = reservationRepository.findConflictingReservations(
                req.getRoomId(),
                req.getCheckInDate(),
                req.getCheckOutDate()
        );

        if (!conflicts.isEmpty()) {
            throw new BusinessException("Room is already reserved for the selected dates");
        }

        Reservation reservation = reservationMapper.toEntity(req);
        BaseUser user = (BaseUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        reservation.setUserId(user.getId());
        Reservation saved = reservationRepository.save(reservation);

        ReservationCreatedEvent event = new ReservationCreatedEvent(
                saved.getId(),
                saved.getHotelId(),
                saved.getRoomId(),
                saved.getGuestName(),
                saved.getCheckInDate(),
                saved.getCheckOutDate()
        );

        eventSenderService.to(event, Destination.NOTIFICATION_SERVICE);

        return reservationMapper.toDto(saved);
    }

    public List<ReservationDto> getAllReservations(ReservationSearch search) {

        restrictFilters(search);
        return this.reservationMapper.toDto(reservationRepository
                .findAll(ReservationSpecification.searchByFilters(search)));
    }

    public ReservationDto getReservation(Long id) {

        if (id == null) {
            throw new BusinessException("id is null");
        }
        ReservationSearch searcher = ReservationSearch.builder().id(id).build();
        restrictFilters(searcher);
        return this.reservationMapper.toDto(reservationRepository
                .findOne(ReservationSpecification.searchByFilters(searcher))
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found")));
    }

    private void restrictFilters(ReservationSearch search) {
        BaseUser user = (BaseUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!user.getRole().contains("ROLE_ADMIN")) {
            search.setUserId(user.getId());
        }
    }
}