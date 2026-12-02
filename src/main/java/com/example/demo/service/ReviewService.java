package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.ReviewLabelId;
import com.example.demo.entity.ReviewLavelEntity;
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

	private void setLabels(Integer reviewId, List<Integer> labelId) {
		for (Integer study_id : labelId) {
			ReviewLabelId id = new ReviewLabelId();
			id.setReviewId(reviewId);
			id.setStudyId(study_id);
			ReviewLavelEntity entity = new ReviewLavelEntity();
			entity.setId(id);
			reviewLabelRepository.save(entity);
		}
	}

//	振り返り追加
	public void addReview(Integer loginId, LocalDate date, List<Integer> labelId, String memo) {
		StudyReviewEntity entity = new StudyReviewEntity();
		setDate(entity, loginId, date, memo);

		Integer reviewId = entity.getId();
		setLabels(reviewId, labelId);
	}

}
