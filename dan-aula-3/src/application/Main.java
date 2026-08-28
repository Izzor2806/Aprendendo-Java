package application;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){

        Scanner scan =new Scanner(System.in);
        double media = 0.0;

        System.out.print("Informe o nome do aluno: ");
        String aluno = scan.nextLine();

        System.out.print("Informe a idade:");
        int idade = scan.nextInt();

        System.out.print("informe quantas provas foram realizadas pelo aluno:");
        int quant = scan.nextInt();

        double[] notas =  new double[quant];

        for(int i= 0; i < quant;i++ ){
            System.out.print("Informe a nota da " + (i+1) + "° prova: ");
            notas[i] = scan.nextDouble();
            media += notas[i];
        }

        media= media/quant;

        System.out.println("Conforme as notas informadas: ");

        for (int i= 0; i < quant; i++){
            System.out.println(notas[i]);
        }

        if (media < 6){
            System.out.println("Aluno(a) "+ aluno +" foi rerprovado(a) com a média: " + String.format("%.2f",media));
        }
        else {
            System.out.println("Aluno(a)" + aluno + " foi aprovado(a) com a média: " + String.format("%.2f",media));
        }

    }

}
