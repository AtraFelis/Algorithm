import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution2 {
    private static int map[][];
    private static int n;
    private static int[] candidates;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());
        for (int tc = 1; tc <= t; tc++) {
        	sb.append('#').append(tc).append(' ');
            n = Integer.parseInt(br.readLine());

            map = new int[n][n];
            candidates = new int[n * n + 1];

            for (int i = 0; i < n; i++) {
                // 하나의 방에서 dfs -> 이 중 가장 많이 이동한 수를 기록
            	// candidates -> 다른 방에서 방문이 된 방은 시작점으로 해볼 필요 없음
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < n; j++) {
                    map[i][j] = Integer.parseInt(st.nextToken());
                }
            }
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                	if(candidates[map[i][j]] == 0)
                		dfs(i, j, map[i][j]);
                }
            }
            
            int ans = 0;
            int ansIdx = 0;
            for (int i = 1; i < candidates.length; i++) {
				if(ans < candidates[i]) {
					ans = candidates[i];
					ansIdx = i;
				}
			}
            
            sb.append(ansIdx).append(' ').append(ans).append('\n');
        }
        
        System.out.println(sb);
    }

    private static int[] dx = {1, 0, -1, 0};
    private static int[] dy = {0, 1, 0, -1};
	private static int dfs(int x, int y, int num) {
		for(int i = 0; i < 4; i++) {
			int nx = x + dx[i];
			int ny = y + dy[i];
			
			if(nx < 0 || nx >= n || ny < 0 || ny >= n)
				continue;
//			
//			if(candidates[map[nx][ny]] != 0) {
//				// 이미 방문했던 방일 때는 dfs할 필요 없이 비교하면 됨
//				candidates[num] = Math.max(candidates[num], candidates[map[nx][ny]] + 1);
//				continue;
//			}
		
			if(map[x][y] + 1 == map[nx][ny]) {
				candidates[num] = Math.max(candidates[num], dfs(nx, ny, map[nx][ny]) + 1);
			}
		}
		
		if(candidates[num] == 0)
			candidates[num] = 1;
		
		return candidates[num];
	}
}

