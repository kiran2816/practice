package pratice;

public class CountWhiteSpace {
	public static void main(String[] args) {
		System.out.println(countSpace("hello world"));
	}
	
	static int countSpace(String str) {
		int count =0;
		
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i) == ' ') {
				count++;
			}
		}
		
		return count;
	}
}
