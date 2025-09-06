import java.util.Scanner;

public class Oppgave03 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int n;
        int sum = 1;

        // Bruker skriver inn et tall
        System.out.print("Skriv inn et tall: ");
        n = scanner.nextInt();
        //Hvis n er mindre enn null vil det ikke bli regnet ut noe
        if(n<0){
            System.out.print("Tallet må være større enn 0!");
        }
        else {
            // For løkken går n ganger og ganger forrige sum med neste i
            for (int i = 1; i <= n; i++) {
                sum = sum * i;
                System.out.print(i + "*");
            }
            System.out.println();
            System.out.println(n + "! = " + sum);
        }


        scanner.close();
    }
}
