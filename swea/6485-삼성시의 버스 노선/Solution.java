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
			
			int[] stops = new int[5001];
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				int A = Integer.parseInt(st.nextToken());
				int B = Integer.parseInt(st.nextToken());
				
				for (int j = A; j <= B; j++) {
					stops[j]++;
				}
			}

			int p = Integer.parseInt(br.readLine());
			for (int i = 0; i < p; i++) {
				int C = Integer.parseInt(br.readLine());
				
				sb.append(stops[C]).append(' ');
			}

			sb.append('\n');
		}

		System.out.println(sb);
	}
}