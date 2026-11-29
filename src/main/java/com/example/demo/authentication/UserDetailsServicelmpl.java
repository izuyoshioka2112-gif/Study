package com.example.demo.authentication;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.example.demo.repository.UserInfoRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
//UserDetailsServiceはユーザー情報を読み込む決まりに沿う決まり
public class UserDetailsServicelmpl implements UserDetailsService {

	private final UserInfoRepository repository;

	// ここがモロセキュリティの処理が出てくる
	// ログインIDを受け取り、DBからユーザーを探して、Spring Securityに渡す
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		if (username == null || username.isBlank()) {
			throw new UsernameNotFoundException("");
			// UsernameNotFoundExceptionはエラーをSpringSecurityに伝える役割
		}

		var userInfo = repository.findByLoginId(username).orElseThrow(() -> new UsernameNotFoundException(username));
		// ログインIDでDBを検索。見つからなければthrowでユーザーがDBに見つからないことをSpring Securityに伝える
		// 見つけたユーザー情報をSpring Securityに渡す
		return User.withUsername(userInfo.getLoginId()).password(userInfo.getPassword()).roles("USER").build();
		// Userに対して情報をセットしている。rolesは権限
	}

}
