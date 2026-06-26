import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Иван Иванов");
        BankAccount account2 = new BankAccount("Петр Петров");

        System.out.println("Созданы счета:");
        System.out.println(account1);
        System.out.println(account2);

        account1.deposit(1000);
        account1.withdraw(200);
        account1.transfer(account2, 300);
    }
}

class BankAccount {
    String ownerName;
    int balance;
    LocalDateTime openingDate;
    boolean isLocked;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;
        this.openingDate = LocalDateTime.now();
        this.isLocked = false;
    }

    public boolean deposit(int amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Пополнение на " + amount + " успешно");
            return true;
        } else {
            System.out.println("Ошибка: сумма должна быть больше 0");
            return false;
        }
    }

    public boolean withdraw(int amount) {
        if (isLocked == true) {
            System.out.println("Счет заблокирован!");
            return false;
        }
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Сняли " + amount + " денег");
            return true;
        } else {
            System.out.println("Нельзя снять: либо сумма отрицательная, либо недостаточно средств");
            return false;
        }
    }

    public boolean transfer(BankAccount otherAccount, int amount) {
        if (this.isLocked == true) {
            System.out.println("Ваш счет заблокирован");
            return false;
        }
        if (otherAccount == null) {
            System.out.println("Счет для перевода не существует");
            return false;
        }
        if (amount > 0 && amount <= this.balance) {
            this.balance = this.balance - amount;
            otherAccount.balance = otherAccount.balance + amount;
            System.out.println("Перевели " + amount + " на счет " + otherAccount.ownerName);
            return true;
        } else {
            System.out.println("Перевод не удался: проверьте сумму и баланс");
            return false;
        }
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                ", openingDate=" + openingDate +
                ", isLocked=" + isLocked +
                '}';
    }
}