import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
 * 1. 기차가 만나는 시각 구하기
 * 2. 그 시간 동안 파리가 이동하는 거리 구하기 -> ans (파리가 방향을 바꿀 때 속력이 줄어들지는 않음)
 */
public class Solution {
	public static void main(String[] args) throws IOException{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;
		
		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');
			
			st = new StringTokenizer(br.readLine());
			int D = Integer.parseInt(st.nextToken());
			int A = Integer.parseInt(st.nextToken());
			int B = Integer.parseInt(st.nextToken());
			int F = Integer.parseInt(st.nextToken());
			
			double collisionTime = (double)D / (A + B);
			double ans = collisionTime * F;
			
			sb.append(ans).append('\n');
		}
		
		System.out.println(sb);
	}
}