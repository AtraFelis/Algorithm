import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			
			// 연속된 1, 0의 개수 세기
			char[] arr = br.readLine().toCharArray();
			int ans = arr[0] == '0' ? 0 : 1;		
			for (int i = 1; i < arr.length; i++) {
				if(arr[i - 1] != arr[i]) {
					ans++;
				}
			}
						
			sb.append(ans).append('\n');
		}
		System.out.println(sb);
	}
}