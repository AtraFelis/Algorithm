import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append('\n');

			int n = Integer.parseInt(br.readLine());

			int[] change = { 50_000, 10_000, 5_000, 1_000, 500, 100, 50, 10 };

			for (int i : change) {				
				sb.append(n / i).append(' ');
				n %= i;
			}
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}