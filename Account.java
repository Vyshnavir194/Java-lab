public class Account {

    void showBalance() {
        System.out.println("Showing account balance");
    }

    public static void main(String[] args) {

        Account a1 = new SavingsAccount();
        Account a2 = new CurrentAccount();

        a1.showBalance();
        a2.showBalance();
    }
}

class SavingsAccount extends Account {

    void showBalance() {
        System.out.println("Savings Account Balance: High interest account");
    }
}

class CurrentAccount extends Account {

    void showBalance() {
        System.out.println("Current Account Balance: No interest account");
    }
}