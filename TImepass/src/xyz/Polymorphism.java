package xyz;

public class Polymorphism {
	
	public static void m1() {
		System.out.println("no argument");
	}
	
	public static void m1(int x) {
		System.out.println("Argument");
	}
	
	public static void main(String[] args) {
		m1();
		m1(10);
	}

}
