import java.util.Scanner;

public class Solution {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		for (int tc = 1; tc <= 10; tc++) {
			int t = sc.nextInt();
			
			int n = sc.nextInt();
			int m = sc.nextInt();
			
			int ans = pow(n, m);
			
			System.out.printf("#%d %d\n", t, ans);
		}
		
		sc.close();
	}

	private static int pow(int n, int m) {
		if(m == 1) {
			return n;
		}
		
		return n * pow(n, --m);
	}
}