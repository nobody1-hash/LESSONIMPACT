package Lesson14.Animal.Payments;



    public class CashPayments extends Payments {
        @Override
        public void processPayment (double amount){
            System.out.println("Payment with amount of " +  amount + "was successful");
        }
        @Override
        public void giveChange(double amount,double sum){
            System.out.println("Change:" + String.format("%.2f",sum-amount));
        }
    }


