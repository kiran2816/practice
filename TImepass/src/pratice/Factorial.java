package pratice;

public class Factorial {
	public static void main(String[] args) {
		System.out.println(fact(31));
	}
	
	public static long fact(int num) {
		long facto = 1;
		if(num <= 0) {
			return -1;
		}
		
		for(int i=1; i<=num; i++) {
			facto *= i;
		}
		return facto;
	}
}
