package com.example.demo.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "review_label")
public class ReviewLavelEntity {
	@EmbeddedId
	private ReviewLabelId id;
}
