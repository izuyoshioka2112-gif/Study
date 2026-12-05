package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.StudyReviewEntity;

public interface StudyReviewRepository extends JpaRepository<StudyReviewEntity, Integer> {
//	リポジトリとは、JpaRepositoryの機能を使えるようにしてる
//	StudyReviewEntityをこのリポジトリで操作するよ〜
//	操作する主キーはIntegerだよ〜

//	ラベル一覧の取得
	List<StudyReviewEntity> findByLoginIdOrderByDateDesc(Integer loginId);
}
