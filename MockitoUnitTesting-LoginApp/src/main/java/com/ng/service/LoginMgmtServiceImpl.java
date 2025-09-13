package com.ng.service;

import com.ng.dao.LoginDao;

public class LoginMgmtServiceImpl  implements ILoginMgmtService{

	private  LoginDao logindao ;
	public LoginMgmtServiceImpl(LoginDao logindao) {
		this.logindao = logindao;
	}
	public boolean login(String username, String password) {
		
			if(username.isBlank() || username==null || password.isBlank() || password==null) {
				throw new IllegalArgumentException("Invalid Credentials");
			}
			if(logindao.authenticate(username, password)==1) {
				return true;
			}else {
				return false;
			}
		
	}

		
		
}
