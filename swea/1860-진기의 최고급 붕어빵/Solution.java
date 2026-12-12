import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			int m = Integer.parseInt(st.nextToken());
			int k = Integer.parseInt(st.nextToken());

			st = new StringTokenizer(br.readLine());
			int[] arr = new int[n];
			for (int i = 0; i < n; i++) {
				arr[i] = Integer.parseInt(st.nextToken());
			}
			
			Arrays.sort(arr);
			int curCnt = 0;
			boolean possible = true;
			for (int time = 0, i = 0; time <= arr[n - 1]; time++) {
				if(time != 0 && time % m  == 0) {
					curCnt += k;
				}
				
				if(time == arr[i]) {
					i++;
					if(curCnt == 0) {
						possible = false;
						break;
					} else {
						curCnt--;
					}
				}
				
				if(curCnt >=  n) {
					break;
				}
			}
			
			sb.append(possible ? "Possible" : "Impossible").append('\n');
		}

		System.out.println(sb);
	}
}