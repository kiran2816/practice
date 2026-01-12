package xyz;

public class Child extends AbstarctionExm {

	@Override
	public void add() {
		System.out.println("Add");
	}

	@Override
	public void multiple() {
		System.out.println("multiple");
	}
	
	
	public static void main(String[] args) {
		Encapsulation obj = new Encapsulation();
		obj.setX(20);
	}
}
