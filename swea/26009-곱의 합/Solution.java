import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	private static final long MOD = 998244353L;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {

			st = new StringTokenizer(br.readLine());
			long a = Long.parseLong(st.nextToken());
			long b = Long.parseLong(st.nextToken());
			long c = Long.parseLong(st.nextToken());

			long sumA = (long) a * (a + 1) / 2 % MOD;
			long sumB = (long) b * (b + 1) / 2 % MOD;
			long sumC = (long) c * (c + 1) / 2 % MOD;

			long ans = sumA * sumB % MOD;
			ans = ans * sumC % MOD;
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}