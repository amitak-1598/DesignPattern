package StructuralPattern.Adapter;

public class ECommerceAPPV2 {
	public static void main(String[] args) {
		PaymentProcessor inHouseProcessor = new InHousePaymentProcessor();
		PaymentProcessor legacyProcessor = new LegacyGateWayAdapter(new LegacyGateway());

		CheckoutService checkoutService = new CheckoutService(inHouseProcessor);
		checkoutService.checkout(100, "USD");

		System.out.println("--------------------------------");

		checkoutService = new CheckoutService(legacyProcessor);
		checkoutService.checkout(100, "USD");
	}

}
