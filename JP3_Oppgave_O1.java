import java.util.Scanner;

public class Oppgave_O1 {
    public static void main(String args[]){

        double steg1 = ((306050-217401)*1.7/100);
        double steg2 = ((697150-306051)*4.0/100);
        double steg3 = ((942400-697151)*13.7/100);
        double steg4 = ((1410750-942401)*16.7/100);

        double skatt = 0;
        Scanner scnr = new Scanner(System.in);

        System.out.println("Bruttointekt: ");
        double bruttoinn = scnr.nextDouble();

        if (bruttoinn <= 217400) {
            skatt = 0;
            System.out.print ("Skatt: " + skatt);
        }

        else if (bruttoinn >= 217401 && bruttoinn <= 306050) {
            skatt = (bruttoinn - 217401) * 1.7 / 100;
            System.out.print ("Skatt: " + skatt);
        }

        else if (bruttoinn >= 306051 && bruttoinn <= 697150) {
            skatt =steg1 + ((bruttoinn - 306051)*4.0/100);
            System.out.print ("Skatt: " + skatt);
        }

        else if (bruttoinn >= 697151 && bruttoinn <= 942400) {
            skatt =steg1 + steg2 + ((bruttoinn - 697151)*13.7/100);
            System.out.print ("Skatt: " + skatt);
        }

        else if (bruttoinn >= 942401 && bruttoinn <= 1410750) {
            skatt =steg1 + steg2 + steg3 + ((bruttoinn - 697151)*16.7/100);
            System.out.print ("Skatt: " + skatt);
        }

        else if (bruttoinn >= 1410751) {
            skatt =steg1 + steg2 + steg3 + steg4 + ((bruttoinn - 697151)*17.7/100);
            System.out.print ("Skatt: " + skatt);
        }

        else {

            System.out.println("ukjent tall");
        }
        scnr.close();

    }
}