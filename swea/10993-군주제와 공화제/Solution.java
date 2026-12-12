import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// union find -> 공화정에서 부모가 둘이 될 수 있어서 안 될듯?

public class Solution {

	private static class City {
		int x, y; // 위치
		double s; // 군사력
		String system = "K"; // 통치 체제

		double threat; // 타도시로부터 가장 강하게 들어오는 영향력 (자신의 군사력보다 강한 경우에만 갱신)
		double[] influence; // 타도시에 끼치는 영향력

		public City(int x, int y, int s, int n) {
			this.x = x;
			this.y = y;
			this.s = s;

			influence = new double[n + 1];
			threat = 0;
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());

			City[] cities = new City[n + 1];

			for (int i = 1; i <= n; i++) {
				st = new StringTokenizer(br.readLine());
				int x = Integer.parseInt(st.nextToken());
				int y = Integer.parseInt(st.nextToken());
				int s = Integer.parseInt(st.nextToken());

				cities[i] = new City(x, y, s, n);
			}

			// 1. 각 도시에 미치는 영향력 계산 (N^2)
			for (int i = 1; i <= n; i++) {
				for (int j = 1; j <= n; j++) {
					if (i == j)
						continue;

					double dist = Math.pow(cities[j].x - cities[i].x, 2) + Math.pow(cities[j].y - cities[i].y, 2);

					// 도시 i가 도시 j에 끼치는 영향력
					cities[i].influence[j] = cities[i].s / dist;
				}
			}

			// 2. 계산한 영향력을 기준으로 통치 체제 계산
			for (int i = 1; i <= n; i++) {
				for (int j = 1; j <= n; j++) {
					if (i == j)
						continue;

					if (cities[i].s < cities[j].influence[i]) {
						if (cities[i].threat == cities[j].influence[i]) {
							cities[i].system = "D";
						} else if (cities[i].threat < cities[j].influence[i]){
							cities[i].system = Integer.toString(j);
							cities[i].threat = cities[j].influence[i];
						}
					}
				}
			}

			for (int i = 1; i <= n; i++) {

				// 최상위 통치 도시 찾기
				int idx = i;
				while (!cities[idx].system.equals("K") && !cities[idx].system.equals("D")) {
					idx = Integer.parseInt(cities[idx].system);
				}

				if (idx == i)
					sb.append(cities[i].system).append(' ');
				else
					sb.append(idx).append(' ');
			}

			sb.append('\n');
		}

		System.out.println(sb);
	}
}