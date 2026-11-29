package com.example.demo.util;

import java.util.Locale;

// メッセージを引っ張ってきて日本語にパッケージング

import org.springframework.context.MessageSource;

public class AppUtil {
	public static String getMessage(MessageSource messageSource, String key, Object... params) {
		return messageSource.getMessage(key, params, Locale.JAPAN);
//		キーを使ってメッセージを受け取る
//		paramsは可変長引数
	}
}
