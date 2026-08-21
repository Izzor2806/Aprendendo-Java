package application;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("informe o numero da tabuada:");
        int num = scan.nextInt();
        int i = 1;
       while (i <= 10){
          int prod = i* num;
           System.out.println(num + " X " + i + " = " + prod);
           i++;

        }
    }
}
