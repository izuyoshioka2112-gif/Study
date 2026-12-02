package com.example.demo.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.example.demo.entity.StudyReviewEntity;
import com.example.demo.repository.ReviewLabelRepository;
import com.example.demo.repository.StudyReviewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewService {
	private final SaveDateService saveDateService;
	private final ReviewLabelRepository reviewLabelRepository;
	private final StudyReviewRepository studyReviewRepository;

	private void setDate(StudyReviewEntity reviewEntity, Integer loginId, LocalDate studyDate, String memo) {
		saveDateService.setDate(studyReviewRepository, reviewEntity, loginId, studyDate, memo);
	}

}
