import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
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

			st = new StringTokenizer(br.readLine());
			int[] arr = new int[n];
			for (int i = 0; i < n; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}
			
			// 정렬하고 투포인터
			Arrays.sort(arr);
			int left = 0, right = n - 1;
			while(left < right) {
				sb.append(arr[right--]).append(' ');
				sb.append(arr[left++]).append(' ');
				
				if(left == 5) {
					break;
				}
			}
			
			if(left == right) {
				sb.append(arr[left]);
			}
			
			sb.append('\n');
		}
		
		System.out.println(sb);
	}
}