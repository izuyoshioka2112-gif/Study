package com.example.demo.config;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.demo.constant.UrlConst;

import lombok.RequiredArgsConstructor;

@EnableWebSecurity
@Configuration
@RequiredArgsConstructor
public class WedSecurityConfig {

	private final PasswordEncoder passwordEncoder;

	private final UserDetailsService userDetailsService;

	private final MessageSource messageSource;

	private final String USERNAME_PARAMETER = "loginId";

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		// /loginURLが開く=ログインコントローラーが呼ばれる
		http.authorizeHttpRequests(authorize -> authorize.requestMatchers(UrlConst.NO_AUTHENTICATION_STRING).permitAll()
				.anyRequest().authenticated())
				.formLogin(login -> login.loginPage(UrlConst.LOGIN).usernameParameter(USERNAME_PARAMETER)
						.defaultSuccessUrl(UrlConst.MENU, true));
		// Springの方での取得はloginIdではなく、usernameという名前で取得するため、名前をパラメータで指定
		// Springのデフォはindexだが、menu.htmlを引っ張ってくるように設定

		// .logout(logout -> logout.logoutSuccessUrl(UrlConst.SIGNUP));
		// //これはlogoutした後の飛ぶ場所の指定（何も指定しないとloginにとぶ）

		return http.build();
	}

	@Bean
	DaoAuthenticationProvider daoAuthenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder);
		provider.setMessageSource(messageSource);
		return provider;
	}
}
