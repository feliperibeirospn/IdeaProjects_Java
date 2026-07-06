import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int X = sc.nextInt();
        int Y = sc.nextInt();
        while (X != 0 || Y != 0 ){
            if(X > 0 && Y >0 ){
                System.out.println("Primeiro quadrante");
            }else if(X<0 && Y >0 ){
                System.out.println("Segundo quadrante");
            }else if(X < 0 && Y < 0 ){
                System.out.println("Terceiro quadrante");
            }else if(X>0 && Y < 0 ){
                System.out.println("Quarto quadrante");
            }

            X = sc.nextInt();;
            Y = sc.nextInt();
        } System.out.println("GG");



        sc.close();
    }
}