import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int w = Integer.parseInt(st.nextToken());
        int h = Integer.parseInt(st.nextToken());

        int n = Integer.parseInt(br.readLine());
        int[][] pos = new int[n + 1][3]; // 마지막은 동근이 위치
        for(int i = 0; i <= n; i++) {
            st = new StringTokenizer(br.readLine());
            int dir = Integer.parseInt(st.nextToken());
            int dist = Integer.parseInt(st.nextToken());
            
            pos[i][0] = dir;
            switch(dir) {
                case 1: // 북
                    pos[i][1] = dist;
                    pos[i][2] = h;
                    break;
                case 2: // 남
                    pos[i][1] = dist;
                    pos[i][2] = 0;
                    break;
                case 3: // 서
                    pos[i][1] = 0;
                    pos[i][2] = h - dist; // 원점을 좌하단으로 임의 조정
                    break;
                case 4: // 동
                    pos[i][1] = w;
                    pos[i][2] = h - dist; // 원점을 좌하단으로 임의 조정
                    break;
            }
        }

        int ans = 0;
        for(int i = 0; i < n; i++) {
            int dist = 0;
            
            if((pos[n][0] == 1 && pos[i][0] == 2) || (pos[n][0] == 2 && pos[i][0] == 1)) { // 북, 남
                dist += pos[n][1] + pos[i][1] + h;
                dist = w + h > dist ? dist : 2 * (w + h) - dist;
            } else if((pos[n][0] == 3 && pos[i][0] == 4) || (pos[n][0] == 4 && pos[i][0] == 3)) {
                dist += pos[n][2] + pos[i][2] + w;
                dist = w + h >= dist ? dist : 2 * (w + h) - dist;
            }
            else { // 같은 방위, 좌우 (멘헤튼 거리)
                dist = Math.abs(pos[n][1] - pos[i][1]) + Math.abs(pos[n][2] - pos[i][2]);
            }

            ans += dist;
        }

        System.out.print(ans);
    }
}
