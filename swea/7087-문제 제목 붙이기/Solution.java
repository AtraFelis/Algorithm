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
			boolean[] check = new boolean[26];

			for (int i = 0; i < n; i++) {
				int idx = br.readLine().charAt(0) - 'A';
				check[idx] = true;
			}

			int ans = 0;
			for (boolean b : check) {
				if (b)
					ans++;
				else
					break;
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}