import java.util.Scanner;

public class Oppgave_O3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Tall: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("n må være større enn 0");
        } else {

            long fakultet = 1;

            for (int i = 1; i <= n; i++) {
                fakultet *= i;
            }

            System.out.println("Fakultetet av " + n + " er: " + fakultet);
        }
        scanner.close();
    }
}