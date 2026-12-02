package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.constant.UrlConst;
import com.example.demo.entity.Study_recordEntity;
import com.example.demo.repository.UserInfoRepository;
import com.example.demo.service.MenuService;
import com.example.demo.service.StudyRecordService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ReviewController {
	private final UserInfoRepository userInfoRepository;
	private final StudyRecordService recordService;
	private final MenuService menuService;

//	振り返り
	@GetMapping("/record/get/review")
	public String getReview(@RequestParam Integer recordId, Model model, Authentication authentication) {

		Integer loginId = menuService.getLoginId(authentication);
		// htmlに必要なデータ
		menuService.setMenuData(model, loginId);
		// 選択したデータの取得
		Study_recordEntity study = recordService.getRecord(recordId);
		model.addAttribute("study", study);
		model.addAttribute("editMode", false);
		model.addAttribute("reviewMode", true);
		return UrlConst.MENU;
	}

	@PostMapping("/record/post/review")
	public String addReview(@RequestParam LocalDate studyDate, @RequestParam List<Integer> labelId,
			@RequestParam String reviewMemo, Authentication authentication) {

		return UrlConst.MENU;
	}
}
