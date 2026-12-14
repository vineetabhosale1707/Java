class payment {
    void pay(double amount){
        System.out.println("Generic payment: "+ amount);
    }
}

class CarrdPayment extends payment{
    void pay(double amount ){
        System.out.println("Paid by cards: " + amount);
    }
}

class UpiPayment() {
    void pay(double amount){
        System.out.println("Paid by UPI: " + amount);
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Payment payment;
        payment = new CardPayment();
        payment.pay(1500);
    }
}
