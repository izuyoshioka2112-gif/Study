package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.StudyReviewEntity;

public interface StudyReviewRepository extends JpaRepository<StudyReviewEntity, Integer> {
//	リポジトリとは、JpaRepositoryの機能を使えるようにしてる
//	StudyReviewEntityをこのリポジトリで操作するよ〜
//	操作する主キーはIntegerだよ〜
}
