package com.ratingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ratingservice.model.Rating;

public interface RatingRepository extends JpaRepository<Rating, String> {
public String findByRatingId(String ratingId);
}
