import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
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
			int n = Integer.parseInt(st.nextToken());
			int m = Integer.parseInt(st.nextToken());

			Map<String, Integer> map = new HashMap<>();
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				String key = st.nextToken();
				int score = Integer.parseInt(st.nextToken());
				map.put(key, score);
			}

			int ans = 0;
			for (int i = 0; i < m; i++) {
				char[] ju = br.readLine().toCharArray();

				for (String str : map.keySet()) {
					boolean isWinning = true;
					for (int j = 0; j < 8; j++) {
						if (str.charAt(j) == '*' || str.charAt(j) == ju[j]) {
							continue;
						} else {
							isWinning = false;
							break;
						}
					}

					if (isWinning) {
						ans += map.get(str);
						break;
					}
				}
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}