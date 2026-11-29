package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.StudyLabelEntity;

//StudyLabelEntityをDB操作するためのRepository

public interface StudyLabelRepository extends JpaRepository<StudyLabelEntity, Integer> {
	// loginIdで探す
	List<StudyLabelEntity> findByLoginId(Integer loginId);

//	受け取ったリスト内のIdを引っ張ってくる
	List<StudyLabelEntity> findByIdIn(List<Integer> ids);

}