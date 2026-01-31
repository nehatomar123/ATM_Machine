public class ATMMachineContext {
    private ATMState currentState;
    private Card currentCard;
    private Account currentAccount;
    private ATMInventory atmInventory;
    private Map<String, Account> accounts;
    private ATMStateFactory stateFactory;
    private TransactionType selectedTransaction;

    public ATMMachineContext(){
        this.statefactory = ATMStateFactory.getInstance();
        this.currentState = statefactory.createIdleState();
        this.atmInventory = new ATMInventory();
        this.accounts = new HashMap<>();
        System.out.println("ATM initialised in: " + currentState.getStateName());
    }

    public void advanceState() {
        ATMState nextState = currentState.next(this);
        currentState = nextState;
        System.out.println("Current state: " + currentState.getStateName());
    }

    public void insertCard(Card card){
        if(currentState instanceof IdleState){
            
        }
    }
    }