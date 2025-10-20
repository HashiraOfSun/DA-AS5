public class InsuranceDecorator extends AccountDecorator {
    private final double premiumRate;

    public InsuranceDecorator(Account inner) {
        this(inner, 0.01);
    }

    public InsuranceDecorator(Account inner, double premiumRate) {
        super(inner);
        this.premiumRate = premiumRate;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            inner.deposit(amount);
            double premium = amount * premiumRate;
            if (premium > 0 && premium <= inner.getBalance()) {
                inner.withdraw(premium);
            }
        }
    }

    @Override
    public String getType() {
        return inner.getType() + "+Insurance";
    }

    @Override
    public String details() {
        return inner.details() + " | Insurance(premium " + (int)(premiumRate * 100) + "%)";
    }
}
