import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int j = 1;
        for(int i = 1; i <= n; i++){
            j = i;
            int quadrado = j * j;
            int cubo = j*j*j;

            System.out.println(" "+ i + " "+ quadrado+" "+cubo);
        }



        sc.close();
    }
}