public class Card {
    private string cardNumber;
    private int pin;
    private string accountNumber;

    public Card(string cardNumber, int pin, string accountNumber) {
        this.cardNumber = cardNumber;
        this .pin = pin;
        this .accountNumber = accountNumber;
    }

    public string getcardNumber() {
        return cardNumber;
    }

    public boolean validatePin(int enterPin) {
        return this.pin ==enterPin;
    }

    public string getAccountNumber() {
        return accountNumber;
    }
}