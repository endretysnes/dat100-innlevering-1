import java.util.Scanner;

public class OppgaveO2C {

    public static void main(String[] args){

            Scanner scanner = new Scanner(System.in);

            for(int i = 1; i<=10; i++) {
                    System.out.print("Skriv inn poengsum: ");
                    int poengsum = scanner.nextInt();
                //Hvis påstanden i while løkken er sann vil vil man bli bedt om å skrive inn en poensum på nytt
                while(poengsum<0 || poengsum>100) {
                    System.out.println("Poengsum kan kun være mellom 1-100!");
                    System.out.print("Skriv inn ny poengsum: ");
                    poengsum = scanner.nextInt();
                }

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
                }

            }

            scanner.close();
    }
}
