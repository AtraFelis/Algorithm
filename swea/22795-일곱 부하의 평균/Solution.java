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

			int max = 0;
			int sum = 0;
			for (int i = 0; i < 6; i++) {
				int height = Integer.parseInt(st.nextToken());
				max = Math.max(height, max);
				sum += height;
			}

			while (true) {
				int avg = sum + ++max;
				if (avg % 7 == 0)
					break;
			}

			sb.append(max).append('\n');
		}

		System.out.println(sb);
	}
}