package Lesson14.Animal.Payments;

public class Main {
    static void main(String[] args) {
        CardPayments payment1 = new CardPayments();
        CashPayments payment2 = new CashPayments();


        payment1.processPayment(400);
        payment2.processPayment(455.77);
        
    }
}
