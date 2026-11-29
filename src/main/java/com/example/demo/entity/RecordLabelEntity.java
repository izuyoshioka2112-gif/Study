package com.example.demo.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "record_label")
public class RecordLabelEntity {

	@EmbeddedId
	private RecordLabelId id;
}