import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int T = Integer.parseInt(br.readLine());

        for (int i = 0; i < T; i++) {
            int N = Integer.parseInt(br.readLine());

            System.out.print("Pairs for " + N + ":");

            for (int A = 1; A < N - A; A++) {
                int B = N - A;

                if (A > 1) {
                    System.out.print(",");
                }

                System.out.print(" " + A + " " + B);
            }

            System.out.println();
        }
    }
}
