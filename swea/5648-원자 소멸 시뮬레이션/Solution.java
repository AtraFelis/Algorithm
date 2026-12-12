import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Solution {

	private static class Atom {
		int x, y, energy;
		int[] dir;
		boolean alive = true;

		public Atom(int x, int y, int dir, int energy) {
			this.x = x;
			this.y = y;
			this.energy = energy;

			switch (dir) {
			case 0:
				this.dir = new int[] { 0, 1 };
				break;
			case 1:
				this.dir = new int[] { 0, -1 };
				break;
			case 2:
				this.dir = new int[] { -1, 0 };
				break;
			case 3:
				this.dir = new int[] { 1, 0 };
				break;
			}
		}
	}

	/*
	 * 행원자(좌우 이동), 열원자(상하이동)로 임의 구분 원자가 충돌하는 경우 1. 같은 위치에 멈췄을 때 2. 상하/좌우로 바로 앞에서
	 * 마주보고 있을 때 만약 상, 좌일 경우에는 붙어 있어도 터지지 않음.
	 */

	private static final int OFFSET = 1000;
	
	private static int[][] plane;
	private static Atom[] atoms;

	public static void main(String[] args) throws IOException {
		// 구현 방법 1. 초단위 시뮬레이션 -> O(N=1000 * 2000) 50회 천만번 * 2 or 3? 3초? 가능할듯?
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			int n = Integer.parseInt(br.readLine());
			atoms = new Atom[n + 1];
			plane = new int[1000 + OFFSET + 1][1000 + OFFSET + 1];
			for (int i = 1; i <= n; i++) {
				st = new StringTokenizer(br.readLine());

				int x = Integer.parseInt(st.nextToken()) + OFFSET;
				int y = Integer.parseInt(st.nextToken()) + OFFSET;
				int dir = Integer.parseInt(st.nextToken());
				int energy = Integer.parseInt(st.nextToken());

				atoms[i] = new Atom(x, y, dir, energy);
				plane[x][y] = i;
			}

			int total = 0;
			while (true) {
				
				// 원자가 하나 이하로 살아 있다면 시뮬레이션 종료
				int aliveAtomCnt = 0;
				for (int i = 1; i <= n; i++) {
					if(atoms[i].alive && ++aliveAtomCnt == 2)
						break;
				}
				if(aliveAtomCnt < 2)
					break;
				
				// 폭발 검사 먼저(처음부터 마주보고 있어서 0.5초 뒤에 터질 수도 있으므로)
				for (int i = 1; i <= n; i++) {
					if (!atoms[i].alive)
						continue;

					int nx = atoms[i].dir[0] + atoms[i].x;
					int ny = atoms[i].dir[1] + atoms[i].y;

					if (nx < 0 || nx >= 2001 || ny < 0 || ny >= 2001)
						continue;

					if (plane[nx][ny] != 0) {					
						Atom facing = atoms[plane[nx][ny]];
						
						int fnx = facing.x + facing.dir[0];
						int fny = facing.y + facing.dir[1];
						
						if (fnx < 0 || fnx >= 2001 || fny < 0 || fny >= 2001)
							continue;
						
						// 만약 서로 마주보고 있다면(0.5초 뒤에 만난다면) 폭발
						if (plane[fnx][fny] == i) {
							facing.alive = false;
							atoms[i].alive = false;
							total += facing.energy + atoms[i].energy;
							
							plane[atoms[i].x][atoms[i].y] = 0;
							plane[nx][ny] = 0;
						}
					}
				}

				// 원자 이동
				// 1. 살아 있는 원자들의 기존 위치를 모두 제거
				for (int i = 1; i <= n; i++) {
				    if (!atoms[i].alive)
				        continue;

				    plane[atoms[i].x][atoms[i].y] = 0;
				}

				// 2. 원자 이동 및 충돌 검사
				boolean[] moved = new boolean[n + 1];

				for (int i = 1; i <= n; i++) {
				    if (!atoms[i].alive)
				        continue;

				    int nx = atoms[i].x + atoms[i].dir[0];
				    int ny = atoms[i].y + atoms[i].dir[1];

				    if (nx < 0 || nx >= 2001 || ny < 0 || ny >= 2001) {
				        atoms[i].alive = false;
				        continue;
				    }

				    int other = plane[nx][ny];

				    if (other != 0 && moved[other]) {
				        atoms[i].alive = false;
				        total += atoms[i].energy;

				        if (atoms[other].alive) {
				            atoms[other].alive = false;
				            total += atoms[other].energy;
				        }
				    } else {
				        moved[i] = true;

				        plane[nx][ny] = i;
				        atoms[i].x = nx;
				        atoms[i].y = ny;
				    }
				}

				// 폭발한 원자 평면에서 지우기
				for (int i = 1; i <= n; i++) {
					if (!atoms[i].alive && plane[atoms[i].x][atoms[i].y] == i)
						plane[atoms[i].x][atoms[i].y] = 0;
				}
			}
			
			sb.append(total).append('\n');
		}
		
		System.out.println(sb);
	}
}
