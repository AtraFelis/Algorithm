import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	// 최대가 10,000이므로 대충 초과하지 않을 정도로 크기 선언
	public static int[][] coordinate = new int[301][301];

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		coordinate[1][1] = 1;
		int val = 1;
		int x = 1, y = 1;
		int startY = 1;
		while (true) {
			coordinate[x][y] = val++;
			x++;
			y--;

			if (y == 0) {
				x = 1;
				y = ++startY;
			}

			if (y == 300)
				break;
		}

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());

			int p = Integer.parseInt(st.nextToken());
			int q = Integer.parseInt(st.nextToken());

			int ans = star(p, q);
			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}

	private static int star(int p, int q) {
		int[] pos1 = ampersand(p);
		int[] pos2 = ampersand(q);

		int[] pos = { pos1[0] + pos2[0], pos1[1] + pos2[1] };
		return hash(pos[0], pos[1]);
	}

	private static int hash(int i, int j) {
		return coordinate[i][j];
	}

	private static int[] ampersand(int number) {
		for (int i = 1; i < coordinate.length; i++) {
			for (int j = 1; j < coordinate.length; j++) {
				if (coordinate[i][j] == number) {
					return new int[] { i, j };
				}
			}
		}

		return null;
	}

}
