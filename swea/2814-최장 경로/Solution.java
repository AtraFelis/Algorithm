/*
 * 2814. 최장 경로
 * 
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {
	private static int n;
	private static int m;
	private static int[][] graph;
	private static boolean[] visited;
	private static int maxDist;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			n = Integer.parseInt(st.nextToken());
			m = Integer.parseInt(st.nextToken());
			
			graph = new int[n + 1][n + 1];
			for (int i = 0; i < m; i++) {
				st = new StringTokenizer(br.readLine());
				int x = Integer.parseInt(st.nextToken());
				int y = Integer.parseInt(st.nextToken());
				
				graph[x][y] = 1;
				graph[y][x] = 1;
			}

			
			maxDist = 0;
			for (int i = 1; i <= n; i++) {
				visited = new boolean[n + 1];
				visited[i] = true;
				dfs(i, 1); // 1에서 가장 먼 거리의 노드를 시작점으로 dfs -> 이때의 최장거리가 전체 그래프의 최장거리
			}
			
			sb.append(maxDist).append('\n');
		}
		
		System.out.println(sb);
	}

	private static void dfs(int start, int depth) {
		maxDist = Math.max(depth, maxDist);
		
		for(int i = 1; i <= n; i++) {
			if(visited[i])
				continue;
			
			if(graph[start][i] == 1) {
				visited[i] = true;
				dfs(i, depth + 1);
				visited[i] = false;
			}
		}
	}
}















