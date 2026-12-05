package com.example.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.constant.UrlConst;
import com.example.demo.service.HistoryService;
import com.example.demo.service.MenuService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class HistoryController {

	private final HistoryService historyService;
	private final MenuService menuService;

	@GetMapping(UrlConst.HISTORY)
	public String view(Model model, Authentication authentication) {
		Integer loginId = menuService.getLoginId(authentication);
		historyService.setMenuData(model, loginId);
		return UrlConst.HISTORY;
	}
}
