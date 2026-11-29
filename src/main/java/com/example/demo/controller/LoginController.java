package com.example.demo.controller;

import org.springframework.security.web.WebAttributes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.constant.UrlConst;
import com.example.demo.form.LoginForm;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class LoginController {

	private final HttpSession session;

	@GetMapping(UrlConst.LOGIN)
	public String view(Model model, LoginForm form) {
		// htmlから受け取るために箱を用意する（form)
		// modelはjavaからhtmlに渡すための入れ物
		model.addAttribute("errorMsg", "登録済みのユーザでログインしてください");
		return "login";
		// これでlogin.htmlを開くようになる（.htmlなくても判断してくれる）
	}

	@GetMapping(value = UrlConst.LOGIN, params = "error")
//	/login/?errorの?以降を識別してくれる設定
	public String viewWithWrror(Model model, LoginForm form) {
		var errorInfo = (Exception) session.getAttribute(WebAttributes.AUTHENTICATION_EXCEPTION);
		model.addAttribute("errorMsg", errorInfo.getMessage());
		return "login";
	}
}
