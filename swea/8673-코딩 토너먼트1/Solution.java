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
			
			int k = Integer.parseInt(br.readLine());
			
			int size = (1 << k);
			int[] arr = new int[size];
			st = new StringTokenizer(br.readLine());
			for (int i = 0; i < size; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}
			
			int ans = 0;
			for (int i = 1; i <= k; i++) {
				int[] nextArr = new int[1 << k - i];
				int idx = 0;
				for (int j = 0; j < size; j += 2) {
					ans += Math.abs(arr[j] - arr[j + 1]);
					nextArr[idx++] = Math.max(arr[j], arr[j + 1]);
				}
				arr = nextArr;
				size = 1 << k - i;
			}
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}