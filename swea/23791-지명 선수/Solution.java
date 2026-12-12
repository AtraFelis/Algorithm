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
			int n = Integer.parseInt(br.readLine());

			int[] A = new int[n];
			int[] B = new int[n];
			char[] chosen = new char[n + 1];
			
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				A[i] = Integer.parseInt(st.nextToken());
			}
		
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < n; i++) {
				B[i] = Integer.parseInt(st.nextToken());
			}
			
			int aIdx = 0, bIdx = 0;
			for (int i = 1; i <= n; i++) {
				if(i % 2 == 1) {
					while(chosen[A[aIdx]] != 0) {
						aIdx++;
					}
					chosen[A[aIdx]] = 'A';
				} else {
					while(chosen[B[bIdx]] != 0) {
						bIdx++;
					}
					chosen[B[bIdx]] = 'B';
				}
			}
			
			for (int i = 1; i <= n; i++) {
				sb.append(chosen[i]);
			}
			
			
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}