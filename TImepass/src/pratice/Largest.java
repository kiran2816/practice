package pratice;

public class Largest {
	public static int large(int[] num) {
		if(num == null || num.length == 0) {
			return -1;
		}
		
		int large = num[0];
		for(int i=1; i<num.length; i++) {
			if(large<num[i]) {
				large = num[i];
			}
		}
		
		return large;
	}
	
	public static void main(String[] args) {
		int[] num = {};
		
		System.out.println(large(num));
	}
	
}
