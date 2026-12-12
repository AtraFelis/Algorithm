import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());

        boolean[] seq = new boolean[1000001];
        for (int i = 0; i < n; i++) {
            int idx = Integer.parseInt(st.nextToken());
            seq[idx] = true;
        }

        int ans = 0;
        int x = Integer.parseInt(br.readLine());
        for (int i = Math.max(1, x - 1000000); i < x - i; i++) {
            // 종료 조건을 x /= 2로 하면 x가 짝수일 때 같은 원소를 두 번 검사, x / 2로 하면 홀수일 때 원소 하나 건너뜀
            // x - i 가 1_000_000을 넘어갈 수 있음
            if (seq[i] && seq[x - i]) {
                ans++;
            }
        }

        System.out.println(ans);
    }
}