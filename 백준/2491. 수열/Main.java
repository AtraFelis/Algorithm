import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // 빠른 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // 풀이
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        int ans = 1;
        int asc = 1;
        int desc = 1;
        for(int i = 1; i < n; i++) {
            if(arr[i-1] <= arr[i])
                asc++;
            else
                asc = 1;
        
            if(arr[i-1] >= arr[i])
                desc++;
            else
                desc = 1;
        
            ans = Math.max(ans, Math.max(asc, desc));
        }
        
        System.out.print(ans);
    }
}
