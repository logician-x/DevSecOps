package com.ng.service;

import org.junit.jupiter.api.BeforeAll; 
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.ng.dao.LoginDao;



public class AppTest {
	
			private static LoginDao logindao ;
			private static LoginMgmtServiceImpl mgml ;
			
			@BeforeAll
			public static void setup() {
				logindao = Mockito.mock(LoginDao.class);
				mgml = new LoginMgmtServiceImpl(logindao);
			}
			
			@Test
			public void testWithValidCredentials() {
					Mockito.when(logindao.authenticate("raja", "rani")).thenReturn(1);
					mgml.login("raja", "rani");	
			}
			
}
