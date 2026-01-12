package Pattern;

public class RightTrianglepaatt {
	public static void main(String[] args) {
		int n =5;
		for(int i=1; i<=n; i++) {
			int print = i;
			for(int j=1; j<=i+1; j++) {
				if(j==1) {
					System.out.print(" ".repeat(n-i));
				}
				else {
					System.out.print(print-- +"");
				}
			}
			System.out.println();
		}
	}
}
