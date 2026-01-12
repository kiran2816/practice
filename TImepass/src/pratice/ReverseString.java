package pratice;

public class ReverseString {
	public static void main(String[] args) {
		System.out.println(reverseString("Hell  o"));
	}
	
	public static String reverseString(String str) {
		StringBuilder sb = new StringBuilder(str);
		int i=0, j=str.length()-1;
		
		while(i<j) {
			char temp = sb.charAt(i);
			sb.setCharAt(i, sb.charAt(j));
			sb.setCharAt(j, temp);
			i++;
			j--;
		}
		
		return sb.toString();
	}
}
