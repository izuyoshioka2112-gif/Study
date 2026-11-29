package com.example.demo.service;

//ServiceがRepositoryに処理を依頼し、結果を受け取る
import java.util.Optional;

//LoginService

import org.springframework.stereotype.Service;

import com.example.demo.entity.UserInfoEntity;
import com.example.demo.repository.UserInfoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor // finalを書いた場所にコンストラクタを自動生成
public class UserInfoService {

	private final UserInfoRepository repository;

	// 引数を受け取って
	public Optional<UserInfoEntity> searchSerById(String loginId) {
		// Optionalは値がある時とない時で返す形を変えて返す
		return repository.findByLoginId(loginId);
		// リポジトリで検索した結果を返す
	}

}
