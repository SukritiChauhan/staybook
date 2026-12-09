package com.sukriti.staybook;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    private final List<Hotel> hotels = new ArrayList<>();
    private long nextId = 1;

    public String hello() {
        return "StayBook is running";
    }

    public List<Hotel> getAll() {
        return hotels;
    }

    public Hotel add(Hotel hotel) {
        hotel.setId(nextId++);
        hotels.add(hotel);
        return hotel;
    }

    public Optional<Hotel> getById(Long id) {
        return hotels.stream().filter(h -> h.getId().equals(id)).findFirst();
    }

    public Optional<Hotel> update(Long id, Hotel updated) {
        return getById(id).map(h -> {
            h.setName(updated.getName());
            h.setCity(updated.getCity());
            return h;
        });
    }

    public boolean delete(Long id) {
        return hotels.removeIf(h -> h.getId().equals(id));
    }
}