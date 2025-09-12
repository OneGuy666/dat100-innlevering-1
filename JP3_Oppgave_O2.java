import java.util.Scanner;

public class Oppgave_O2 {

    public static void main(String args[]){

        Scanner scnr = new Scanner(System.in);

        for(int i = 0; i!=10; i++) {
        System.out.println("Poeng: ");
        int poeng = scnr.nextInt();

            if (poeng >= 90 && poeng <= 100) {
                String a = "A";
                System.out.println("Karakteren er " + a);

            } else if (poeng >= 80 && poeng <= 89) {
                String b = "B";
                System.out.println("Karakteren er " + b);

            } else if (poeng >= 60 && poeng <= 79) {
                String c = "C";
                System.out.println("Karakteren er " + c);

            } else if (poeng >= 50 && poeng <= 59) {
                String d = "D";
                System.out.println("Karakteren er " + d);

            } else if (poeng >= 40 && poeng <= 49) {
                String e = "E";
                System.out.println("Karakteren er " + e);

            } else if (poeng >= 0 && poeng <= 39) {
                String f = "F";
                System.out.println("Karakteren er " + f);

            } else if (poeng < 0 || poeng > 100) {
                System.out.println("Ugjyldig poengsum");
                --i;
            }
        }
        scnr.close();
    }
}