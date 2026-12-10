package com.sukriti.staybook.repository;

import com.sukriti.staybook.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("select count(b) > 0 from Booking b " +
            "where b.roomId = :roomId " +
            "and b.status = 'CONFIRMED' " +
            "and b.checkIn < :checkOut " +
            "and b.checkOut > :checkIn")
    boolean existsOverlap(@Param("roomId") Long roomId,
                          @Param("checkIn") LocalDate checkIn,
                          @Param("checkOut") LocalDate checkOut);
}