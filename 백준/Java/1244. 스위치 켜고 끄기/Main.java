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
        int[] state = new int[n + 1];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 1; i <= n; i++) {
            state[i] = Integer.parseInt(st.nextToken());
        }

        int studentCnt = Integer.parseInt(br.readLine());
        for(int i = 0; i < studentCnt; i++) {
            st = new StringTokenizer(br.readLine());
            int gender = Integer.parseInt(st.nextToken());
            int num = Integer.parseInt(st.nextToken());

            switch(gender) {
                case 1:
                    for(int k = num; k <= n; k += num) {
                        state[k] = state[k] == 0 ? 1 : 0;
                    }
                    break;
                case 2:
                    state[num] = state[num] == 0 ? 1 : 0;
                    int offset = 1;
                    while(true) {
                        int left = num - offset;
                        int right = num + offset;
                        if(left <= 0 || right > n)
                            break;

                        if(state[left] == state[right]) {
                            state[left] = state[left] == 0 ? 1 : 0;
                            state[right] = state[left];
                        } else {
                            break;
                        }
                        
                        offset++;
                    }
                    break;
            }
        }

        for(int i = 1; i <= n; i++) {
            sb.append(state[i]).append(' ');
            if(i % 20 == 0) 
                sb.append('\n');
        }
            
        System.out.print(sb);
    }
}
