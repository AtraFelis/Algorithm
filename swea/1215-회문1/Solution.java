import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		for (int tc = 1; tc <= 10; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());

			char[][] board = new char[8][8];
			for (int i = 0; i < 8; i++) {
				board[i] = br.readLine().toCharArray();
			}

			int ans = 0;
			for (int i = 0; i < board.length; i++) {
				for (int j = 0; j < board.length - n + 1; j++) {

					int start = j;
					int end = n + j - 1;

					// 행 검사
					boolean isPalindrome = true;
					while (start < end) {
						if (board[i][start++] != board[i][end--]) {
							isPalindrome = false;
							break;
						}
					}

					ans += isPalindrome ? 1 : 0;

					// 열 검사
					start = j;
					end = n + j - 1;
					isPalindrome = true;
					while (start < end) {
						if (board[start++][i] != board[end--][i]) {
							isPalindrome = false;
							break;
						}
					}
					ans += isPalindrome ? 1 : 0;
				}
			}
			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}