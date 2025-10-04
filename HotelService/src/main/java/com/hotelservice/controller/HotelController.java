package com.hotelservice.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.hotelservice.model.Hotels;
import com.hotelservice.service.HotelService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/hotel")
public class HotelController {
	@Autowired
	private HotelService hotelService;

	@GetMapping
	public List<Hotels> getAllHotels() {
		return hotelService.getAll();
	}

	@GetMapping("/{id}")
	public Optional<Hotels> getHotelById(@PathVariable String id) {
		return hotelService.getById(id);
	}

	@PostMapping
	public Hotels saveHotel(@RequestBody Hotels hotels) {
		// TODO: process POST request

		return hotelService.saveHotel(hotels);
	}

	@PutMapping("/{id}")
	public Hotels updateHotel(@PathVariable String id, @RequestBody Hotels hotels) {
		// TODO: process PUT request

		return hotelService.updateHotel(id, hotels);
	}

	@DeleteMapping("/{id}")
	public String deleteHotel(@PathVariable String id) {
		return hotelService.getById(id).map(h -> {
			hotelService.deleteHotelById(id);
			return "Hotel deleted successfully";
		}).orElse("Hotel not found with id " + id);
	}

}
