import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class BankingFacade {
    private final Map<String, Account> accounts = new LinkedHashMap<>();

    public String openSavings(String owner, double initial, boolean insurance, boolean rewards, boolean taxopt) {
        Account acc = new SavingsAccount(owner, initial);
        acc = applyDecorators(acc, insurance, rewards, taxopt);
        String id = generateId(owner, "SAV");
        accounts.put(id, acc);
        return id;
    }

    public String openInvestment(String owner, double initial, boolean insurance, boolean rewards, boolean taxopt) {
        Account acc = new InvestmentAccount(owner, initial);
        acc = applyDecorators(acc, insurance, rewards, taxopt);
        String id = generateId(owner, "INV");
        accounts.put(id, acc);
        return id;
    }

    private Account applyDecorators(Account acc, boolean insurance, boolean rewards, boolean taxopt) {
        if (insurance) acc = new InsuranceDecorator(acc);
        if (rewards) acc = new RewardPointsDecorator(acc);
        if (taxopt) acc = new TaxOptimizerDecorator(acc);
        return acc;
    }

    private String generateId(String owner, String prefix) {
        String base = owner.replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
        return prefix + "-" + base + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public void deposit(String id, double amount) {
        get(id).deposit(amount);
    }

    public void withdraw(String id, double amount) {
        get(id).withdraw(amount);
    }

    public double balance(String id) {
        return get(id).getBalance();
    }

    public String statement(String id) {
        return get(id).details();
    }

    public void closeAccount(String id) {
        accounts.remove(id);
    }

    public Set<String> listAccounts() {
        return accounts.keySet();
    }

    private Account get(String id) {
        Account acc = accounts.get(id);
        if (acc == null) throw new IllegalArgumentException("Account not found: " + id);
        return acc;
    }
}
