import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static final long MOD = 1234567891;
	private static long[] dp = new long[1_000_001];
	private static int idx = 1;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			int r = Integer.parseInt(st.nextToken());
			
			long ans = (factorial(r) * factorial(n - r) % MOD);
			ans = factorial(n) * pow(ans, MOD - 2) % MOD;
			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}

	private static long factorial(int n) {
		dp[0] = 1;
		if(idx > n)
			return dp[n];
		
		for (; idx <= n; idx++) {
			dp[idx] = dp[idx - 1] * idx % MOD;
		}
		return dp[n];
	}
	
	private static long pow(long base, long exp) {
	    long result = 1;

	    while (exp > 0) {
	        if ((exp & 1) == 1) {
	            result = result * base % MOD;
	        }

	        base = base * base % MOD;
	        exp >>= 1;
	    }

	    return result;
	}
}