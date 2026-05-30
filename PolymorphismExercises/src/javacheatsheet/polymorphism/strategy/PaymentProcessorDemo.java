package javacheatsheet.polymorphism.strategy;

public class PaymentProcessorDemo {
    private final PaymentMethod paymentMethod;

    public PaymentProcessor(PaymentMethod method) {
        this.paymentMethod = method;
    }

    public void process(double amount) {
        paymentMethod.pay(amount);
    }
    
    public static void main(String[] args) {
		PaymentProcessor pay = new PaymentProcessor(PaymentMethod.CREDIT);
		pay.process(203.43);
	}
}
