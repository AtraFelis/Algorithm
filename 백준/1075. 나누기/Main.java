import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        int f = Integer.parseInt(br.readLine());

        n = n - n % 100;
        while(n % f != 0) {
            n++;
        }
        
        System.out.printf("%02d", n % 100);
    }
}
 