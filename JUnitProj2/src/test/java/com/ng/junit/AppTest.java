package com.ng.junit;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;

@DisplayName("AppTest is testing")
public class AppTest
{
	
		private static BankService  bankservice= null;
		@BeforeAll
		public static void setUp() {
				System.out.println("AppTest.setUp()");
				bankservice = new BankService();
		}
		@BeforeEach
		public void beforeTest() {
			System.out.println("AppTest.beforeTest()");
		}
		@Test
		@DisplayName("With Big values")
		public void testCalInterestAmountWithBigValues() {
				double expected = 287999.0;
				double result = bankservice.calcInterestAmount(120000, 1.0, 12.0);
				assertEquals(expected,result);
		}
		@Test
		@DisplayName("With Small Values")
		public void testCalInterestAmountWithSmallValues() {
				double expected = 1200.0;
				double result = bankservice.calcInterestAmount(10000.0, 1.0, 12.0);
				assertEquals(expected,result);
		}
		
		@Test
		public void testCalInterestAmountWithZeroOrNegativeValues() {
				assertThrows(IllegalArgumentException.class, ()->{
					bankservice.calcInterestAmount(12000,-1,-20);
				});
		}
		
//		@Test
//		public void testCalInterestAmountTimer() {
//				assertTimeout(Duration.ofMillis(30015), ()->{
//					bankservice.calcInterestAmount(10000, 2.0,12)
//				});
//		}
		
	
}