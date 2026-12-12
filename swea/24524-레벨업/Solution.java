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

			int n = Integer.parseInt(br.readLine());
			int[] cp = new int[n + 1]; // 체크포인트
			int[] dist = new int[n]; // i : cp[i] - cp[i+1]
			st = new StringTokenizer(br.readLine());
			for (int i = 1; i <= n; i++) {
				cp[i] = Integer.parseInt(st.nextToken());
			}

			for (int i = 1; i < n; i++) {
				dist[i] = cp[i] - cp[i + 1]; // 1 -> 2, ... , n-1 -> n
			}

			int ans = Integer.MAX_VALUE;
			for (int i = 1; i < n - 1; i++) {
				int sum = 0;
				for (int j = 1; j < n; j++) {
					if (j == i) {
						sum += Math.abs(dist[j] + dist[j + 1]);
						j++;
					} else {
						sum += Math.abs(dist[j]);
					}
				}
				ans = Math.min(ans, sum);
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}