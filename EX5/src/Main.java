import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner; // 1. Importação necessária

public class Main { // 2. Todo código Java precisa de uma classe
    public static void main(String[] args) { // 3. O método principal correto
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double id = sc.nextDouble();
        double quantidade = sc.nextDouble();
        double valor = sc.nextDouble();
        double id2 = sc.nextDouble();
        double quantiade2 = sc.nextDouble();
        double valor2 = sc.nextDouble();

        double item1 = (quantidade*valor);
        double item2 = (quantiade2*valor2);
        double total= item1+item2;

        System.out.printf("Valor a pagar: R$ %.2f%n", total);

        sc.close(); // Boa prática fechar o scanner
    }
}
