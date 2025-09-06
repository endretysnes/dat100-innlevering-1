import java.util.Scanner;

public class OppgaveO1 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double bruttoLonn;
        double trinn1 = 1507.05;
        double trinn2 = 15644.00;
        double trinn3 = 33599.25;
        double trinn4 = 78214.45;
        double trinn5;

        System.out.print("Hva er din bruttolønn: ");
        bruttoLonn = scanner.nextDouble();

        //Trinn 1
        if(bruttoLonn >= 217401 && bruttoLonn <= 306050) {
            trinn1 = (bruttoLonn - 217400) * 0.017;
            System.out.printf("Din trinnskatt er: %.2f kr", trinn1 );
        }
        //Trinn 2
        else if(bruttoLonn >=306051 && bruttoLonn <= 697150) {
            trinn2 = (bruttoLonn - 306050) * 0.04 + trinn1;
            System.out.printf("Din trinnskatt er: %.2f kr", trinn2);
        }
        //Trinn 3
        else if(bruttoLonn >= 697151 && bruttoLonn <= 942400){
            trinn3 = (bruttoLonn - 697150) * 0.137 + trinn1 + trinn2;
            System.out.printf("Din trinnskatt er: %.2f kr", trinn3);
        }
        //Trinn 4
        else if(bruttoLonn >= 942401 && bruttoLonn <= 1410750){
            trinn4 = (bruttoLonn - 942400) * 0.167 + trinn1 + trinn2 + trinn3;
            System.out.printf("Dinn trinnskatt er: %.2f kr", trinn4);
        }
        //trinn 5
        else if(bruttoLonn >= 1410751){
            trinn5 = (bruttoLonn - 1410750) * 0.177 + trinn1 + trinn2 + trinn3 + trinn4;
            System.out.printf("Din trinnskatt er: %.2f", trinn5);
        }
        //Du har lønn under 217 400kr
        else{
            System.out.println("Din trinnskatt er: 0kr");
        }

        scanner.close();
    }
}
