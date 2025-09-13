package com.ng.mgmt;

import com.ng.service.Bank;

public class BankManagement {

			
			private Bank bank;
			public BankManagement(Bank bank) {
				this.bank = bank;
			}
			
			public double getAmount() {
				return bank.getAmount();
			}
			public boolean withdraw(double amount) {			
				if(bank.deposit(amount)) {
						return true;
				}
					else {
						return false;
					}
			}
			public boolean deposit(double amount) {
					
				 return bank.deposit(amount);
					
			}
		
}
