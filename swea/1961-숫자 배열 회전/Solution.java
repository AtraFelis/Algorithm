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
			sb.append('#').append(tc).append('\n');
			int n = Integer.parseInt(br.readLine());
			
			int[][] mat = new int[n][n];
			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				for (int j = 0; j < n; j++) {
					mat[i][j] = Integer.parseInt(st.nextToken());
				}
			}
			
			int[][] rotate90 = rotate(mat);
			int[][] rotate180 = rotate(rotate90);
			int[][] rotate270 = rotate(rotate180);
			
			for (int j = 0; j < n; j++) {
				for (int j2 = 0; j2 < n; j2++) {
					sb.append(rotate90[j][j2]);
				}
				sb.append(' ');
				for (int j2 = 0; j2 < n; j2++) {
					sb.append(rotate180[j][j2]);
				}
				sb.append(' ');
				for (int j2 = 0; j2 < n; j2++) {
					sb.append(rotate270[j][j2]);
				}
				sb.append('\n');
			}
		}

		System.out.println(sb);
	}
	
	public static int[][] rotate(int[][] mat) {
		int[][] rotate = new int[mat.length][mat.length];
		
		for (int i = 0; i < mat.length; i++) {
			int idx = 0;
			for (int j = mat.length - 1; j >= 0 ; j--) {
				rotate[i][idx++] = mat[j][i];
			}
		}
		
		return rotate;
	}
}