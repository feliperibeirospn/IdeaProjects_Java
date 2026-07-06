import java.awt.*;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account number: ");
        int accnumber = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter account holder: ");
        String accname = sc.nextLine();
        System.out.println("Is there na initial deposit? (y/n) ");
        var Initial = sc.next();
        double inicialDeposito = 0.0;

        if(Initial.equals("y")){
            System.out.println("Enter initial deposit value: ");
             inicialDeposito = sc.nextDouble();
        }
        User user = new User(accnumber, accname, inicialDeposito);

        System.out.println("\nAccount data:");
        System.out.println(user);
        System.out.println();

        System.out.print("Enter a deposit value: ");
        double deposit = sc.nextDouble();
        user.deposit(deposit);
        System.out.println("Updated account data: ");
        System.out.println(user);
        System.out.println("Enter a withdraw value: ");
        double withdraw =sc.nextDouble();
        user.withdraw(withdraw);
        System.out.println(user);




        sc.close();
    }
}