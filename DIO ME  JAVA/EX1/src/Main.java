
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Qual valor deseja depositar? ");
        double balance = sc.nextDouble();
        sc.nextLine();
        Conta conta = new Conta(balance);
        String operacao = "";
        while (!operacao.equals("0")){
            System.out.println("Selecione uma das opções: ");
            System.out.println("1-Consultar saldo: ");
            System.out.println("2-consultar cheque especial : ");
            System.out.println("3-depositar dinheiro: ");
            System.out.println("4-sacar dinheiro: ");
            System.out.println("5-Pagar um boleto: ");
            System.out.println("6-verificar se está no cheque especial: ");

            operacao = sc.nextLine();

            switch (operacao){
                case "1" -> System.out.println(conta.consultarSaldo());
                case "2" ->System.out.println(conta.consultarCheque());
                case "3" -> {
                    System.out.println("quanto deseja depositar? ");
                    double deposito = sc.nextDouble();
                    conta.deposito(deposito);
                    conta.setLimite(deposito);
                }
                case "4" ->{
                    System.out.println("Quanto você deseja sacar? ");
                    double saque = sc.nextDouble();
                    conta.sacar(saque);
                }

                default -> System.out.println("Opção invalida!");
            }

            System.out.println("O saldo atual é: "+ conta.consultarSaldo());
            System.out.println(conta.consultarCheque());
            System.out.println();
        }


        sc.close();
    }
}