import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	private static char[][] board;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		for (int tc = 1; tc <= 10; tc++) {
			int t = Integer.parseInt(br.readLine());
			sb.append('#').append(t).append(' ');

			board = new char[100][100];
			for (int i = 0; i < board.length; i++) {
				board[i] = br.readLine().toCharArray();
			}

			int ans = checkPalindrome();
			sb.append(ans).append('\n');
		}
		
		sb.deleteCharAt(sb.length() - 1);

		System.out.println(sb);
	}

	private static int checkPalindrome() {
		for (int curLen = 100; curLen > 0; curLen--) {
			for (int i = 0; i < board.length; i++) {
				for (int j = 0; j < board.length - curLen + 1; j++) {
					int start = j;
					int end = j + curLen - 1;
					boolean isPalindrome = true;
					while (start <= end) {
						if (board[i][start++] != board[i][end--]) {
							isPalindrome = false;
							break;
						}
					}
					if (isPalindrome)
						return curLen;

					start = j;
					end = j + curLen - 1;
					isPalindrome = true;
					while (start <= end) {
						if (board[start++][i] != board[end--][i]) {
							isPalindrome = false;
							break;
						}
					}
					if (isPalindrome)
						return curLen;
				}
			}
		}

		return 1;
	}
}