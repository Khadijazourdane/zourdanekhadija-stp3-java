public class BankAccount{
    private String iban;
    private long balanceInCents;
    public BankAccount (String iban, long balanceInCents){
        if(iban == null || iban.isBlank()){
            throw new IllegalArgumentException("IBAN cannot be null or blank.");
        }
        this.iban = iban;
        if(balanceInCents < 0){
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        this.balanceInCents = balanceInCents;
    }
    public void deposit(long amountInCents){
        if(amountInCents <= 0){
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        this.balanceInCents += amountInCents;
    }
    public void withdraw(long amountInCents){
        if(amountInCents <= 0){
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if(amountInCents > this.balanceInCents){
            throw new IllegalArgumentException("Insufficient funds for withdrawal.");
        }
        this.balanceInCents -= amountInCents;
    }
    public long getBalanceInCents(){
        return this.balanceInCents;
    }
    public String getFormatteBalance(){
        long euros = this.balanceInCents / 100;
        long cents = this.balanceInCents % 100;
        return String.format("%d.%02d EUR", euros, cents);
    }
}