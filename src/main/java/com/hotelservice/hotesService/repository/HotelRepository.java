package com.hotelservice.hotesService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelservice.hotesService.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String> {

}
