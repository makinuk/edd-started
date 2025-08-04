package com.makin.services.reservationservice.repository.spec;

import com.makin.services.reservationservice.entity.Reservation;
import com.makin.services.reservationservice.model.ReservationSearch;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class ReservationSpecification {

    public static Specification<Reservation> searchByFilters(ReservationSearch search) {
        return (root, query, cb) -> {
            Specification<Reservation> spec = Specification.allOf();

            if (search.getId() != null) {
                spec = spec.and((r, q, c) -> c.equal(r.get("id"), search.getId()));
            }

            if (search.getHotelId() != null) {
                spec = spec.and((r, q, c) -> c.equal(r.get("hotelId"), search.getHotelId()));
            }

            if (search.getCheckInDate() != null) {
                spec = spec.and((r, q, c) ->
                        c.greaterThanOrEqualTo(r.get("checkInDate"), search.getCheckInDate()));
            }

            if (search.getCheckOutDate() != null) {
                spec = spec.and((r, q, c) ->
                        c.lessThanOrEqualTo(r.get("checkOutDate"), search.getCheckOutDate()));
            }

            if (search.getUserId() != null && !search.getUserId().isEmpty()) {
                spec = spec.and((r, q, c) -> c.equal(r.get("userId"), search.getUserId()));
            }

            return spec.toPredicate(root, query, cb);
        };
    }
}