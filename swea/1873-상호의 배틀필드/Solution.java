import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	private static char[][] map;
	private static int curR;
	private static int curC;
	private static int h;
	private static int w;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			h = Integer.parseInt(st.nextToken());
			w = Integer.parseInt(st.nextToken());

			map = new char[h][w];
			curR = 0;
			curC = 0;
			for (int i = 0; i < h; i++) {
				char[] chars = br.readLine().toCharArray();
				for (int j = 0; j < chars.length; j++) {
					map[i][j] = chars[j];
					if (map[i][j] == '<' || map[i][j] == '>' || map[i][j] == '^' || map[i][j] == 'v') {
						curR = i;
						curC = j;
					}
				}
			}
			
			// n 날리기
			Integer.parseInt(br.readLine());
			char[] cmds = br.readLine().toCharArray();

			for (char cmd : cmds) {
				switch (cmd) {
				case 'S':
					shoot();
					break;
				default:
					move(cmd);
					break;
				}
			}

			for (int i = 0; i < h; i++) {
				for (int j = 0; j < w; j++) {
					sb.append(map[i][j]);
				}
				sb.append('\n');
			}
		}

		System.out.println(sb);
	}

	private static int[] dr = new int[] { 0, 0, -1, 1 };
	private static int[] dc = new int[] { -1, 1, 0, 0 };

	private static void move(char dir) {
		int d = 0;
		if (dir == 'L') {
			d = 0;
			map[curR][curC] = '<';
		} else if (dir == 'R') {
			d = 1;
			map[curR][curC] = '>';
		} else if (dir == 'U') {
			d = 2;
			map[curR][curC] = '^';
		} else if (dir == 'D') {
			d = 3;
			map[curR][curC] = 'v';
		}

		int nr = curR + dr[d];
		int nc = curC + dc[d];

		if (nr < 0 || nr >= h || nc < 0 || nc >= w) {
			return;
		}

		if (map[nr][nc] == '.') {
			map[nr][nc] = map[curR][curC];
			map[curR][curC] = '.';
			curR = nr;
			curC = nc;
		}
	}

	private static void shoot() {
		int d = 0;
		if (map[curR][curC] == '<') {
			d = 0;
		} else if (map[curR][curC] == '>') {
			d = 1;

		} else if (map[curR][curC] == '^') {
			d = 2;

		} else if (map[curR][curC] == 'v') {
			d = 3;
		}

		int nr = curR;
		int nc = curC;

		while (true) {
			nr += dr[d];
			nc += dc[d];

			if (nr < 0 || nr >= h || nc < 0 || nc >= w || map[nr][nc] == '#') {
				return;
			}

			if (map[nr][nc] == '.' || map[nr][nc] == '-') {
				continue;
			}

			if (map[nr][nc] == '*') {
				map[nr][nc] = '.';
				return;
			}
		}
	}
}