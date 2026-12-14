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

        List<Integer> list = new LinkedList<>();
        for(int i = 1; i <= n; i++) {
            list.add(list.size() - Integer.parseInt(st.nextToken()), i);
        }

        for(int i : list) {
            sb.append(i).append(' ');
        }
        
        System.out.print(sb);
    }
}
