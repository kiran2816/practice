package pratice;

public class ReverseWordOfString {
	public static void main(String[] args) {
		System.out.println(reverse("I 123 am Coder "));
	}
	
	static String reverse(String str) {
		String newstr = "";
		StringBuilder sb = new StringBuilder();
		
		
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i) == ' ') {
				sb.append(newstr+" ");
				newstr="";
			}
			newstr = str.charAt(i) + newstr;
			
		}
		if(!(str.charAt(str.length()-1) == ' ')) {
			sb.append(newstr);
		}
		
		return sb.toString();
	}
}
