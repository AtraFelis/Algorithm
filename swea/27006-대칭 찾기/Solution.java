import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			int n = Integer.parseInt(br.readLine());

			char[][] board = new char[n][n];
			for (int i = 0; i < n; i++) {
				board[i] = br.readLine().toCharArray();
			}

			// O(N^3) : A, B 전부 완탐  (내부 계산은 배열 절반만 하므로 N)
			int ans = 0;
			for (int A = 0; A < n; A++) {
				for (int B = 0; B < n; B++) {

					boolean isSymmetry = true;
					for (int i = 0; i < n; i++) {
						for (int j = i + 1; j < n; j++) {
							int r = i + A >= n ? i + A - n : i + A;
							int c = j + B >= n ? j + B - n : j + B;

							if (board[r][c] != board[c][r]) {
								isSymmetry = false;
								break;
							}
						}

						if (!isSymmetry)
							break;
					}
					
					if(isSymmetry)
						ans++;
				}
			}
			sb.append(ans).append('\n');

		}
		
		System.out.println(sb);
	}
}