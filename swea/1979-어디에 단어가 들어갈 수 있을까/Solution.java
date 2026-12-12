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
			int n = Integer.parseInt(st.nextToken());
			int k = Integer.parseInt(st.nextToken());
			
			int[][] puzzle = new int[n][n];
			for (int i = 0; i < puzzle.length; i++) {
				st = new StringTokenizer(br.readLine());
				for (int j = 0; j < puzzle.length; j++) {
					puzzle[i][j] = Integer.parseInt(st.nextToken());
				}
			}
			
			int ans = 0;
			for (int i = 0; i < puzzle.length; i++) {
				int cntRow = 0, cntCulumn = 0;
				for (int j = 0; j <= puzzle.length; j++) {
					if(j != n && puzzle[i][j] == 1) {
						cntRow++;
					} else {
						if(cntRow == k)
							ans++;
						cntRow = 0;
					}
					
					if(j != n && puzzle[j][i] == 1) {
						cntCulumn++;
					} else {
						if(cntCulumn == k)
							ans++;
						cntCulumn = 0;
					}
				}
			}
			
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}