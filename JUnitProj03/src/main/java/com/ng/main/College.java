package com.ng.main;

public class College {

			public String Enrol(int pyear,double marks) {
				if(pyear<=0 || marks<=0) {
					 throw new IllegalArgumentException("Invalid Argument");
				}
				else if(pyear==2025 && marks>=85) {
						return "Applicable";
				} else {
					return "Not Applicable";
				}
			}
		
}
