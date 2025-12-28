interface PaymentStrategy {
    public void processPayment();
}

class Stripe implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing payment via Stripe");
    }
}

class Razorpay implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing payment via Razorpay");
    }
}

class Crypto implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing payment via Crypto");
    }
}

class Paypal implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing payment via Paypal");
    }
}

class ApplePay implements PaymentStrategy {
    public void processPayment() {
        System.out.println("Processing payment via ApplePay");
    }
}

class PaymentProcessor {
    private PaymentStrategy paymentStrategy;

    public PaymentProcessor(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processPayment() {
        paymentStrategy.processPayment();
    }

    public  void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
}

public class StrategyDesignPatternExample {
    public static void main(String[] args) {
        PaymentStrategy stripe   = new Stripe();
        PaymentStrategy razorpay = new Razorpay();
        PaymentStrategy crypto   = new Crypto();
        PaymentStrategy paypal   = new Paypal();
        PaymentStrategy applePay = new ApplePay();

        PaymentProcessor processor = new PaymentProcessor(stripe);
        processor.processPayment();

        processor.setPaymentStrategy(razorpay);
        processor.processPayment();

        processor.setPaymentStrategy(crypto);
        processor.processPayment();

        processor.setPaymentStrategy(paypal);
        processor.processPayment();

        processor.setPaymentStrategy(applePay);
        processor.processPayment();
    }
}
