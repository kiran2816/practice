package pratice;

public class CompressString {
	public static void main(String[] args) {
		System.out.println(compress("aabbccdd"));
	}
	
	public static String compress(String str) {
		String newstr ="";
		int count;
		
		for(int i=0; i<str.length(); i++) {
			count =1;
			newstr = newstr + str.charAt(i);
			
			while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)) {
				count++;
				i++;
			}
			
			if(count != 1) {
				newstr = newstr+count;
			}
		}
		
		
		
		return newstr;
		
	}
}
