package pratice;

public class SwapNumWthOutVar {
	public static void main(String[] args) {
		int n1 = 1;
		int n2 = 1;
		
		System.out.println("n1 = "+n1 +"  "+"n2 = "+ n2);
		System.out.println("After Swap");
		
		n1 = n1 + n2;
		n2 = n1-n2;
		n1 = n1-n2;
		
		System.out.println("n1 = "+n1 +"  "+"n2 = "+ n2);
	}
}
