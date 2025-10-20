public class RewardPointsDecorator extends AccountDecorator {
    private long points = 0;

    public RewardPointsDecorator(Account inner) {
        super(inner);
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            long earned = (long)Math.floor(amount / 10.0);
            points += earned;
            inner.deposit(amount);
        }
    }

    @Override
    public void withdraw(double amount) {
        inner.withdraw(amount);
    }

    public long getPoints() {
        return points;
    }

    @Override
    public String getType() {
        return inner.getType() + "+Rewards";
    }

    @Override
    public String details() {
        return inner.details() + " | Rewards(points " + points + ")";
    }
}
