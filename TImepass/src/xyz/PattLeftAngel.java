package xyz;

public class PattLeftAngel {
	public static void main(String[] args) {
		int num = 5;
		
		for(int i=1; i<=num; i++) {
			System.out.println(" ".repeat(num-i) + "*".repeat(i));
		}
	}
}
