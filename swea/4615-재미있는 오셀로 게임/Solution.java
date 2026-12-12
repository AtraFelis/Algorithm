import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static int[][] board;
	private static int n;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			n = Integer.parseInt(st.nextToken());
			int m = Integer.parseInt(st.nextToken());

			board = new int[n + 1][n + 1];
			board[n / 2][n / 2] = 2;
			board[n / 2 + 1][n / 2] = 1;
			board[n / 2][n / 2 + 1] = 1;
			board[n / 2 + 1][n / 2 + 1] = 2;

//			for (int i = 1; i <= n; i++) {
//				System.out.println(Arrays.toString(board[i]));
//			}

			for (int i = 0; i < m; i++) {
				st = new StringTokenizer(br.readLine());
				int r = Integer.parseInt(st.nextToken());
				int c = Integer.parseInt(st.nextToken());
				int color = Integer.parseInt(st.nextToken());

				change(r, c, color);
			}

			int white = 0, black = 0;
			for (int i = 1; i <= n; i++) {
				for (int j = 1; j <= n; j++) {
					if (board[i][j] == 1)
						black++;
					else if (board[i][j] == 2)
						white++;
				}
			}

			sb.append(black).append(' ').append(white).append('\n');
		}

		System.out.println(sb);
	}

	private static void change(int r, int c, int color) {

		board[r][c] = color;

		// 12시부터 시계방향으로 8방향
		int[] dr = { -1, -1, 0, 1, 1, 1, 0, -1 };
		int[] dc = { 0, 1, 1, 1, 0, -1, -1, -1 };

		for (int i = 0; i < 8; i++) {
			int nr = r, nc = c;

			boolean needToChange = false;
			int[][] pos = new int[n][];

			int idx = 0;
			while (true) {
				nr += dr[i];
				nc += dc[i];

				pos[idx++] = new int[] { nr, nc };

				if (nr <= 0 || nr > n || nc <= 0 || nc > n) {
					break;
				}

				if (board[nr][nc] == 0)
					break;

				if (board[nr][nc] == color) {
					needToChange = true;
					break;
				}
			}

			for (int j = 0; j < idx && needToChange; j++) {
				board[pos[j][0]][pos[j][1]] = color;
			}
		}
	}
}
