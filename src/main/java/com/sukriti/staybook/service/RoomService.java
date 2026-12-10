package com.sukriti.staybook.service;

import com.sukriti.staybook.model.Room;
import com.sukriti.staybook.repository.HotelRepository;
import com.sukriti.staybook.repository.RoomRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;

    public RoomService(RoomRepository roomRepository, HotelRepository hotelRepository) {
        this.roomRepository = roomRepository;
        this.hotelRepository = hotelRepository;
    }

    public Optional<List<Room>> getRooms(Long hotelId) {
        if (!hotelRepository.existsById(hotelId)) {
            return Optional.empty();
        }
        return Optional.of(roomRepository.findByHotelId(hotelId));
    }

    public Optional<Room> addRoom(Long hotelId, Room room) {
        if (!hotelRepository.existsById(hotelId)) {
            return Optional.empty();
        }
        room.setId(null);
        room.setHotelId(hotelId);
        return Optional.of(roomRepository.save(room));
    }
}