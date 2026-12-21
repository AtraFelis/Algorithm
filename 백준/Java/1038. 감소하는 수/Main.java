import java.io.*;
import java.util.*;

public class Main {
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());
        for(int i = 0; i < 10; i++) 
            dfs(i, i);

        Collections.sort(nums);

        // 감소하는 수는 1023개 / 최고값은 9876543210이므로 long
        // {1, 4, 7} 이렇게 숫자를 골랐을 때, 만들어질 수 있는 감소하는 수는 1개 뿐(741)
        // 즉, 해당 숫자(0~9)를 사용할지 사용하지 않을지만 고르면 되므로
        // 2^10 - 1개 (* -1은 아무 숫자도 고르지 않는 경우)
        if(n >= nums.size()) {
            System.out.println(-1);
        } else {
            System.out.print(nums.get(n));
        }    
    }

    private static List<Long> nums = new ArrayList<>();
    // max : 마지막 자릿수에 들어가는 숫자
    // 3이면 그 뒤로 2, 1, 0이 들어올 수 있음
    public static void dfs(long current, int max) {
        nums.add(current);
        for(int i = 0; i < max; i++) {
            dfs(current * 10 + i, i);
        }
    }
}
