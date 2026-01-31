public class ATMStateFactory {
    private static ATMStateFactory instance = null;
    private ATMStateFactory() {}

    public static ATMStateFactory getInstance() {
        if (instance == null) {
            instance = new ATMStateFactory();
        }
        return instance;
    }
    public ATMState createIdleState() {
        return new IdleState();
    }
    public ATMState createHasCardState() {
        return new HasCardState();
    }
    public ATMState createSelectionOperationState() {
        return new SelectionOperationState();
    }
    public ATMState createTransactionState() {
        return new TransactionState();
    }
}