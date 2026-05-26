package StructuralPattern.Adapter;

public class LegacyGateWayAdapter implements PaymentProcessor{

	private LegacyGateway legacyGateway;
	
	public LegacyGateWayAdapter(LegacyGateway legacyGateway) {
        this.legacyGateway = legacyGateway;
    }


	@Override
    public void processPayment(double amount, String currency) {
        System.out.println("LegacyGatewayAdapter: Processing payment of " + amount + " " + currency);
        legacyGateway.executeTransaction(amount, currency);
        System.out.println("LegacyGatewayAdapter: Payment processed successfully. Txn ID: " + legacyGateway.getReferenceNumber());
    }

    @Override
    public boolean isPaymentSuccessful() {
        return legacyGateway.checkStatus(legacyGateway.getReferenceNumber());
    }

    @Override
    public String getTransactionId() {
        return String.valueOf(legacyGateway.getReferenceNumber());
    }
	
}
