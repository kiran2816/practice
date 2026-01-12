package pratice;

public class ConvertLowerToUpperWiseVersa {
	public static void main(String[] args) {
		System.out.println(convert("HellO 123@"));
	}
	
	static String convert(String str) {
		StringBuilder sb = new StringBuilder();
		for(int i=0; i<str.length(); i++) {
			char ch = str.charAt(i);
			if(Character.isUpperCase(ch)) {
				sb.append(Character.toLowerCase(ch));
			}
			else if(Character.isLowerCase(ch)) {
				sb.append(Character.toUpperCase(ch));
			}
			else {
				sb.append(ch);
			}
		}
		
		
		return sb.toString();
	}
}
