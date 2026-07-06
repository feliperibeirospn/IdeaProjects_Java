import java.util.Locale;
import java.util.Scanner; // 1. Importação necessária

public class Main { // 2. Todo código Java precisa de uma classe
    public static void main(String[] args) { // 3. O método principal correto
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        //double b = sc.nextDouble();
        double pi = 3.14159;
        double area = pi * (a*a);

        System.out.printf("A=%.4f%n ", area);

        sc.close(); // Boa prática fechar o scanner
    }
}
