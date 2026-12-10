package com.sukriti.staybook.controller;

import com.sukriti.staybook.model.Hotel;
import com.sukriti.staybook.service.HotelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HotelController {

    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }

    @GetMapping("/hello")
    public String hello() {
        return hotelService.hello();
    }

    @GetMapping("/hotels")
    public List<Hotel> getAll() {
        return hotelService.getAll();
    }

    @PostMapping("/hotels")
    public Hotel add(@RequestBody Hotel hotel) {
        return hotelService.add(hotel);
    }

    @GetMapping("/hotels/{id}")
    public ResponseEntity<Hotel> getById(@PathVariable Long id) {
        return hotelService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/hotels/{id}")
    public ResponseEntity<Hotel> update(@PathVariable Long id, @RequestBody Hotel hotel) {
        return hotelService.update(id, hotel)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/hotels/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return hotelService.delete(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}