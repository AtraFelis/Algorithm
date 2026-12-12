import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());

			int ans = 0; // (0, 0)
			// 1사분면에 있는 점만 찾고 4배
			for (int x = 0; x <= n; x++) {
				for (int y = 0; y <= n; y++) {
					if (x * x + y * y <= n * n) {
						ans++;
					}
				}
			}

			ans -= n + 1; // 중복되는 축 위 점 삭제
			ans *= 4;
			ans += 1; // (0, 0)
			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}