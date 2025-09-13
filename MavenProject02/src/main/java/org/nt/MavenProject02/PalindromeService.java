package org.nt.MavenProject02;

public class PalindromeService {
	
			public boolean isPalindrome(String word) {
				    return word.equalsIgnoreCase(new StringBuilder(word).reverse().toString());
			}
	
}
