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
			st = new StringTokenizer(br.readLine());
			int b = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());
			int x = Integer.parseInt(st.nextToken());
			int y = Integer.parseInt(st.nextToken());
			int z = Integer.parseInt(st.nextToken());

			// 같은 색 바구니에 같은 색 공을 넣는 경우
			int ans1 = 0;
			ans1 += x * b + y * w;

			// 최대한 교차해서 넣는 경우 (z점을 최대한 얻는 경우)
			int ans2 = 0;
			ans2 += 2 * z * (b < w ? b : w);
			ans2 += b < w ? y * (w - b) : x * (b - w);

			sb.append(Math.max(ans1, ans2)).append('\n');
		}

		System.out.println(sb);
	}
}