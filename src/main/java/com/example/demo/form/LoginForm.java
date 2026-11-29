package com.example.demo.form;

import lombok.Data;

//htmlとjavaの処理を繋いでるだけ（一時的な保持）
@Data
public class LoginForm {
	private String loginId;
	private String password;
}
