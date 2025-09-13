package com.ng.main;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AppTest
{	
			private static College college;
	     @BeforeAll
	     public static void  setUp() {
	    	 System.out.println("test started");
	    	 college = new College();
	     }
	     
	     @Test
	     public void testWithValidValues() {
	    	 String result = college.Enrol(2025, 85);
	    	 assertEquals("Applicable",result);
	     }
	     @Test
	     public void testWithInValidValues() {
	    	 String result = college.Enrol(2025, 80);
	    	 assertEquals("Not Applicable",result);
	     }
	     
}