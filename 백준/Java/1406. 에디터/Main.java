import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str = br.readLine();

        StringBuilder sb = new StringBuilder();
        sb.append(str);
        int cursorLoc = str.length() - 1;

        int m = Integer.parseInt(br.readLine());
        for (int i = 0; i < m; i++) {
            String cmd = br.readLine();
            char c = cmd.charAt(0);

            switch (c) {
                case 'L':
                    if (cursorLoc != -1)
                        cursorLoc--;
                    break;

                case 'D':
                    if (cursorLoc != sb.length() - 1)
                        cursorLoc++;
                    break;

                case 'B':
                    if (cursorLoc != -1)
                        sb.deleteCharAt(cursorLoc--);
                    break;

                case 'P':
                    sb.insert(++cursorLoc, cmd.charAt(2));
                    break;
            }
        }

        System.out.println(sb);

    }
}
