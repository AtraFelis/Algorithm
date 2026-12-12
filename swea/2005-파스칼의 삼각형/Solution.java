import java.util.Scanner;

public class Solution {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();

		int t = sc.nextInt();
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append('\n');

			int n = sc.nextInt();
			int[][] mat = new int[n][n];

			for (int i = 0; i < n; i++) {
				for (int j = 0; j <= i; j++) {
					if (j == 0 || i == j) {
						mat[i][j] = 1;
					} else {
						mat[i][j] = mat[i - 1][j - 1] + mat[i - 1][j];
					}
				}
			}

			for (int i = 0; i < n; i++) {
				for (int j = 0; j <= i; j++) {
					sb.append(mat[i][j]).append(' ');
				}
				sb.append('\n');
			}
		}

		System.out.println(sb);
		sc.close();
	}
}
