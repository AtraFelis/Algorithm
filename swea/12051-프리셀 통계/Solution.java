import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			long n = Long.parseLong(st.nextToken());
			int perD = Integer.parseInt(st.nextToken()); // 오늘 승률
			int perG = Integer.parseInt(st.nextToken()); // 전체 승률

			long minDWin = perD;
			long minDLose = 100 - perD;
			for (int i = 2; i <= 10; i++) {
				while (minDWin % i == 0 && minDLose % i == 0) {
					minDWin /= i;
					minDLose /= i;
				}
			}

			boolean possible = true;

			if (minDWin + minDLose > n)
				possible = false;

			if (perG == 0 && minDWin != 0) {
				possible = false;
			}

			if (perG == 100 && minDLose != 0) {
				possible = false;
			}

			sb.append(possible ? "Possible" : "Broken").append('\n');
		}

		System.out.println(sb);
	}
}