package pratice;

public class CheckPalindromeWordInString {
	public static void main(String[] args) {
		String str = " 121 nb nitin caac  ";
		System.out.println(checkWordsOfString(str));
		
	}
	
	
	static String checkWordsOfString(String str) {
		String[] words = str.split(" ");
		
		for(int i=0; i<words.length; i++) {
			if(!isPalindrome(words[i])) {
				return "All words in string are not Palindrome";
			}
		}
		
		return "All words in String are Palindrome";
	}
	
	
	static boolean isPalindrome(String str) {
		int i=0, j=str.length()-1;
		
		while(i<j) {
			String right = str.substring(i,i+1);
			String left = str.substring(j,j+1);
			
			if(!right.equalsIgnoreCase(left)) {
				return false;
			}
			i++;
			j--;
		}
		
		
		return true;
	}
}
