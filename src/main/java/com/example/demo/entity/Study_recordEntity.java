package com.example.demo.entity;

import java.time.LocalDate;

import com.example.demo.common.RecordSetDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data // 便利データ編集パック
@Entity
@Table(name = "study_record")
public class Study_recordEntity implements RecordSetDate.RecordDate {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // 主キーを勝手に作ってもらう
	private Integer id;

	@Column(name = "login_id", nullable = false)
	private Integer loginId;

	@Column(nullable = false)
	private LocalDate date;

	private String memo;

}
