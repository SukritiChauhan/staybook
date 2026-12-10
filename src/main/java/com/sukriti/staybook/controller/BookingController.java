package com.sukriti.staybook.controller;

import com.sukriti.staybook.dto.BookingRequest;
import com.sukriti.staybook.model.Booking;
import com.sukriti.staybook.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.NoSuchElementException;

@RestController
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/bookings")
    public ResponseEntity<?> book(@RequestBody BookingRequest request) {
        try {
            Booking booking = bookingService.book(
                    request.roomId(), request.guestName(), request.checkIn(), request.checkOut());
            return ResponseEntity.status(HttpStatus.CREATED).body(booking);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}