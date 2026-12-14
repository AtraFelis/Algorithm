import java.io.*;
import java.util.*;

public class Main {

    private static int[] arr = new int[9];
    private static List<Integer> pickup = new ArrayList<>();
    private static int sum = 0;
    
    public static void main(String[] args) throws IOException {
        // 빠른 입력
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // 출력 버퍼
        StringBuilder sb = new StringBuilder();

        // 풀이
        for(int i = 0; i < 9; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }
        
        backtracking(arr, 0);

        Collections.sort(pickup);
        for(int i : pickup) {
            sb.append(i).append('\n');
        }

        System.out.print(sb);
    }

    private static boolean findAns = false;
    private static void backtracking(int[] arr, int idx) {
        if(sum > 100 || findAns)
            return;
        if(pickup.size() == 7 && sum == 100) {
            findAns = true;
            return;
        }

        for(int i = idx; i < 9; i++) {
            pickup.add(arr[i]);
            sum += arr[i];

            backtracking(arr, i + 1);

            if(findAns) return;

            pickup.remove(pickup.size() - 1);
            sum -= arr[i];
        }
    }
}
