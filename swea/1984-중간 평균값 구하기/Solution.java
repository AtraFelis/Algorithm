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

			int sum = 0, max = 0, min = 10000;
			for (int i = 0; i < 10; i++) {
				int input = Integer.parseInt(st.nextToken());

				sum += input;
				max = Math.max(max, input);
				min = Math.min(min, input);
			}
			
			sum -= max + min;
			
			sb.append(Math.round((double)sum / 8)).append('\n');
		}
		
		System.out.println(sb);
	}
}