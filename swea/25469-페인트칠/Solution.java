import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 0; tc < t; tc++) {
			st = new StringTokenizer(br.readLine());
			int h = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());

			int rCnt = 0, cCnt = 0;
			String[] board = new String[h];
			for (int i = 0; i < h; i++) {
				board[i] = br.readLine();

			}

			for (int i = 0; i < h; i++) {
				if (board[i].contains("."))
					rCnt++;
			}

			for (int i = 0; i < w; i++) {
				for (int j = 0; j < h; j++) {
					if (board[j].charAt(i) == '.') {
						cCnt++;
						break;
					}
				}
			}

			if (rCnt == 0 && cCnt == 0) {
				sb.append(Math.min(h, w)).append('\n');
			} else {
				sb.append(h - rCnt + w - cCnt).append('\n');
			}
		}

		System.out.println(sb);
	}
}