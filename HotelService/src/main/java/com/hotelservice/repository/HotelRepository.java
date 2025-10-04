package com.hotelservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelservice.model.Hotels;

public interface HotelRepository extends JpaRepository<Hotels, String> {
	public Optional<Hotels> findById(String id);
}
