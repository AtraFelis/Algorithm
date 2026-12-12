import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static int ans;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {

			int n = Integer.parseInt(br.readLine());

			int[][] pos = new int[n][2];
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				pos[i][0] = Integer.parseInt(st.nextToken());
				pos[i][1] = Integer.parseInt(st.nextToken());
			}
			
			ans = 0;
			solution(pos, 0, 0);
			sb.append(ans).append('\n');;
		}
		
		System.out.println(sb);
	}

	private static int[] selectedIdx = new int[3];

	private static void solution(int[][] pos, int idx, int depth) {
		if (depth == 3) {
			int x1 = pos[selectedIdx[0]][0];
			int y1 = pos[selectedIdx[0]][1];

			int x2 = pos[selectedIdx[1]][0];
			int y2 = pos[selectedIdx[1]][1];

			int x3 = pos[selectedIdx[2]][0];
			int y3 = pos[selectedIdx[2]][1];
			
			boolean valid =
			        (x1 == x2 && y1 == y3) ||
			        (x1 == x3 && y1 == y2) ||
			        (x2 == x1 && y2 == y3) ||
			        (x2 == x3 && y2 == y1) ||
			        (x3 == x1 && y3 == y2) ||
			        (x3 == x2 && y3 == y1);

			if (!valid) {
			    return;
			}

			int area = (x1 * y2 + x2 * y3 + x3 * y1) - (y1 * x2 + y2 * x3 + y3 * x1);
			area = Math.abs(area);
			ans = Math.max(area, ans);
			
			return;
		}

		for (int i = idx; i < pos.length; i++) {
			selectedIdx[depth] = i;
			solution(pos, i + 1, depth + 1);
		}
	}
}