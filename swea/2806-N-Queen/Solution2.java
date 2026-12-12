import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution2 {
	private static int n;
	private static int[][] board;
	private static boolean[] visited;
	private static int ans;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			n = Integer.parseInt(br.readLine());
			board = new int[n][n];
			visited = new boolean[n];
			ans = 0;

			backtracking(0);

			sb.append(ans).append('\n');
		}

		System.out.println(sb);
	}
	
	private static void backtracking(int depth) {
		if (depth == n) {
			ans++;
			return;
		}

		for (int i = 0; i < n; i++) {
			// 대각선 확인
			if(!visited[i] && canPlace(depth, i)) {
				visited[i] = true;
				board[depth][i] = 1;
				
				backtracking(depth + 1);
				
				visited[i] = false;
				board[depth][i] = 0;
			}
		}
	}
	
	
	private static int[] dr = {1, 1, -1, -1};
	private static int[] dc = {-1 , 1, 1, -1};
	private static boolean canPlace(int r, int c) {
		for (int j = 0; j < 4; j++) {
			int nr = r;
			int nc = c;
			
			while(true) {
				nr += dr[j];
				nc += dc[j];
				
				if(nr < 0 || nc < 0 || nr >= n || nc >= n) {
					break;
				}
				
				if(board[nr][nc] == 1)
					return false;
			}
		}
		
		return true;
	}
}