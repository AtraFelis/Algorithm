import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

// 자신보다 오른쪽에 있는 작은 수의 개수 구하기
public class Main {
    private static int[] A;
    private static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        n = Integer.parseInt(br.readLine());
        A = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            A[i] = Integer.parseInt(st.nextToken());
        }

        mergeSort(0, n - 1);
    }

    public static void mergeSort(int start, int end) {
        int mid = (end - start) / 2;
        int i = start;
        int k = mid;
        i
    }
}