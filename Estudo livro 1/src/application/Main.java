package application;

public class Main {
    public static void main (String[] args){

        int num = 10;
        String s = "s";
        String one = "one";

        while (num > 0){

            System.out.println(num + " green bottle" + s + " hanging on the wall");
            System.out.println(num + " green bottle" + s + " hanging on the wall");
            num = num - 1;
            System.out.println ("And if " + one + " green bottle should accidentally fall");
            if (num == 1){
                s = "";
                one = "that";
            }
            if (num >= 1){
                System.out.println("There'll be " + num + " green bottle" + s + " hanging on the wall");
            } else {
                System.out.println ("ther'll be no bottles hanging on the wall");
            }
        }
    }
}
