import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int[][] plane = new int[1001][1001]; 
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for(int i = 1; i <= n; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            int h = Integer.parseInt(st.nextToken());

            for(int j = x; j < x + w; j++) {
                for(int k = y; k < y + h; k++) {
                    plane[j][k] = i;
                }
            }
        }

        int[] area = new int[n + 1];
        for(int i = 0; i <= 1000; i++) {
            for(int j = 0; j <= 1000; j++) {
                area[plane[i][j]]++;
            }
        }

        for(int i = 1; i <= n; i++) {
            sb.append(area[i]).append('\n');
        }
        System.out.print(sb);
    }
}
