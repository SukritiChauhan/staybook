package com.sukriti.staybook.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name="rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="hotel_id")
    private Long hotelId;

    @Column(name="room_number")
    private String roomNumber;

    @Column(name="price_per_night")
    private BigDecimal pricePerNight;

    public Room() {}

        public Long getId () {
            return id;
        }
        public void setId (Long id){
            this.id = id;
        }
        public Long getHotelId () {
            return hotelId;
        }
        public void setHotelId (Long hotelId){
            this.hotelId = hotelId;
        }
        public String getRoomNumber () {
            return roomNumber;
        }
        public void setRoomNumber (String roomNumber){
            this.roomNumber = roomNumber;
        }
        public BigDecimal getPricePerNight () {
            return pricePerNight;
        }
        public void setPricePerNight (BigDecimal pricePerNight){
            this.pricePerNight = pricePerNight;
        }

    }