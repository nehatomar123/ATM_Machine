public interface ATMState {
    String getStateName();
    ATMState next (ATMMachine context);
    
}