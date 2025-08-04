package com.makin.services.hotelservice.service;

import com.makin.base.servicecore.exception.BusinessException;
import com.makin.base.servicecore.exception.ResourceNotFoundException;
import com.makin.services.hotelservice.entity.Hotel;
import com.makin.services.hotelservice.entity.Room;
import com.makin.services.hotelservice.model.RoomReq;
import com.makin.services.hotelservice.repository.HotelRepository;
import com.makin.services.hotelservice.repository.RoomRepository;
import com.makin.services.hotelservice.service.dto.RoomDto;
import com.makin.services.hotelservice.service.mapper.RoomMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final RoomMapper roomMapper;

    public RoomDto createRoom(Long hotelId, @Valid RoomReq req) {
        Hotel hotel = hotelRepository.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("Hotel Not found"));
        Room room = this.roomMapper.toEntity(req, hotel.getId());
        roomRepository.save(room);
        return this.roomMapper.toDto(room);
    }

    public List<RoomDto> getRoomsByHotel(Long hotelId) {
        return this.roomMapper.toDto(roomRepository.findByHotelId(hotelId));
    }

    public RoomDto updateRoom(Long hotelId,Long id, RoomReq updatedRoom) {

        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Room not found"));

        if (!room.getHotelId().equals(hotelId)) {
            throw new BusinessException("Hotel Id not match");
        }
        room.setRoomNumber(updatedRoom.getRoomNumber());
        room.setCapacity(updatedRoom.getCapacity());
        room.setPricePerNight(updatedRoom.getPricePerNight());
        roomRepository.save(room);
        return this.roomMapper.toDto(room);
    }

    public void deleteRoom(Long hotelId,Long id) {
        if (!roomRepository.existsByHotelIdAndId(hotelId,id)) {
            throw new ResourceNotFoundException("Room not found");
        }
        roomRepository.deleteById(id);
    }
}
