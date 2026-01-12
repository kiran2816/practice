package Pattern;

public class CentralTraingleNum {
	public static void main(String[] args) {
		int n =5;
		int num = 0;
		for(int i=1; i<=n; i++) {
			System.out.print(" ".repeat(n-num));
			int val = 1;
			for(int j=1; j<=i+num; j++) {
				if(j>i) {
					System.out.print(val--);
				}
				System.out.print(val++);
			}
			System.out.println();
			num++;
		}
	}
}
