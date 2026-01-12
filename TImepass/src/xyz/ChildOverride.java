package xyz;

public class ChildOverride extends ParentOverride {
	public void m1() {
		System.out.println("Child");
	}
	
	public static void main(String[] args) {
		ParentOverride a = new ParentOverride();
		
		a.m1();
	}
}
