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

        int ans = 1;
        int secondNum = 0;
        for(int i = n / 2 - 1; i <= n; i++) {
            int curr = n;
            int next = i;
            int cnt = 1;

            while(next >= 0) {
                int tmp = next;
                next = curr - next;
                curr = tmp;
                
                cnt++;
            }

            if(ans < cnt) {
                ans = cnt;
                secondNum = i;
            }
        }

        sb.append(ans).append('\n');
        while(n >= 0) {
            sb.append(n).append(' ');
            int tmp = secondNum;
            secondNum = n - secondNum;
            n = tmp;
        }
                
        System.out.println(sb);
    }
}
