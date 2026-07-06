import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int senha = sc.nextInt();
        int SenhaCorreta = 2002;
        while (senha != SenhaCorreta){
            System.out.println("Senha invalida");
            senha = sc.nextInt();
        }
        System.out.println("Acesso permitido!");

        sc.close();
    }
}