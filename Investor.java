import java.util.ArrayList;
import java.util.List;

public class Investor extends User {
    private double balance;
    private String riskLevel;
    private List<Portfolio> portfolios;

    public Investor(int userID, String name, String email, String password, double balance, String riskLevel) {
        super(userID, name, email, password, "Investor");
        this.balance = balance;
        this.riskLevel = riskLevel;
        this.portfolios = new ArrayList<>();
    }

    public void addPortfolio(Portfolio p) {
        portfolios.add(p);
    }

    public void viewPortfolio() {
        System.out.println(getName() + " has " + portfolios.size() + " portfolios.");
    }

    public void depositFunds(double amount) {
        balance += amount;
    }

    public boolean withdrawFunds(double amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    // Suppress unused warning for alternate naming
    @SuppressWarnings("unused")
    public String getRiskProfile() {
        return riskLevel;
    }

    public double getBalance() {
        return balance;
    }

    public List<Portfolio> getPortfolios() {
        return portfolios;
    }
}