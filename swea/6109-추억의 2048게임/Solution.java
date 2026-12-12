import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static int[][] board;
	private static int n;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc);

			st = new StringTokenizer(br.readLine());
			n = Integer.parseInt(st.nextToken());
			String cmd = st.nextToken();

			board = new int[n][n];
			for (int i = 0; i < board.length; i++) {
				st = new StringTokenizer(br.readLine());
				for (int j = 0; j < board.length; j++) {
					board[i][j] = Integer.parseInt(st.nextToken());
				}
			}

			move(cmd);

			for (int i = 0; i < board.length; i++) {
				sb.append('\n');
				for (int j = 0; j < board.length; j++) {
					sb.append(board[i][j]).append(' ');
				}
			}
			sb.append('\n');
		}
		System.out.println(sb);
	}

	private static int[][] dirs = new int[][] { { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };
	private static boolean[][] changed;

	private static void move(String cmd) {
		changed = new boolean[n][n];

		if (cmd.equals("up")) {
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					reflect(dirs[0], j, i);
				}
			}
		} else if (cmd.equals("down")) {
			for (int i = 0; i < n; i++) {
				for (int j = n - 1; j >= 0; j--) {
					reflect(dirs[1], j, i);
				}
			}
		} else if (cmd.equals("right")) {
			for (int i = 0; i < n; i++) {
				for (int j = n - 1; j >= 0; j--) {
					reflect(dirs[2], i, j);
				}
			}
		} else if (cmd.equals("left")) {
			for (int i = 0; i < n; i++) {
				for (int j = 0; j < n; j++) {
					reflect(dirs[3], i, j);
				}
			}
		}
	}

	private static void reflect(int[] dir, int cr, int cc) {
		if (board[cr][cc] == 0)
			return;

		int nr = cr;
		int nc = cc;
		while (true) { // 해당 방향으로 갈 수 있는 최대치로 이동
			nr += dir[0];
			nc += dir[1];

			if (nr < 0 || nr >= n || nc < 0 || nc >= n)
				break;

			if (board[nr][nc] == 0) {
				board[nr][nc] = board[cr][cc];
				board[cr][cc] = 0;
				cr = nr;
				cc = nc;
			} else {
				if (!changed[nr][nc] && board[nr][nc] == board[cr][cc]) {
					board[nr][nc] *= 2;
					board[cr][cc] = 0;
					changed[nr][nc] = true;
				}
				break;
			}
		}
	}
}
