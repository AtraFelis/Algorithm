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
			
			st = new StringTokenizer(br.readLine());
			int sum = 0;
			for (int i = 0; i < 5; i++) {
				int score = Integer.parseInt(st.nextToken());
				sum += score >= 40 ? score : 40;
			}
			
			int ans = sum / 5; //점수는 모두 0이상 100이하인 5의 배수
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}