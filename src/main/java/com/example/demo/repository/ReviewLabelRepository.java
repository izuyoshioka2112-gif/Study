package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ReviewLabelId;
import com.example.demo.entity.ReviewLavelEntity;

public interface ReviewLabelRepository extends JpaRepository<ReviewLavelEntity, ReviewLabelId> {

}
