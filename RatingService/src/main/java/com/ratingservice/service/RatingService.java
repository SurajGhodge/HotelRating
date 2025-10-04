package com.ratingservice.service;

import java.util.List;
import java.util.Optional;

import com.ratingservice.model.Rating;

public interface RatingService {
public Rating saveRating(Rating rating);
public List<Rating> allRating();
public Optional<Rating> ratingById(String ratingId);
public Rating updateRating(String ratingId,Rating rating);
public void deleteRatingById(String ratingId);
}
