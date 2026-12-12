import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	
	// 테케 하나당 : 최대 1_000_000회 (N = 1000, Q = 1000)
	// 테케 100개 -> 총 1억 -> JAVA 1초  / 시간초과 안 날듯
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			

			st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			int q = Integer.parseInt(st.nextToken());
			
			int[] arr = new int[n + 1];
			
			for (int i = 1; i <= q; i++) {
				st = new StringTokenizer(br.readLine());
				int L = Integer.parseInt(st.nextToken());
				int R = Integer.parseInt(st.nextToken());
				for (int j = L; j <= R; j++) {
					arr[j] = i;
				}
			}
			
			for (int i = 1; i <= n; i++) {
				sb.append(arr[i]).append(' ');
			}
			
			
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}