import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {

			char[] cmd = br.readLine().toCharArray();
			int len = cmd.length;
			
			// 1. ? -> R 대체
			int[] distR = new int[len];
			int pos = 0;
			for (int i = 0; i < len; i++) {
				if(cmd[i] == 'R' || cmd[i] == '?' ) {
					distR[i] = ++pos;
				} else {
					distR[i] = --pos;
				}
			}

			// 2. ? -> L 대체
			int[] distL = new int[len];
			pos = 0;
			for (int i = 0; i < len; i++) {
				if(cmd[i] == 'R') {
					distL[i] = ++pos;
				} else {
					distL[i] = --pos;
				}
			}
			
			// 3. 최대 거리 찾기			
			int ans = 0;
			for (int i = 0; i < len; i++) {
				ans = Math.max(ans, Math.abs(distR[i]));
				ans = Math.max(ans, Math.abs(distL[i]));
			}
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}