package com.ng.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class AppTest {

	private static Arithmetic ar= null;
	@BeforeAll
	public  static void setup() {
		System.out.println("AppTest.setup()");
	   ar = new Arithmetic();
	}
	
	@Test
	public void TestWithPositive() {
		ar=  new Arithmetic();
		float expected  = 30.0f;
		float actual = ar.sum(10.0f	, 20.0f);
		assertEquals(actual,expected);
	}
	@Test
	public void TestWithNegative() {
		ar=  new Arithmetic();
		float expected  = -30.0f;
		float actual = ar.sum(-10.0f	,- 20.0f);
		assertEquals(actual,expected,5f,"Please check values");
	}
	@Test
	public void TestWithZeroes() {
		ar=  new Arithmetic();
		float expected  = 0f;
		float actual = ar.sum(0f,0f);
		assertEquals(actual,expected);
	}
	@Test
	public void TestWithMixedValues() {
		ar=  new Arithmetic();
		float expected  = -10f;
		float actual = ar.sum(10f,-20f);
		assertEquals(actual,expected);
	}
	
	@AfterAll
	public static void tearDown() {
		System.out.println("AppTest.tearDown()");
		ar = null;
	}
	
}
