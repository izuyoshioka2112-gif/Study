package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.example.demo.common.RecordSetDate;
import com.example.demo.entity.RecordLabelEntity;
import com.example.demo.entity.RecordLabelId;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SaveDateService {
//	保存用道具
	public <T extends RecordSetDate, ID> void setDate(JpaRepository<T, ID> repository, T entity, Integer loginId,
			LocalDate studyDate, String memo) {
		entity.setLoginId(loginId);
		entity.setDate(studyDate);
		entity.setMemo(memo);
		repository.save(entity);
	}

	public <T, Id> void satLabels(JpaRepository<T, ID> repository, Integer recordId, List<Integer> labelId) {
		for (Integer study_id : labelId) {
			RecordLabelId id = new RecordLabelId();
			id.setRecordId(recordId);
			id.setStudyId(study_id);
			RecordLabelEntity entity = new RecordLabelEntity();
			entity.setId(id); // 複合主キーとして仮保存
			repository.save(entity);
		}
	}
}
