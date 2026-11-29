package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.UserInfoEntity;

// DB検索してるのはここ

//省略できるよ！と言ってるみたい
public interface UserInfoRepository extends JpaRepository<UserInfoEntity, Integer> {
	// リポジトリにDBの操作の機能をあげてる
	Optional<UserInfoEntity> findByLoginId(String loginId);
}