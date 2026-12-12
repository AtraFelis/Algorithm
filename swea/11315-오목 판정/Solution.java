import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	private static char[][] board;
	private static int n;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			n = Integer.parseInt(br.readLine());
			board = new char[n][n];

			for (int i = 0; i < n; i++) {
				board[i] = br.readLine().toCharArray();
			}

			String ans = "NO";
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					if (board[i][j] != '.' && isFive(i, j)) {
						ans = "YES";
						break;
					}
				}
			}
			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}

	private static boolean isFive(int r, int c) {
		int[] dr = { -1, -1, 0, 1, 1, 1, 0, -1 };
		int[] dc = { 0, 1, 1, 1, 0, -1, -1, -1 };

		for (int i = 0; i < 8; i++) {
			int nr = r;
			int nc = c;
			int cnt = 1; // 자기자신 포함해서 카운트 시작
			while (true) {
				nr += dr[i];
				nc += dc[i];

				if (nr < 0 || nr >= n || nc < 0 || nc >= n)
					break;

				if (board[nr][nc] == '.')
					break;

				if (board[nr][nc] == 'o' && ++cnt >= 5) {
					return true;
				}
			}
		}

		return false;
	}
}