public class TaxOptimizerDecorator extends AccountDecorator {
    private double savedTax = 0.0;
    private final double rebateRate;

    public TaxOptimizerDecorator(Account inner) {
        this(inner, 0.02);
    }

    public TaxOptimizerDecorator(Account inner, double rebateRate) {
        super(inner);
        this.rebateRate = rebateRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0) {
            inner.withdraw(amount);
            double rebate = amount * rebateRate;
            inner.deposit(rebate);
            savedTax += rebate;
        }
    }

    public double getSavedTax() {
        return savedTax;
    }

    @Override
    public String getType() {
        return inner.getType() + "+TaxOpt";
    }

    @Override
    public String details() {
        return inner.details() + " | TaxOpt(saved " + String.format("%.2f", savedTax) + ")";
    }
}
