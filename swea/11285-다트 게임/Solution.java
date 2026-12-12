import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;
		
		int[] board = new int[201];
		board[0] = 10;
		
		int score = 10;
		for (int i = 1; i <= 200; i += 20) {
			for (int j = i; j < i + 20; j++) {
				board[j] = score;
			}
			score--;
		}
		
		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			
			int n = Integer.parseInt(br.readLine());
			
			int ans = 0;
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				int x = Integer.parseInt(st.nextToken());
				int y = Integer.parseInt(st.nextToken());
				
				double dist = Math.sqrt(x * x + y * y);
				if(dist <= 200)
					// 올림해야함. Math.sqrt로 할 경우 (1, 20)일 경우에 20.25가 20이 되면 10점이 됨.
					ans += board[(int) Math.ceil(dist)];
			}
			
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}