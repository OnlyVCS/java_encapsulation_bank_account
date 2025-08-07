import java.util.Locale;
import java.util.Scanner;
import entities.Conta;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Conta conta;

        System.out.print("Enter account number > ");
        int id = sc.nextInt();

        sc.nextLine(); //pra consumir a quebra de linha pendente \n

        System.out.print("Enter account holder > ");
        String titular = sc.nextLine();
        System.out.print("Is there an initial deposit (y/n) > ");
        char iniciaSaldo = sc.next().charAt(0);
        if(iniciaSaldo == 'y')
        {
            System.out.print("Enter initial deposit value > ");
            double deposito = sc.nextDouble();
            conta = new Conta(id, titular, deposito);
        } else
        {
            conta = new Conta(id, titular);
        }

        System.out.print("\nAccount data ↓\n");
        System.out.print(conta);

        System.out.print("\n\nEnter a deposit value > ");
        double valorDeposito = sc.nextDouble();
        conta.depositar(valorDeposito);
        System.out.print("Updated account data ↓\n");
        System.out.print(conta);

        System.out.print("\n\nEnter a withdraw value > ");
        double valorSacar = sc.nextDouble();
        conta.sacar(valorSacar);
        System.out.print("Updated account data ↓");
        System.out.println(conta);

        sc.close();
    }
}