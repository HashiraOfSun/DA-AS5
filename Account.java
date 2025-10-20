public interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    double getBalance();
    String getOwner();
    String getType();
    String details();
}
