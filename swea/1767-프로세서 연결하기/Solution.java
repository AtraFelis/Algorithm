import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Solution {
	private static List<int[]> posList;
	private static int[][] processor;
	private static int n;
	private static int ans = Integer.MAX_VALUE;;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			n = Integer.parseInt(br.readLine());
			processor = new int[n][n];

			posList = new ArrayList<>();

			for (int i = 0; i < n; i++) {
				st = new StringTokenizer(br.readLine());
				for (int j = 0; j < n; j++) {
					processor[i][j] = Integer.parseInt(st.nextToken());
					if (processor[i][j] == 1 && i != 0 && j != 0 && i != n - 1 && j != n - 1)
						// 벽에 붙어 있는 코어는 검사할 필요 없으므로
						posList.add(new int[] { i, j });
				}
			}
			
			coreCnt = 0;
			distSum = 0;
			ans = Integer.MAX_VALUE;
			dfs(0, 0);

			sb.append(ans).append('\n');

		}

		System.out.println(sb);
	}

	private static int coreCnt = 0;
	private static int curDist = 0;
	private static int distSum = 0;

	// disconnectedCoreCnt : 연결하지 않는 코어의 수
	private static void dfs(int depth, int disconnectedCoreCnt) {
		
		// 가지치기
		if (posList.size() - disconnectedCoreCnt < coreCnt) {			
			return;
		}
		
		if (depth == posList.size()) {
			if(coreCnt < posList.size() - disconnectedCoreCnt) {
				ans = distSum;
				coreCnt = posList.size() - disconnectedCoreCnt;
			} else if (coreCnt == posList.size() - disconnectedCoreCnt) {
				ans = Math.min(ans,  distSum);
			}
			
			return;
		}
		// 동서남북+연결 X
		int r = posList.get(depth)[0];
		int c = posList.get(depth)[1];

		// 동서남북
		for (int dir = 0; dir < 4; dir++) {
			curDist = 0;
			if (connect(r, c, dir)) {
			    int length = curDist;

			    distSum += length;

			    dfs(depth + 1, disconnectedCoreCnt);

			    restore(r, c, dir);
			    distSum -= length;
			}
		}
		
		// 전선에 연결하지 않는 경우
		dfs(depth + 1, disconnectedCoreCnt + 1);
	}

	private static void restore(int r, int c, int dir) {
		int nr = r;
		int nc = c;
		while(true) {
			nr += dr[dir];
			nc += dc[dir];
			
			if(nr < 0 || nr >= n || nc < 0 || nc >= n) {
				return;
			}
			
			processor[nr][nc] = 0;
		}
	}

	private static int[] dr = { 1, -1, 0, 0 };
	private static int[] dc = { 0, 0, 1, -1 };

	private static boolean connect(int r, int c,int dir) {
		int nr = r;
		int nc = c;
		
		boolean canConnect = false;
		while(true) {
			nr += dr[dir];
			nc += dc[dir];
			
			if(nr < 0 || nr >= n || nc < 0 || nc >= n) {
				canConnect = true;
				break;
			}
			
			if(processor[nr][nc] == 1)
				break;
		}
		
		if(!canConnect) {
			return false;
		}
		
		nr = r;
		nc = c;
		while(true) {
			nr += dr[dir];
			nc += dc[dir];
			
			if(nr < 0 || nr >= n || nc < 0 || nc >= n) {
				return true;
			}
			
			curDist++;
			processor[nr][nc] = 1;
		}
	}
}
