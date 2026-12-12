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
			int n = Integer.parseInt(st.nextToken()); // 도시 수
			int d = Integer.parseInt(st.nextToken()); // 제한 거리

			int[] cities = new int[n + 2];
			cities[0] = 1;
			cities[n + 1] = 1;
			
			st = new StringTokenizer(br.readLine());
			for (int i = 1; i <= n; i++) {
				cities[i] = Integer.parseInt(st.nextToken());
			}

			int ans = 0;
			int cnt = 0;
			for (int city : cities) {
				if(city == 1) {
					cnt = 0;
					continue;
				}
				
				if(++cnt == d) {
					ans++;
					cnt = 0;
				}
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}