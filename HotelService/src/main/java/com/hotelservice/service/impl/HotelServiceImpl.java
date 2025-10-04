package com.hotelservice.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hotelservice.model.Hotels;
import com.hotelservice.repository.HotelRepository;
import com.hotelservice.service.HotelService;

@Service
public class HotelServiceImpl implements HotelService {
	@Autowired
	private HotelRepository hotelRepository;
	@Override
	public List<Hotels> getAll() {
		// TODO Auto-generated method stub
		return hotelRepository.findAll();
	}

	@Override
	public Optional<Hotels> getById(String id) {
		// TODO Auto-generated method stub
		return hotelRepository.findById(id);
	}

	@Override
	public Hotels saveHotel(Hotels hotels) {
		// TODO Auto-generated method stub
		return hotelRepository.save(hotels);
	}

	@Override
	public Hotels updateHotel(String id, Hotels hotels) {
		// TODO Auto-generated method stub
		Optional< Hotels> existingHotel=hotelRepository.findById(id);
		Hotels updated=existingHotel.get();
		if(existingHotel.isPresent())
		{
			updated.setName(hotels.getName());
			updated.setLocation(hotels.getLocation());
			updated.setAbout(hotels.getAbout());
			return hotelRepository.save(updated);
		}
		return null;
	}

	@Override
	public void deleteHotelById(String id) {
		// TODO Auto-generated method stub
		hotelRepository.deleteById(id);
		
	}

}
