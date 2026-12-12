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
			
			int n = Integer.parseInt(br.readLine());

			int[][] pos = new int[n][2];
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				int A = Integer.parseInt(st.nextToken());
				int B = Integer.parseInt(st.nextToken());
				
				pos[i][0] = A;
				pos[i][1] = B;
			}

			int ans = 0;
			// 각 전선에 대해서,Ai가 A1보다 작고 Bi가 B1보다는 크면 교차 (반대도 포함) /둘다 크거나, 둘 다 작으면 교차 X
			for (int i = 0; i < n - 1; i++) {
				for (int j = i + 1; j < n; j++) {
					if( (pos[i][0] < pos[j][0] && pos[i][1] > pos[j][1]) ||
						(pos[i][0] > pos[j][0] && pos[i][1] < pos[j][1])) {
						
						ans++;
					}
				}
			}
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}