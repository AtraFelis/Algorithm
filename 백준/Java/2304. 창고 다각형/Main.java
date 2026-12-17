import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // 빠른 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        // 풀이
        int n = Integer.parseInt(br.readLine());

        // 투 포인터로 가장 높은 기둥을 중심으로 다가가기
        int[] pillar = new int[1001];
        int maxPos = 0;
        int maxHeight = 0;
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int pos = Integer.parseInt(st.nextToken());
            int height = Integer.parseInt(st.nextToken());
            
            pillar[pos] = height;

            if(maxHeight < height) {
                maxHeight = height;
                maxPos = pos;
            }
        }

        int ans = maxHeight;
        int curH = 0;
        for(int i = 1; i < maxPos; i++) {
            if(curH < pillar[i]) {
                curH = pillar[i];
            }

            ans += curH;
        }

        curH = 0;
        for(int i = 1000; i > maxPos; i--) {
            if(curH < pillar[i]) {
                curH = pillar[i];
            }

            ans += curH;
        }
        
        System.out.print(ans);
    }
}
