package com.example.manfaaah.Repository;

import com.example.manfaaah.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review , Integer> {
    Review findReviewById(Integer id);
}
