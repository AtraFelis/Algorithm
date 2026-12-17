import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // 빠른 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 풀이
        int[][] boardIdx = new int[26][2]; // 해당 숫자의 인덱스를 저장
        StringTokenizer st;
        for(int i = 0; i < 5; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < 5; j++) {
                int num = Integer.parseInt(st.nextToken());
                boardIdx[num][0] = i;
                boardIdx[num][1] = j;
            }
        }

        int[] call = new int[25];
        for(int i = 0; i < 5; i++) {
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < 5; j++) {
                int idx = j + i * 5;
                call[idx] = Integer.parseInt(st.nextToken());
            }
        }

        boolean[][] board = new boolean[5][5];
        int[] checkedRow = new int[5];
        int[] checkedCol = new int[5];
        int diag1 = 0;
        int diag2 = 0;
        
        int bingoCnt = 0;
        int ans = 0;
        for(int num : call) {
            ans++;
            int r = boardIdx[num][0];
            int c = boardIdx[num][1];
            
            if(++checkedRow[r] >= 5)
                bingoCnt++;
            
            if(++checkedCol[c] >= 5)
                bingoCnt++;

            if(r == c && ++diag1 >= 5)
                bingoCnt++;

            if(r + c == 4 && ++diag2 >= 5)
                bingoCnt++;
            
            if(bingoCnt >= 3) break;
        }
        
        System.out.print(ans);
    }
}
