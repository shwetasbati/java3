import java.util.Scanner;

// Abstract Class
abstract class Payment {

    // Abstract method
    public abstract void pay(double amount);
}


// Credit Card Payment
class CreditCardPayment extends Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Processing Credit Card Payment...");
        System.out.println("Paid in rupees:" + amount + " using Credit Card.");
    }
}


// UPI Payment
class UPIPayment extends Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Processing UPI Payment...");
        System.out.println("Paid ₹" + amount + " using UPI.");
    }
}


// Net Banking Payment
class NetBankingPayment extends Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Processing Net Banking Payment...");
        System.out.println("Paid ₹" + amount + " using Net Banking.");
    }
}


// Main Class
public class PaymentProcessing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Payment payment = null;

        System.out.println("===== Payment Processing System =====");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. Net Banking");
        System.out.print("Select Payment Method: ");

        int choice = sc.nextInt();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        // Runtime Polymorphism
        switch (choice) {
            case 1:
                payment = new CreditCardPayment();
                break;

            case 2:
                payment = new UPIPayment();
                break;

            case 3:
                payment = new NetBankingPayment();
                break;

            default:
                System.out.println("Invalid Choice!");
                System.exit(0);
        }

        payment.pay(amount);

        sc.close();
    }
}