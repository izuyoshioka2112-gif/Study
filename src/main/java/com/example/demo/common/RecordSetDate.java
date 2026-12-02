package com.example.demo.common;

import java.time.LocalDate;

//インターフェース
public class RecordSetDate {
	public interface RecordDate {

		void setLoginId(Integer loginId);

		void setDate(LocalDate date);

		void setMemo(String memo);
	}
//　本当はラベル保存するのも共通にしたかった
}