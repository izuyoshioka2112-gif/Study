package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable // 複合主キーをJavaで表す
public class ReviewLabelId {

	@Column(name = "review_id")
	private Integer reviewId;

	@Column(name = "study_id")
	private Integer studyId;
}
