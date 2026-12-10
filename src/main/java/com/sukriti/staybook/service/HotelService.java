package com.sukriti.staybook.service;

import com.sukriti.staybook.model.Hotel;
import com.sukriti.staybook.repository.HotelRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    public String hello() {
        return "StayBook is running";
    }

    public List<Hotel> getAll() {
        return hotelRepository.findAll();
    }

    public Hotel add(Hotel hotel) {
        hotel.setId(null);
        return hotelRepository.save(hotel);
    }

    public Optional<Hotel> getById(Long id) {
        return hotelRepository.findById(id);
    }

    public Optional<Hotel> update(Long id, Hotel updated) {
        return hotelRepository.findById(id).map(h -> {
            h.setName(updated.getName());
            h.setCity(updated.getCity());
            return hotelRepository.save(h);
        });
    }

    public boolean delete(Long id) {
        if (!hotelRepository.existsById(id)) {
            return false;
        }
        hotelRepository.deleteById(id);
        return true;
    }
}