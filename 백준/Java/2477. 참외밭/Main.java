import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // 빠른 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 출력 버퍼
        StringBuilder sb = new StringBuilder();

        // 풀이
        int k = Integer.parseInt(br.readLine());
        int[] lens = new int[6];

        int maxW = 0, maxH = 0;
        int wIdx = 0, hIdx = 0; 
        
        StringTokenizer st;
        for(int i = 0; i < 6; i++) {
            st = new StringTokenizer(br.readLine());

            int dir = Integer.parseInt(st.nextToken());
            int len = Integer.parseInt(st.nextToken());

            lens[i] = len;

            if((dir == 1 || dir == 2) && maxW < len) {
                maxW = len;
                wIdx = i;
            } else if ( (dir == 3 || dir == 4) && maxH < len) {
                maxH = len;
                hIdx = i;
            }
        }
        
        int ans = maxW * maxH - (lens[(wIdx + 3) % 6] * lens[(hIdx + 3) % 6]);
        ans *= k;
        
        System.out.print(ans);
    }
}
