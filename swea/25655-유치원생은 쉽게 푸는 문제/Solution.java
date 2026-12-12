import java.util.Scanner;

public class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int t = sc.nextInt();
		for (int tc = 0; tc < t; tc++) {
			int x = sc.nextInt();

			String ans = "";
			if (x == 1)
				ans = "0";
			// 1개는 0
			// 2개는 8
			// 3 이상의 홀수 488888888...

			else if (x % 2 == 0) {
				for (int i = 0; i < x / 2; i++) {
					ans += "8";
				}
			} else {
				ans += "4";
				for (int i = 0; i < (x - 1) / 2; i++) {
					ans += "8";
				}
			}
			System.out.println(ans);
		}
		
		sc.close();
	}
}