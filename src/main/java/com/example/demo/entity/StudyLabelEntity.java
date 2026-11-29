package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "study_label")

public class StudyLabelEntity {

	@Id // 主キーを示してる
	@GeneratedValue(strategy = GenerationType.IDENTITY) // 主キーを勝手に作ってもらう
	private Integer id;

	@Column(name = "login_id", nullable = false) // NULLを許さない
	private Integer loginId;

	@Column(name = "label_name", nullable = false)
	private String labelName;

}
