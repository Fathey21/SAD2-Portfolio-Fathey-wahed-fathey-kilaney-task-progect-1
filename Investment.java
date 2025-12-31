public class Investment implements PricedAsset, Reportable {
    private int investmentID;
    private String name;
    private String type;
    private int quantity;
    private double purchasePrice;
    private double currentPrice;

    public Investment(int investmentID, String name, String type, int quantity, double purchasePrice, double currentPrice) {
        this.investmentID = investmentID;
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.purchasePrice = purchasePrice;
        this.currentPrice = currentPrice;
    }

    // getters لتجنب تحذيرات الحقول غير المستخدمة
    public int getInvestmentID() {
        return investmentID;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    // اسم الدالة متوافق مع باقي المشروع (getPrice)
    public double getPrice() {
        return purchasePrice;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    // For PricedAsset compatibility naming
    public double getPurchasePrice() {
        return purchasePrice;
    }

    public double calculateProfitLoss() {
        return (currentPrice - purchasePrice) * quantity;
    }

    public void updatePrice(double newPrice) {
        this.currentPrice = newPrice;
    }

    @Override
    public String toString() {
        return "Investment{" +
                "investmentID=" + investmentID +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", quantity=" + quantity +
                ", purchasePrice=" + purchasePrice +
                ", currentPrice=" + currentPrice +
                '}';
    }

    @Override
    public String toReportString() {
        return name + " [" + type + "] qty=" + quantity +
                ", buy=" + purchasePrice + ", now=" + currentPrice +
                ", P/L=" + calculateProfitLoss();
    }
}