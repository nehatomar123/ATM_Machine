public class SelectOperationState implements ATMState {
    public SelectOperationState() {
        System.out.println("ATM is in Select Operation State- please select your operation");
        System.out.println("1. Withdraw Cash");
        System.out.println("2. Check Balance");
    }
    public String getStateName() {
        return "SelectOperationState";
    }
    public ATMState next(ATMMachine context) {
        if(context.getCurrentCard() == null) {
            return context.getStatefactory().createIdleState();
        }
    if(context.getSelectedOperation() != null) {
            return context.getStatefactory().createTransactionState();
        }
        return this;
    }
}