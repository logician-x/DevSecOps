package com.ng.service;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;

import com.ng.mgmt.BankManagement;

public class TestBank {

	        @Mock
			private static Bank bank;
	        @InjectMocks
			private static BankManagement bgmt;
			
			@BeforeAll
			public static void setValues() {
				System.out.println("TestBank.setValues()");
				MockitoAnnotations.openMocks(new TestBank());
			}
			@Test
			public void testDepositWithValidValues() {
					
				  Mockito.when(bank.deposit(15000.0)).thenReturn(true);
				 assertTrue(bgmt.deposit(15000));
				  
			}
			@Test
			public void testDepositWithInValidValues() {
				  Mockito.when(bank.deposit(-1500)).thenReturn(false);
				  assertFalse(  bgmt.deposit(-1500));
			}
		
			@Mock 
			private static List<String> mock;
			@Spy 
			private static List<String> spy;
			@Test
			public void testPredefinedClass() {
				   mock.add("NAGESH");
				   spy.add("aditya");
				   Mockito.when(mock.size()).thenReturn(10);
				  Mockito.when(spy.size()).thenReturn(10);
				  System.out.println(mock.size()+":"+spy.size()); 
				
			}
		
}
