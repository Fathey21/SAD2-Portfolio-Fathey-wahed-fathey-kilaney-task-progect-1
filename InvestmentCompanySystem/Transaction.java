public class Transaction {
    private int transactionID;
    private String type;
    private double amount;
    private String date;
    private String status;

    public Transaction(int transactionID, String type, double amount, String date) {
        this.transactionID = transactionID;
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.status = "Pending";
    }

    public void executeTransaction() {
        status = "Completed";
        System.out.println("Transaction executed: " + transactionID);
    }

    public void cancelTransaction() {
        status = "Cancelled";
        System.out.println("Transaction cancelled: " + transactionID);
    }

    
    public int getTransactionID() {
        return transactionID;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionID=" + transactionID +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", date='" + date + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}