public class IdleState implements ATMState {
    public IdleState() {
        System.out.println("ATM is in Idle State- please insert your card");
    }
    public String getStateName() {
        return "IdleState";
    }
    public ATMState next(ATMMachine context) {
        if(context.getCurrentCard() == null) {
            return context.getStatefactory().createIdleState();
        }
        if(context.getCurrentAccount() != null) {
            return context.getStatefactory().createSelectionOperationState();
        } 
        return this;
    }
}