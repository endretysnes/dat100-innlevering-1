import java.util.Scanner;

public class OppgaveO2aogb {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        //For løkken vil gjennomføres 10 ganger uavhengig om poengsummen er lovlig eller ikke
        for(int i = 1; i<=10; i++) {
            System.out.print("Skriv inn poengsum: ");
            int poengsum = scanner.nextInt();

            // If setningene sjekker poengsummen, hvis poengsummen passer blir samsvarende bokstav skrevet ut
            if (poengsum <= 39 && poengsum > -1) {
                System.out.println(poengsum + " = F");
            } else if (poengsum <= 49 && poengsum >= 40) {
                System.out.println(poengsum + " = E");
            } else if (poengsum <= 59 && poengsum >= 50) {
                System.out.println(poengsum + " = D");
            } else if (poengsum <= 79 && poengsum >= 60) {
                System.out.println(poengsum + " = C");
            } else if (poengsum <= 89 && poengsum >= 80) {
                System.out.println(poengsum + " = B");
            } else if (poengsum <= 100 && poengsum >= 90) {
                System.out.println(poengsum + " = A");
            } else {
                System.out.println("Ikke gyldig poengsum!");
            }
        }

        scanner.close();
    }
}
