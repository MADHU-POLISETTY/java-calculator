import java.util.*;

class Account {
    int accNo;
    String name;
    double balance;
    List<String> history = new ArrayList<>();

    Account(int accNo, String name, double balance) {
        this.accNo = accNo;
        this.name = name;
        this.balance = balance;
        history.add("Account created: " + balance);
    }

    void deposit(double amt) {
        balance += amt;
        history.add("Deposit: " + amt);
    }

    void withdraw(double amt) {
        if (amt <= balance) {
            balance -= amt;
            history.add("Withdraw: " + amt);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void transfer(Account a, double amt) {
        if (amt <= balance) {
            balance -= amt;
            a.balance += amt;
            history.add("Sent: " + amt);
            a.history.add("Received: " + amt);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void show() {
        System.out.println(accNo + " " + name + " Balance: " + balance);
    }
}

public class java {
    static Map<Integer, Account> bank = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("1.Create 2.Deposit 3.Withdraw 4.View 5.Transfer 6.Exit");
            int ch = sc.nextInt();

            if (ch == 1) {
                int id = sc.nextInt();
                sc.nextLine();
                String name = sc.nextLine();
                double bal = sc.nextDouble();
                bank.put(id, new Account(id, name, bal));
            }

            else if (ch == 2) {
                bank.get(sc.nextInt()).deposit(sc.nextDouble());
            }

            else if (ch == 3) {
                bank.get(sc.nextInt()).withdraw(sc.nextDouble());
            }

            else if (ch == 4) {
                bank.get(sc.nextInt()).show();
            }

            else if (ch == 5) {
                Account a = bank.get(sc.nextInt());
                Account b = bank.get(sc.nextInt());
                a.transfer(b, sc.nextDouble());
            }

            else break;
        }
    }
}