import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {

	// 이분 탐색 : O(NLogN)
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());

			int[] arr = new int[n];
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}
			
			List<Integer> lis = new ArrayList<>();
			for (int i = 0; i < n; i++) {
				
				// lower_bound
				int left = 0;
				int right = lis.size();
				
				while(left < right) {
					int mid = (left + right) / 2;
					
					if(lis.get(mid) < arr[i]) {
						left = mid + 1;
					} else {
						right = mid;
					}
				}
				
				if(left >= lis.size()) {
					lis.add(arr[i]);
				} else {
					lis.add(left, arr[i]);
					lis.remove(left + 1);
				}
			}
			
			sb.append(lis.size()).append('\n');
		}
		
		System.out.println(sb);
	}

	// DP : O(N^2)
	/*
	 * public static void main(String[] args) throws IOException { BufferedReader br
	 * = new BufferedReader(new InputStreamReader(System.in)); StringBuilder sb =
	 * new StringBuilder(); StringTokenizer st;
	 * 
	 * int t = Integer.parseInt(br.readLine()); for (int tc = 1; tc <= t; tc++) {
	 * sb.append('#').append(tc).append(' ');
	 * 
	 * int n = Integer.parseInt(br.readLine());
	 * 
	 * int[] arr = new int[n + 1]; st = new StringTokenizer(br.readLine()); for (int
	 * i = 1; i <= n; i++) { arr[i] = Integer.parseInt(st.nextToken()); }
	 * 
	 * int[] dp = new int[n + 1];
	 * 
	 * for (int i = 1; i <= n; i++) { for (int j = i - 1; j >= 0; j--) { if(arr[i]
	 * >= arr[j]) { dp[i] = Math.max(dp[i], dp[j] + 1); } } }
	 * 
	 * int ans = 0; for (int i = 0; i <= n; i++) { ans = Math.max(ans, dp[i]); }
	 * 
	 * sb.append(ans).append('\n'); }
	 * 
	 * System.out.println(sb); }
	 */
}