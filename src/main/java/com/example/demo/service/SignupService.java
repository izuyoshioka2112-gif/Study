package com.example.demo.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.password4j.BcryptPassword4jPasswordEncoder;

//LoginService

import org.springframework.stereotype.Service;

import com.example.demo.entity.UserInfoEntity;
import com.example.demo.form.SignupForm;
import com.example.demo.repository.UserInfoRepository;
import com.github.dozermapper.core.Mapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SignupService {

	private final UserInfoRepository repository;

	private final Mapper mapper;

	private final PasswordEncoder passwordEncoder = new BcryptPassword4jPasswordEncoder();

	public Optional<UserInfoEntity> resistUserInfo(SignupForm form) {

		var userInfoExisted = repository.findByLoginId(form.getLoginId());

		if (userInfoExisted.isPresent()) {
			return Optional.empty();
		}

//		var userInfo = new DBTestEntity();
//		userInfo.setLoginId(form.getLoginId());
//		userInfo.setPassword(form.getPassword());
		var userInfo = mapper.map(form, UserInfoEntity.class);

		var encodedPassword = passwordEncoder.encode(form.getPassword());
		userInfo.setPassword(encodedPassword);
		return Optional.of(repository.save(userInfo));
	}

}
