package com.example.demo.controller;

import java.util.List;

import org.springframework.context.MessageSource;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.constant.MsgConstant;
import com.example.demo.constant.UrlConst;
import com.example.demo.entity.StudyLabelEntity;
import com.example.demo.entity.UserInfoEntity;
import com.example.demo.repository.UserInfoRepository;
import com.example.demo.service.StudyLabelService;
import com.example.demo.util.AppUtil;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class SettingController {
	private final UserInfoRepository userInfoRepository;
	private final StudyLabelService service;
	private final MessageSource messageSource;

	@GetMapping(UrlConst.SETTING)
	public String view(Model model, Authentication authentication) {
		// Authenticationがセキュリティからログインしてるユーザ情報を取得

		String userId = authentication.getName();
		UserInfoEntity user = userInfoRepository.findByLoginId(userId).orElseThrow();
		Integer loginId = user.getId();
		List<StudyLabelEntity> labelList = service.getLabels(loginId);
		model.addAttribute("labelList", labelList);
		String message = AppUtil.getMessage(messageSource, MsgConstant.DATA_LABEL_ERROR);
		model.addAttribute("errorMsg", message);
		return "setting";
	}

	@PostMapping("/label/add")
//	@RequestParamがhtmlと対応してる
	public String addLabe(@RequestParam String labelName, Authentication authentication) {
		String login = authentication.getName(); // セキュリティからログインしてる名前を取り出す
		UserInfoEntity user = userInfoRepository.findByLoginId(login).orElseThrow(); // エラーのクラスを呼び出してエラーを作る
		// 名前を元にそのユーザ情報を全て受け取る
		Integer loginId = user.getId(); // Idだけ出す

		service.addLabel(loginId, labelName);

		return "redirect:/setting";
	}

	@PostMapping("/label/delete")
	public String deleteLabel(@RequestParam Integer id) {
		service.daleteLabel(id);
		return "redirect:/setting";
	}
}
