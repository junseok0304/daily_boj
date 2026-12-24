import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int number = in.nextInt();
        in.nextLine();

        for (int i = 0; i < number; i++) {
            String str = in.nextLine().toLowerCase();

            int vowel = 0;
            int consonant = 0;

            for (char ch : str.toCharArray()) {
                if (ch == ' ') {
                    continue;
                }

                if ("aeiou".indexOf(ch) != -1) {
                    vowel++;
                } else {
                    consonant++;
                }
            }

            System.out.println(consonant + " " + vowel);
        }

        in.close();
    }
}
