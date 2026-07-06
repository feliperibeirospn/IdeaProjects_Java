import java.util.Locale;
import java.util.Scanner; //

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double id = sc.nextDouble();
        double hora = sc.nextDouble();
        double vhora = sc.nextDouble();

        double salary = hora * vhora;


        System.out.printf("NUMBER %.2f%n", id);
        System.out.printf("Salary = U$ %.2f%n", salary);


        sc.close();
    }
}
