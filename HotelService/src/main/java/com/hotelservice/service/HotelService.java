package com.hotelservice.service;

import java.util.List;
import java.util.Optional;

import com.hotelservice.model.Hotels;

public interface HotelService {
	public List<Hotels> getAll();
	public Optional<Hotels> getById(String id);
	public Hotels saveHotel(Hotels hotels);
	public Hotels updateHotel(String id, Hotels hotels);
	public void deleteHotelById(String id);
}
