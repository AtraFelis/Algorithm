import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static int n;
	private static int m;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;
		
		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			
			st = new StringTokenizer(br.readLine());
			n = Integer.parseInt(st.nextToken());
			m = Integer.parseInt(st.nextToken());
			
			int[] A = new int[n];
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				A[i] = Integer.parseInt(st.nextToken());
			}
			
			int[] B = new int[m];
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < m; i++) {
				B[i] = Integer.parseInt(st.nextToken());
			}
			
			// 항상 A배열이 더 작게
			int ans = 0;
			if(n > m) {
				int tmp = n;
				n = m;
				m = tmp;
				ans = solution(B, A);
 			} else {
 				ans = solution(A, B);
 			}
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
	
	private static int solution(int[] A, int[] B) {
		int ans = Integer.MIN_VALUE;
		for (int i = 0; i < m - n + 1; i++) {
			int sum = 0;
			for (int j = 0; j < n; j++) {
				sum += A[j] * B[i + j];
			}
			ans = Math.max(ans, sum);
		}
		
		return ans;
	}
}