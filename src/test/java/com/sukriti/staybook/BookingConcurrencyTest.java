package com.sukriti.staybook;

import com.sukriti.staybook.model.Hotel;
import com.sukriti.staybook.model.Room;
import com.sukriti.staybook.repository.HotelRepository;
import com.sukriti.staybook.repository.RoomRepository;
import com.sukriti.staybook.service.BookingService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class BookingConcurrencyTest {

    @Autowired BookingService bookingService;
    @Autowired HotelRepository hotelRepository;
    @Autowired RoomRepository roomRepository;
    @Autowired JdbcTemplate jdbc;

    private Long hotelId;
    private Long roomId;

    @Test
    void onlyOneOfManyConcurrentBookingsSucceeds() throws Exception {
        Hotel hotel = new Hotel();
        hotel.setName("Concurrency Test Hotel");
        hotel.setCity("Testville");
        hotelId = hotelRepository.save(hotel).getId();

        Room room = new Room();
        room.setHotelId(hotelId);
        room.setRoomNumber("T1");
        room.setPricePerNight(new BigDecimal("1000.00"));
        roomId = roomRepository.save(room).getId();

        int threads = 20;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        CountDownLatch ready = new CountDownLatch(threads);
        CountDownLatch go = new CountDownLatch(1);
        AtomicInteger success = new AtomicInteger();
        AtomicInteger failed = new AtomicInteger();

        for (int i = 0; i < threads; i++) {
            final int n = i;
            pool.submit(() -> {
                ready.countDown();
                try {
                    go.await();
                    bookingService.book(roomId, "Test Guest " + n,
                            LocalDate.of(2027, 3, 10), LocalDate.of(2027, 3, 12));
                    success.incrementAndGet();
                } catch (Exception e) {
                    failed.incrementAndGet();
                }
            });
        }
        ready.await();
        go.countDown();
        pool.shutdown();
        pool.awaitTermination(30, TimeUnit.SECONDS);

        assertEquals(1, success.get(), "exactly one booking should succeed");
        assertEquals(threads - 1, failed.get());
        Integer rows = jdbc.queryForObject(
                "select count(*) from bookings where room_id = ?", Integer.class, roomId);
        assertEquals(1, rows);
    }

    @AfterEach
    void cleanup() {
        if (roomId != null) jdbc.update("delete from bookings where room_id = ?", roomId);
        if (roomId != null) jdbc.update("delete from rooms where id = ?", roomId);
        if (hotelId != null) jdbc.update("delete from hotels where id = ?", hotelId);
    }
}