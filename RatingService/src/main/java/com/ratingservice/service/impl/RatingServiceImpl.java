package com.ratingservice.service.impl;

import java.util.List;
import java.util.Optional;

import com.ratingservice.model.Rating;
import com.ratingservice.repository.RatingRepository;
import com.ratingservice.service.RatingService;

public class RatingServiceImpl implements RatingService {
	private RatingRepository ratingRepository;

	public RatingServiceImpl(RatingRepository ratingRepository) {
		super();
		this.ratingRepository = ratingRepository;
	}

	@Override
	public Rating saveRating(Rating rating) {
		// TODO Auto-generated method stub
		return ratingRepository.save(rating);
	}

	@Override
	public List<Rating> allRating() {
		// TODO Auto-generated method stub
		return ratingRepository.findAll();
	}

	@Override
	public Optional<Rating> ratingById(String ratingId) {
		// TODO Auto-generated method stub
		return ratingRepository.findById(ratingId);
	}

	@Override
	public Rating updateRating(String ratingId, Rating rating) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteRatingById(String ratingId) {
		// TODO Auto-generated method stub

	}

}
