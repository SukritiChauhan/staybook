package com.sukriti.staybook.repository;

import com.sukriti.staybook.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<Hotel,Long> {

}
