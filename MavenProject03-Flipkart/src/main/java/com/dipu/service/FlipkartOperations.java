package com.dipu.service;

import com.dipu.util.StringUtil;

/**
 * Hello world!
 *
 */
public class FlipkartOperations 
{
    public static void main( String[] args )
    { 	
    	int tokenCount = StringUtil.countWords("Hello, How are you ??");
    	
        System.out.println( "Words Count is :: " + tokenCount);
    }
}
