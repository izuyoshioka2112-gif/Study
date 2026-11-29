package com.example.demo.controller;

import org.springframework.context.MessageSource;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.constant.UrlConst;
import com.example.demo.repository.UserInfoRepository;
import com.example.demo.service.MenuService;
import com.example.demo.service.StudyLabelService;
import com.example.demo.service.StudyRecordService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class HistoryController {

	private final UserInfoRepository userInfoRepository;
	private final StudyLabelService labelService;
	private final StudyRecordService recordService;
	private final MessageSource messageSource;
	private final MenuService menuService;

	@GetMapping(UrlConst.HISTORY)
	public String view(Model model, Authentication authentication) {
		Integer loginId = menuService.getLoginId(authentication);
		menuService.setMenuData(model, loginId);
		return UrlConst.HISTORY;
	}
}
