package com.dipu.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
//    @Test
//    public void shouldAnswerWithTrue() {
//        assertTrue(true);
//    }
	
	@Test
    public void testWithPositive() {
		
		int a = 10;
		int b = 20;
		
		int expected = 30;
		
		App app1 = new App();
		
		int actual = app1.sum(a, b);
		
        assertEquals(expected ,actual);
    }
	
	@Test
    public void testWithNegative() {
		
		int a = -10;
		int b = -20;
		
		int expected = -30;
		
		App app1 = new App();
		
		int actual = app1.sum(a, b);
		
        assertEquals(expected ,actual);
    }
	@Test
    public void testWithMixedValues() {
		
		int a = -10;
		int b = 20;
		
		int expected = 10;
		
		App app1 = new App();
		
		int actual = app1.sum(a, b);
		
        assertEquals(expected ,actual);
    }
}
