import java.awt.*;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Employee employee = new Employee();

        System.out.println("Name: ");
        employee.name = sc.nextLine();
        System.out.println("Gross salary: ");
        employee.GrossSalary = sc.nextDouble();
        System.out.println("Tax: ");
        employee.Tax = sc.nextDouble();

        System.out.println();
        System.out.println("Employee: "+employee);
        System.out.println();
        System.out.println("Which percentage to incresase salary? ");
        double percentage = sc.nextDouble();
        employee.IncreseSalary(percentage);

        System.out.println();
        System.out.println("Updated data: "+employee);

        sc.close();
    }
}