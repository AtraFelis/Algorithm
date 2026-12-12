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

			int d = Integer.parseInt(br.readLine());

			int ans = 0;
			if (d < 100) {
				ans = 0;
			} else if (d >= 100 && d < 1_000) {
				ans = 1;
			} else if (d >= 1_000 && d < 10_000) {
				ans = 2;
			} else if (d >= 10_000 && d < 100_000) {
				ans = 3;
			} else if (d >= 100_000 && d < 1_000_000) {
				ans = 4;
			} else {
				ans = 5;
			}

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
}