import java.util.ArrayList;
import java.util.List;

public class Portfolio {
    private int id;
    private Investor owner;
    private List<Investment> investments = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public Portfolio(int id, Investor owner) {
        this.id = id;
        this.owner = owner;
    }

    // Existing getter used by other code
    public int getId() {
        return id;
    }

    // Added getter to remove "owner not used" warning
    public Investor getOwner() {
        return owner;
    }

    // Optional getters for collections (useful and prevents unused warnings)
    public List<Investment> getInvestments() {
        return investments;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void addInvestment(Investment inv) {
        investments.add(inv);
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    /**
     * Calculates total invested vs current value.
     * @return double array [invested, current]
     */
    public double[] calculatePerformance() {
        double invested = 0.0;
        double current = 0.0;
        for (Investment i : investments) {
            invested += i.getQuantity() * i.getPrice();
            current += i.getQuantity() * i.getCurrentPrice();
        }
        return new double[]{invested, current};
    }

    @Override
    public String toString() {
        return "Portfolio{id=" + id + ", owner=" + (owner != null ? owner.getName() : "null") + "}";
    }
}