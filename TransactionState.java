public class TransactionState implements ATMState {
    public TransactionState() {
        System.out.println("ATM is in Transaction State - processing transaction");
    }

    public String getStateName() {
        return "Transaction State";
    }

    @Override
    public ATMState next(ATMMachine context) {
        if(context.getCurrentCard() == null) {
            return context.getStatefactory().createIdleState();
        }
        // Logic to determine the next state based on transaction outcome
        return context.getStatefactory().createSelectionOperationState();
    }
}