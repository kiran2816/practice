package pratice.string.program;

public class ReverseWordsAndMaintainSpace {
	public static void main(String[] args) {
		String str = "i love india";
		System.out.println(reverseWords(str));
	}
	
	public static String reverseWords(String str) {
		String temp="";
		String result="";
		int j=0;
		String[] arr = str.split("\\s+");
		for(int i=arr.length-1; i>=0; i--) {
			if(!arr[i].equals(" ")) {
				temp = temp+arr[i];
			}
		}
		
		for(int i=0; i<str.length(); i++) {
			if(str.charAt(i) == ' ') {
				result = result+" ";
			}else {
				result = result+temp.charAt(j++);
			}
		}
		return result;
	}
}
