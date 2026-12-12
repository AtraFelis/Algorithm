import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Solution {

	private static String[] keys = { "ZRO", "ONE", "TWO", "THR", "FOR", "FIV", "SIX", "SVN", "EGT", "NIN" };

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			Map<String, Integer> map = new HashMap<>();

			st = new StringTokenizer(br.readLine());

			sb.append(st.nextToken()).append(' ');
			int n = Integer.parseInt(st.nextToken());

			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				String key = st.nextToken();
				map.put(key, map.getOrDefault(key, 0) + 1);
			}
			
			for (String key : keys) {
				int cnt = map.get(key);
				for (int i = 0; i < cnt; i++) {
					sb.append(key).append(' ');
				}
			}

			sb.append('\n');
		}

		System.out.println(sb);
	}

}