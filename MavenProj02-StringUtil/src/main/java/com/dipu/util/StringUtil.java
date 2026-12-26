package com.dipu.util;

import java.util.StringTokenizer;

/**
 * Hello world!
 *
 */
public class StringUtil 
{
	
	public static int countWords(String text) {
		
		StringTokenizer tokenizer = new StringTokenizer(text," ");
		
		return tokenizer.countTokens();

	}
}
