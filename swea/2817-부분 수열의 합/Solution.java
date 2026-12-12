import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static int n, k;
	private static int ans, sum;
	private static int[] nums;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			n = Integer.parseInt(st.nextToken());
			k = Integer.parseInt(st.nextToken());
			
			nums = new int[n];

			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				nums[i] = Integer.parseInt(st.nextToken());
			}

			ans = 0;
			sum = 0;
			backtracking(0);
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}

	private static void backtracking(int curIdx) {
		if (sum == k)
			ans++;
		else if(sum < k){
			for (int i = curIdx; i < n; i++) {
				sum += nums[i];
				backtracking(i + 1);
				sum -= nums[i];
			}
		}
	}
}