package com.hotelservice.hotesService.service;

import java.util.List;

import com.hotelservice.hotesService.entity.Hotel;

public interface HotelService {
	
	public Hotel save(Hotel hotel);
	
	public List<Hotel> getAllHotels();
	
	public Hotel get(String hotelId);

}
