public class ATMInventory{
    private Map<cashType, Integer> cashInventory;

    public ATMInventory() {
        cashInventory = new HashMap<>();
        initializeInventory();
    }
    private void initializeInventory() {
        cashInventory.put(cashTyoe.Bill_100, 10);
        cashInventory.put(cashType.Bill_50, 10);
        cashInventory.put(cashType.Bill_20, 10);
        cashInventory.put(cashType.Bill_10, 10); 
        cashInventory.put(cashType.Bill_5, 10);
        cashInventory.put(cashType.Bill_1, 10);
    }
    public int getTotalCash() {
        int total=0;
        for(Map.Entry<cashType, Integer> entry: cashInventory.entrySet()){
            total += entry.getKey().value * entry.getValue();
        }
        return total;
    }

    public boolean hasSufficientCash(double amount) {
        return getTotalCash() >= amount;
    }

    public Map<cashType, Integer> dispenseCash(double amount) {
        if(!hasSufficientCash(amount)) {
            return null;
        }
        Map<cashType, Integer> dispenseCash = new HashMap<>();
        int remainingAmount = (int) amount;

        for(cashType type: cashType.values()) {
            int count = Math.min(remainingAmount / type.value, cashInventory.get(type));
        }
        if(count > 0) {
            dispensedCash.put(type, count);
            remainingAmount -= count * type.value;
            cashInventory.put(type, cashInventory.get(type) - count);
        }

        if(remainingAmount > 0) {
            for(Map.Entry<cashType, Integer> entry: dispenseCash.entrySet()) {
                cashInventory.put(entry.getKey(), cashInventory.get(entry.getKey()) + entry.getValue());
            }
        }
        return dispenseCash;
    }

    public void addCash(cashType type, int count) {
        cashInventory.put(type, cashInventory.get(type) + count);
    }

}