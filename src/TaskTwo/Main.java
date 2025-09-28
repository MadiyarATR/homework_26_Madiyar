package TaskTwo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank<Account> bank = new Bank<>();
        System.out.print("Введите количество счетов: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.println("\nСоздание счета №" + (i + 1));

            System.out.print("Введите тип счета (deposit/transit/closed): ");
            String type = sc.nextLine().trim().toLowerCase();

            System.out.print("Введите номер счета: ");
            String number = sc.nextLine();

            System.out.print("Введите баланс: ");
            double balance = sc.nextDouble();
            sc.nextLine();

            switch (type) {
                case "deposit":
                    bank.addAccount(new DepositAccount(number, balance));
                    break;
                case "transit":
                    bank.addAccount(new TransitAccount(number, balance));
                    break;
                case "closed":
                    bank.addAccount(new ClosedAccount(number, balance));
                    break;
                default:
                    System.out.println("Ошибка: неизвестный тип счета!");
            }
        }

        System.out.println("\nИнформация о счетах:");
        bank.showAccounts();

        sc.close();
    }
}
