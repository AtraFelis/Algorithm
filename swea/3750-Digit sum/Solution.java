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

			long n = Long.parseLong(br.readLine());

			while (n >= 10) {
				long sum = 0;
				while (n > 0) {
					sum += n % 10;
					n /= 10;
				}
				n = sum;
			}

			sb.append(n).append('\n');
		}

		System.out.println(sb);
	}
}