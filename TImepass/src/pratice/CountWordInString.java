package pratice;

public class CountWordInString {
	public static void main(String[] args) {
		System.out.println(countWord(""));
	}
	
	static int countWord(String str) {
		int count =0;
		if(str.length() >= 1) {
			count++;
		}
		for(int i=0; i<str.length()-1; i++) {
			if(Character.isLetterOrDigit(str.charAt(i)) && str.charAt(i+1) == ' ') {
				count++;
			}
		}
		
		return count;
	}
}
