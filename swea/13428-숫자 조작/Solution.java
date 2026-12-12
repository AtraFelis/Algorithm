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

			char[] n = br.readLine().toCharArray();

			int min = Integer.valueOf(String.valueOf(n));
			int max = Integer.valueOf(String.valueOf(n));

			for (int i = 0; i < n.length - 1; i++) {
				for (int j = i + 1; j < n.length; j++) {
					if (i == 0 && n[j] == '0') {
						continue;
					}

					char tmp = n[i];
					n[i] = n[j];
					n[j] = tmp;

					int value = Integer.valueOf(String.valueOf(n));
					min = Math.min(min, value);
					max = Math.max(max, value);

					tmp = n[i];
					n[i] = n[j];
					n[j] = tmp;
				}
			}

			sb.append(min).append(' ').append(max).append('\n');
		}

		System.out.println(sb);
	}
}