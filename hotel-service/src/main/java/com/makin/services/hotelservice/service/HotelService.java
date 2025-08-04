package com.makin.services.hotelservice.service;


import com.makin.base.servicecore.exception.ResourceNotFoundException;
import com.makin.services.hotelservice.entity.Hotel;
import com.makin.services.hotelservice.model.HotelReq;
import com.makin.services.hotelservice.repository.HotelRepository;
import com.makin.services.hotelservice.service.dto.HotelDto;
import com.makin.services.hotelservice.service.mapper.HotelMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {
    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    public HotelDto createHotel(@Valid HotelReq hotel) {
        Hotel hotelEntity = hotelMapper.toEntity(hotel);
        hotelRepository.save(hotelEntity);
        return hotelMapper.toDto(hotelEntity);
    }

    public HotelDto getHotel(Long id) {
        return this.hotelMapper.toDto(hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found")));
    }

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public HotelDto updateHotel(Long id, HotelReq updatedHotel) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));
        hotel.setName(updatedHotel.getName());
        hotel.setAddress(updatedHotel.getAddress());
        hotel.setStarRating(updatedHotel.getStarRating());
        hotelRepository.save(hotel);
        return this.hotelMapper.toDto(hotel);
    }

    public void deleteHotel(Long id) {
        if (!hotelRepository.existsById(id)) {
            throw new ResourceNotFoundException("Hotel not found");
        }
        hotelRepository.deleteById(id);
    }
}
