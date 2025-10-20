public class InvestmentAccount implements Account {
    private final String owner;
    private double balance;

    public InvestmentAccount(String owner, double initial) {
        this.owner = owner;
        this.balance = Math.max(0, initial);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) balance -= amount;
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public String getOwner() {
        return owner;
    }

    @Override
    public String getType() {
        return "Investment";
    }

    @Override
    public String details() {
        return getType() + "{owner=" + owner + ", balance=" + String.format("%.2f", balance) + "}";
    }
}
