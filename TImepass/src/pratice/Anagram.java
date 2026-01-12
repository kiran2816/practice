package pratice;

import java.util.Arrays;
import java.util.Collections;

public class Anagram {
	public static void main(String[] args) {
		String str = "abc";
		String str2 = "cba"
				+ "";
		System.out.println(isAnagram(str,str2));
		System.out.println(sort(str));
		System.out.println(sort(str2));
		
		
	}
	
	static boolean isAnagram(String firststr, String secondstr) {
		if(firststr.length() != secondstr.length()) {
			return false;
		}
	
		else if(Anagram.sort(firststr).equals(Anagram.sort(secondstr))) {
			return true;
		}
		
		return false;
	}
	
	static String sort(String str) {
		char[] ch = str.toLowerCase().toCharArray();
		int small = 0;
		
		for(int i=0; i<ch.length; i++) {
			for(int j=0; j<ch.length; j++) {
				if(ch[small] > ch[j]) {
					small = j;
				}
			}
			
				char temp = ch[i];
				ch[i] = ch[small];
				ch[small] = temp;
			
		}
		
		return new String(ch);
	}
}
