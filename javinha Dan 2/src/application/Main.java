package application;
import java.util.Scanner;
import java.util.Locale;
public class Main {
public static void main(String[] args){

    Scanner scan = new Scanner(System.in);


    System.out.println("informe o nome completo do aluno:");
    String nome = scan.nextLine();
    System.out.println("informe a idade do aluno:");
    int idade = scan.nextInt();
    double[] notas = new double[2];
    //double soma = 0.0;
    double media = 0.0;
    /*
    System.out.println("Informe a primeira nota:");
    double nota1 = scan.nextDouble();
    System.out.println("informe a segunda nota:");
    double nota2 = scan.nextDouble();
    double media=(nota1 + nota2)/2;
     */
for (int i = 0; i < notas.length; i++ ) {
    System.out.println("Informe a " + (i+1)+"° nota ");
    notas[i] = scan.nextDouble();
}
for (int i = 0; i< notas.length; i++){
    media += notas[i];
    //soma += notas[i];
}
    //media = soma/ notas.length;
    media = media/ notas.length;
    System.out.println("A média do aluno(a): " + nome + " é de: " + media);

    if (media < 6) {
        System.out.println("Está de recuperação");
    } else {
        System.out.println("Aprovado");
    }
for(double cada : notas){
    System.out.println(cada);
}

scan.close();
}
}
