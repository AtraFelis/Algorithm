import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class Solution {

	private static class Order {
		int num; // 눌러야 하는 순서
		int button; // 버튼 번호

		public Order(int num, int button) {
			this.num = num;
			this.button = button;
		}
	}

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();

		int t = Integer.parseInt(br.readLine());
		for (int tc = 1; tc <= t; tc++) {
			sb.append('#').append(tc).append(' ');

			Queue<Order> blueQue = new ArrayDeque<>();
			Queue<Order> orangeQue = new ArrayDeque<>();

			st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			for (int i = 1; i <= n; i++) {
				char robot = st.nextToken().charAt(0);
				int button = Integer.parseInt(st.nextToken());

				if (robot == 'B')
					blueQue.add(new Order(i, button));
				else
					orangeQue.add(new Order(i, button));
			}

			int cnt = 0;

			int orangePos = 1;
			int bluePos = 1;

			int curOrderNum = 1;
			while (!orangeQue.isEmpty() || !blueQue.isEmpty()) {
				Order orangeOrder = orangeQue.peek();
				Order blueOrder = blueQue.peek();

				int moveCnt = 0;
				if (orangeOrder != null && curOrderNum == orangeOrder.num) {
					orangeQue.remove();
					moveCnt = Math.abs(orangePos - orangeOrder.button);
				} else {
					blueQue.remove();
					moveCnt = Math.abs(bluePos - blueOrder.button);
				}

				// 오렌지 이동
				if (orangeOrder != null) {
					int orangeDist = Math.abs(orangePos - orangeOrder.button);
					if (orangeDist <= moveCnt) {
						orangePos = orangeOrder.button;
					} else {
						// blue가 버튼을 누르는 동안 한 칸 더 이동 가능
						if (orangePos > orangeOrder.button)
							orangePos -= moveCnt + 1;
						else
							orangePos += moveCnt + 1;
					}
				}

				// 블루 이동
				if (blueOrder != null) {
					int blueDist = Math.abs(bluePos - blueOrder.button);
					if (blueDist <= moveCnt) {
						// 다음버튼까지 남은 거리보다 이동횟수가 더 많을 경우 버튼 앞까지 바로 이동
						bluePos = blueOrder.button;
					} else {
						if (bluePos > blueOrder.button)
							bluePos -= moveCnt + 1;
						else
							bluePos += moveCnt + 1;
					}
				}

				cnt += moveCnt + 1; // 이동횟수 + 버튼 누르는 시간
				curOrderNum++;
			}

			// 
			sb.append(cnt).append('\n');
		}

		System.out.println(sb);
	}
}
