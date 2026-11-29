package com.example.demo.entity;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class RecordLabelId {

	private Integer recordId;
	private Integer studyId;
}