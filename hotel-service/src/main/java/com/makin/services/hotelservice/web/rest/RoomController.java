package com.makin.services.hotelservice.web.rest;

import com.makin.services.hotelservice.model.RoomReq;
import com.makin.services.hotelservice.service.RoomService;
import com.makin.services.hotelservice.service.dto.RoomDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/{hotelId}/rooms")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    public ResponseEntity<RoomDto> createRoom(@PathVariable Long hotelId, @RequestBody RoomReq room) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roomService.createRoom(hotelId,room));
    }

    @GetMapping("/")
    public ResponseEntity<List<RoomDto>> getRoomsByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(roomService.getRoomsByHotel(hotelId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RoomDto> updateRoom(@PathVariable Long hotelId,@PathVariable Long id, @RequestBody RoomReq room) {
        return ResponseEntity.ok(roomService.updateRoom(hotelId,id, room));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long hotelId,@PathVariable Long id) {
        roomService.deleteRoom(hotelId,id);
        return ResponseEntity.noContent().build();
    }
}