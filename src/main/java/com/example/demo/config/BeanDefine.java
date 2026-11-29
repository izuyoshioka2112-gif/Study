package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;

@Configuration
public class BeanDefine {
	@Bean
	PasswordEncoder passwordEncoder() {
		// BCryptPasswordEncoderはパスワードを安全に保存するために、ハッシュ化してくれるクラス
		return new BCryptPasswordEncoder();
	}

	@Bean
	Mapper mapper() {
		return DozerBeanMapperBuilder.buildDefault();
	}
}
