package com.example.demo.form;

import org.hibernate.validator.constraints.Length;

import lombok.Data;

//htmlとjavaの処理を繋いでるだけ（一時的な保持）
@Data
public class SignupForm {

	@Length(min = 3, max = 10)
	private String loginId;

	@Length(min = 8, max = 20)
	private String password;
}
