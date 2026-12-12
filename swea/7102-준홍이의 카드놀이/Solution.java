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
			int n = Integer.parseInt(st.nextToken());
			int m = Integer.parseInt(st.nextToken());

			int[] counting = new int[n + m + 1];
			for (int i = 1; i <= n; i++) {
				for (int j = 1; j <= m; j++) {
					counting[i + j]++;
				}
			}

			int max = 0;
			for (int i = 1; i < counting.length; i++) {
				max = Math.max(max, counting[i]);
			}

			for (int i = 1; i < counting.length; i++) {
				if (counting[i] == max) {
					sb.append(i).append(' ');
				}
			}

			sb.append('\n');
		}

		System.out.println(sb);
	}
}