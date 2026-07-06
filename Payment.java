public class Payment {

    void pay() {
        System.out.println("Processing payment");
    }

    public static void main(String[] args) {

        Payment p1 = new CreditCard();
        Payment p2 = new PayPal();

        p1.pay();
        p2.pay();
    }
}

class CreditCard extends Payment {

    void pay() {
        System.out.println("Payment made using Credit Card");
    }
}

class PayPal extends Payment {

    void pay() {
        System.out.println("Payment made using PayPal");
    }
}