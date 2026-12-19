import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // 빠른 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 출력 버퍼
        StringBuilder sb = new StringBuilder();

        // 풀이
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        int[] fruit = new int[n];
        for(int i = 0; i < n; i++) {
            fruit[i] = Integer.parseInt(st.nextToken());
        }

        int left = 0, right = 0;
        int[] cnt = new int[10];
        int kinds = 0;
        int ans = 0;
        for( ; right < n; right++) {
            if(cnt[fruit[right]]++ == 0)
                kinds++;
            
            while(kinds > 2) {
                if(--cnt[fruit[left++]] == 0)
                    kinds--;
            }

            ans = Math.max(ans, right - left + 1);
        }

        System.out.print(ans);
    }
}
