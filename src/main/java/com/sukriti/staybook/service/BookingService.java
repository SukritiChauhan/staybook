package com.sukriti.staybook.service;

import com.sukriti.staybook.model.Booking;
import org.springframework.transaction.annotation.Transactional;
import com.sukriti.staybook.repository.BookingRepository;
import com.sukriti.staybook.repository.RoomRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.NoSuchElementException;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(BookingRepository bookingRepository, RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    @Transactional
    public Booking book(Long roomId, String guestName, LocalDate checkIn, LocalDate checkOut) {
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("check-out must be after check-in");
        }
        roomRepository.findByIdForUpdate(roomId)
                .orElseThrow(() -> new NoSuchElementException("room not found"));

        // NAIVE VERSION: check first, then save. This has a race condition.
        if (bookingRepository.existsOverlap(roomId, checkIn, checkOut)) {
            throw new IllegalStateException("room is not available for these dates");
        }

        Booking booking = new Booking();
        booking.setRoomId(roomId);
        booking.setGuestName(guestName);
        booking.setCheckIn(checkIn);
        booking.setCheckOut(checkOut);
        booking.setStatus("CONFIRMED");
        return bookingRepository.save(booking);
    }
}