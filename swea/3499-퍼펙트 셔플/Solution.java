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

			int n = Integer.parseInt(br.readLine());
			String[] deck = new String[n];

			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				deck[i] = st.nextToken();
			}

			int idx = n % 2 == 0 ? n / 2 : n / 2 + 1;
			for (int i = 0; i < idx; i++) {
				sb.append(deck[i]).append(' ');

				if (idx + i < n)
					sb.append(deck[idx + i]).append(' ');
			}

			sb.append('\n');
		}

		System.out.println(sb);
	}
}