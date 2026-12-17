import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] prefixSum = new int[n + 1];
        st = new StringTokenizer(br.readLine());
        prefixSum[1] = Integer.parseInt(st.nextToken());
        for(int i = 2; i <= n; i++) {
            prefixSum[i] = prefixSum[i-1] + Integer.parseInt(st.nextToken());
        }

        int ans = Integer.MIN_VALUE;
        for(int i = k; i <= n; i++) {
            ans = Math.max(ans, prefixSum[i] - prefixSum[i-k]);
        }
        
        System.out.print(ans);
    }
}
