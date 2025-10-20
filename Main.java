public class Main {
    public static void main(String[] args) {
        BankingFacade bank = new BankingFacade();

        String sav1 = bank.openSavings("Tamir", 1000, true, true, false);
        String inv1 = bank.openInvestment("Tamir", 5000, false, true, true);

        bank.deposit(sav1, 1200);
        bank.deposit(inv1, 3000);

        bank.withdraw(inv1, 1000);

        System.out.println("Accounts:");
        for (String id : bank.listAccounts()) {
            System.out.println(id + " -> " + bank.statement(id));
        }

        System.out.println("Balances:");
        System.out.println(sav1 + " = " + String.format("%.2f", bank.balance(sav1)));
        System.out.println(inv1 + " = " + String.format("%.2f", bank.balance(inv1)));
    }
}
