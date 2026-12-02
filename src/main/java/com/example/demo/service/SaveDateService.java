package com.example.demo.service;

import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo.common.RecordSetDate;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SaveDateService {

//	保存用道具
	public <T extends RecordSetDate.RecordDate, ID> void setDate(JpaRepository<T, ID> repository, T entity,
			Integer loginId, LocalDate studyDate, String memo) {
		entity.setLoginId(loginId);
		entity.setDate(studyDate);
		entity.setMemo(memo);
		repository.save(entity);
	}
}
