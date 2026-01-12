package xyz;

public class PattPyramid {
	public static void main(String[] args) {
		int num = 5;
		 
		for(int i=1; i<=num; i++) {
			//String str = Integer.toString(i) +" ";
			System.out.println(" ".repeat(num -i) + (Integer.toString(i)+" ").repeat(i));
		}
	}
}
