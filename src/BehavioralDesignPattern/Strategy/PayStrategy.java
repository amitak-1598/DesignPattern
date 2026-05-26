package BehavioralDesignPattern.Strategy;

public interface PayStrategy {

	boolean pay(int paymentAmount);

	void collectPaymentDetails();
}
