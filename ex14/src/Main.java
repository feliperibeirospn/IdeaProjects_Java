import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i =0; i<n; i++){
            double media = sc.nextDouble();
            double media2 = sc.nextDouble();
            double media3 = sc.nextDouble();

            double soma = ((media*2)+(media2*3)+(media3*5))/10;
            System.out.println(soma);

        }



        sc.close();
    }
}