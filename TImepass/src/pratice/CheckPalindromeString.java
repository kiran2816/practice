package pratice;

public class CheckPalindromeString {
	public static void main(String[] args) {
		System.out.println(check("Nitin"));
		String str = "hello";
		System.out.println(str.substring(0));
		System.out.println(str.substring(2,4));
	}
	
	static boolean check(String str) {
		int i=0,j=str.length()-1;
		
		while(i<j) {
			String left = str.substring(i, i+1);
			String right = str.substring(j, j+1);
			if(! left.equalsIgnoreCase(right)){
				return false;
			}
			i++;
			j--;
		}
		
		return true;
	}
}
