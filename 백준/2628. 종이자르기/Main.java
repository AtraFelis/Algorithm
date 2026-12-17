import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        int n = Integer.parseInt(br.readLine());
        List<Integer> rowIdx = new ArrayList<>();
        List<Integer> colIdx = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int num = Integer.parseInt(st.nextToken());
            if(num == 0)
                rowIdx.add(Integer.parseInt(st.nextToken()));
            else if(num == 1)
                colIdx.add(Integer.parseInt(st.nextToken()));
        }

        Collections.sort(rowIdx);
        Collections.sort(colIdx);

        int rowGap = 0;
        if(rowIdx.isEmpty()) {
            rowGap = c;
        } else {
            // 가로를 자르는 건 세로 길이에 영향을 줌
            rowGap = Math.max(rowIdx.get(0), c - rowIdx.get(rowIdx.size() - 1));
            for(int i = 1; i < rowIdx.size(); i++) {
                rowGap = Math.max(rowGap, rowIdx.get(i) - rowIdx.get(i - 1));
            }
        }

        int colGap = 0;
        if(colIdx.isEmpty()) {
            colGap = r;
        } else {
            // 세로를 자르는 건 가로 길이에 영향을 줌
            colGap = Math.max(colIdx.get(0), r - colIdx.get(colIdx.size() - 1));
            for(int i = 1; i < colIdx.size(); i++) {
                colGap = Math.max(colGap, colIdx.get(i) - colIdx.get(i - 1));
            }
        }

        System.out.print(rowGap * colGap);
    }
}
