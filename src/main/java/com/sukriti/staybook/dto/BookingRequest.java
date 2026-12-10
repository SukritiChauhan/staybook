package com.sukriti.staybook.dto;

import java.time.LocalDate;

public record BookingRequest(Long roomId, String guestName, LocalDate checkIn, LocalDate checkOut) {
}