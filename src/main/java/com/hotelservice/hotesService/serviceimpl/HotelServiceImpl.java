package com.hotelservice.hotesService.serviceimpl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotelservice.hotesService.entity.Hotel;
import com.hotelservice.hotesService.exception.ResourceNotFoundException;
import com.hotelservice.hotesService.repository.HotelRepository;
import com.hotelservice.hotesService.service.HotelService;

@Service
public class HotelServiceImpl implements HotelService {

	@Autowired
	private HotelRepository hotelRepository;

	@Override
	public Hotel save(Hotel hotel) {
		String uuid  = UUID.randomUUID().toString();
		hotel.setHotelId(uuid);
		return hotelRepository.save(hotel);
	}

	@Override
	public List<Hotel> getAllHotels() {
		return hotelRepository.findAll();
	}

	@Override
	public Hotel get(String hotelId) {
		return hotelRepository.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("Hotel not found against this HotelId "+hotelId));
	}
	
}
