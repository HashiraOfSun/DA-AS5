public abstract class AccountDecorator implements Account {
    protected final Account inner;

    protected AccountDecorator(Account inner) {
        this.inner = inner;
    }

    @Override
    public void deposit(double amount) {
        inner.deposit(amount);
    }

    @Override
    public void withdraw(double amount) {
        inner.withdraw(amount);
    }

    @Override
    public double getBalance() {
        return inner.getBalance();
    }

    @Override
    public String getOwner() {
        return inner.getOwner();
    }

    @Override
    public String getType() {
        return inner.getType();
    }

    @Override
    public String details() {
        return inner.details();
    }
}
