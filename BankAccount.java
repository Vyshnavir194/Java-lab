public class BankAccount {

    void interest() {
        System.out.println("Interest calculation for general account");
    }

    public static void main(String[] args) {

        BankAccount b1 = new FixedDeposit();
        BankAccount b2 = new RecurringDeposit();

        b1.interest();
        b2.interest();
    }
}

class FixedDeposit extends BankAccount {

    void interest() {
        System.out.println("Fixed Deposit Interest: High interest rate");
    }
}

class RecurringDeposit extends BankAccount {

    void interest() {
        System.out.println("Recurring Deposit Interest: Moderate interest rate");
    }
}