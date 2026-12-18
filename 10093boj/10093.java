import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        long A = Long.parseLong(st.nextToken());
        long B = Long.parseLong(st.nextToken());

        System.out.println(Math.max(0, Math.abs(A - B) - 1));

        for (long i = Math.min(A, B) + 1; i < Math.max(A, B); i++) {
            System.out.print(i + " ");
        }
    }
}
