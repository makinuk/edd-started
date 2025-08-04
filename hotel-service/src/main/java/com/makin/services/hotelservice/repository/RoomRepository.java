package com.makin.services.hotelservice.repository;

import com.makin.services.hotelservice.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHotelId(Long hotelId);
    boolean existsByHotelIdAndId(Long hotelId, Long id);

}
