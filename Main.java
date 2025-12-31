import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static int investorIDCounter = 1;
    private static int portfolioIDCounter = 1;
    private static int investmentIDCounter = 1;
    private static int transactionIDCounter = 1;
    private static final InvestorRepository investorRepository = new InMemoryInvestorRepository();
    private static final InvestmentAppService appService = new InvestmentAppService(investorRepository);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("    Investment Company System");
        System.out.println("=========================================");
        System.out.println();

        // عرض القائمة الرئيسية
        int choice;
        do {
            printMainMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("\nNo input detected. Exiting.");
                return;
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // لمسح buffer

            switch (choice) {
                case 1:
                    addInvestor();
                    break;
                case 2:
                    displayInvestors();
                    break;
                case 3:
                    managePortfolio();
                    break;
                case 4:
                    manageInvestments();
                    break;
                case 5:
                    manageTransactions();
                    break;
                case 6:
                    depositOrWithdraw();
                    break;
                case 7:
                    viewReports();
                    break;
                case 8:
                    System.out.println("\nThank you for using the system!");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please choose a number from 1-8");
            }
            if (choice != 8) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        } while (choice != 8);
    }

    private static void printMainMenu() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║          Main Menu                    ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║  1. Add New Investor                  ║");
        System.out.println("║  2. Display All Investors             ║");
        System.out.println("║  3. Manage Portfolios                 ║");
        System.out.println("║  4. Manage Investments                ║");
        System.out.println("║  5. Manage Transactions               ║");
        System.out.println("║  6. Deposit/Withdraw Funds            ║");
        System.out.println("║  7. View Reports                      ║");
        System.out.println("║  8. Exit                              ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.print("Choose an option: ");
    }

    private static void addInvestor() {
        System.out.println("\n════════════════════════════════");
        System.out.println("      Add New Investor");
        System.out.println("════════════════════════════════\n");

        System.out.print("Investor Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Initial Balance: ");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Risk Level (Low/Medium/High): ");
        String riskLevel = scanner.nextLine();

        Investor investor = appService.addInvestor(investorIDCounter++, name, email, password, balance, riskLevel);

        System.out.println("\n[SUCCESS] Investor added successfully!");
        System.out.println("Investor ID: " + investor.getUserID());
    }

    private static void displayInvestors() {
        System.out.println("\n════════════════════════════════");
        System.out.println("      Display All Investors");
        System.out.println("════════════════════════════════\n");

        if (appService.listInvestors().isEmpty()) {
            System.out.println("No investors registered!");
            return;
        }

        for (Investor investor : appService.listInvestors()) {
            System.out.println("─────────────────────────────────");
            System.out.println("Investor ID: " + investor.getUserID());
            System.out.println("Name: " + investor.getName());
            System.out.println("Email: " + investor.getEmail());
            System.out.println("Balance: $" + investor.getBalance());
            System.out.println("Risk Level: " + investor.getRiskLevel());
            System.out.println("Portfolios: " + investor.getPortfolios().size());
        }
    }

    private static void managePortfolio() {
        System.out.println("\n════════════════════════════════");
        System.out.println("      Manage Portfolios");
        System.out.println("════════════════════════════════\n");

        if (appService.listInvestors().isEmpty()) {
            System.out.println("No investors available! Please add an investor first.");
            return;
        }

        System.out.println("Available Investors:");
        for (Investor inv : appService.listInvestors()) {
            System.out.println(inv.getUserID() + ". " + inv.getName());
        }

        System.out.print("\nSelect Investor ID: ");
        int investorID = scanner.nextInt();
        scanner.nextLine();

        Investor selectedInvestor = appService.getInvestor(investorID);
        if (selectedInvestor == null) {
            System.out.println("Investor not found!");
            return;
        }

        System.out.println("\n1. Add New Portfolio");
        System.out.println("2. View Investor Portfolios");
        System.out.print("Choose: ");
        int option = scanner.nextInt();
        scanner.nextLine();

        if (option == 1) {
            Portfolio portfolio = appService.addPortfolio(investorID, portfolioIDCounter++);
            if (portfolio != null) {
                System.out.println("[SUCCESS] Portfolio " + portfolio.getId() + " added!");
            } else {
                System.out.println("[ERROR] Could not add portfolio.");
            }
        } else if (option == 2) {
            System.out.println("\nPortfolios of " + selectedInvestor.getName() + ":");
            for (Portfolio p : selectedInvestor.getPortfolios()) {
                System.out.println("  - Portfolio #" + p.getId());
                System.out.println("    Investments: " + p.getInvestments().size());
                System.out.println("    Transactions: " + p.getTransactions().size());
            }
        }
    }

    private static void manageInvestments() {
        System.out.println("\n════════════════════════════════");
        System.out.println("      Manage Investments");
        System.out.println("════════════════════════════════\n");

        if (appService.listInvestors().isEmpty()) {
            System.out.println("No investors available!");
            return;
        }

        System.out.print("Select Investor ID: ");
        int investorID = scanner.nextInt();
        scanner.nextLine();

        Investor investor = appService.getInvestor(investorID);
        if (investor == null || investor.getPortfolios().isEmpty()) {
            System.out.println("Investor has no portfolios!");
            return;
        }

        System.out.println("Available Portfolios:");
        for (Portfolio p : investor.getPortfolios()) {
            System.out.println(p.getId() + ". Portfolio #" + p.getId());
        }

        System.out.print("Select Portfolio ID: ");
        int portfolioID = scanner.nextInt();
        scanner.nextLine();

        // Verify portfolio exists
        Portfolio portfolio = findPortfolio(investorID, portfolioID);
        if (portfolio == null) {
            System.out.println("Portfolio not found!");
            return;
        }

        System.out.print("Investment Name: ");
        String name = scanner.nextLine();

        System.out.print("Investment Type: ");
        String type = scanner.nextLine();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Purchase Price: ");
        double purchasePrice = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Current Price: ");
        double currentPrice = scanner.nextDouble();
        scanner.nextLine();

        Investment investment = appService.addInvestment(investorID, portfolioID, investmentIDCounter++, name, type, quantity, purchasePrice, currentPrice);
        if (investment != null) {
            System.out.println("\n[SUCCESS] Investment added successfully!");
        } else {
            System.out.println("\n[ERROR] Could not add investment.");
        }
    }

    private static void manageTransactions() {
        System.out.println("\n════════════════════════════════");
        System.out.println("      Manage Transactions");
        System.out.println("════════════════════════════════\n");

        if (appService.listInvestors().isEmpty()) {
            System.out.println("No investors available!");
            return;
        }

        System.out.print("Select Investor ID: ");
        int investorID = scanner.nextInt();
        scanner.nextLine();

        Investor investor = appService.getInvestor(investorID);
        if (investor == null || investor.getPortfolios().isEmpty()) {
            System.out.println("Investor has no portfolios!");
            return;
        }

        System.out.println("Available Portfolios:");
        for (Portfolio p : investor.getPortfolios()) {
            System.out.println(p.getId() + ". Portfolio #" + p.getId());
        }

        System.out.print("Select Portfolio ID: ");
        int portfolioID = scanner.nextInt();
        scanner.nextLine();

        // Verify portfolio exists
        Portfolio portfolio = findPortfolio(investorID, portfolioID);
        if (portfolio == null) {
            System.out.println("Portfolio not found!");
            return;
        }

        System.out.print("Transaction Type (Buy/Sell): ");
        String type = scanner.nextLine();

        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        Transaction transaction = appService.addTransaction(investorID, portfolioID, transactionIDCounter++, type, amount, date);
        if (transaction != null) {
            System.out.println("\n[SUCCESS] Transaction added successfully!");
        } else {
            System.out.println("\n[ERROR] Could not add transaction.");
        }
    }

    private static void depositOrWithdraw() {
        System.out.println("\n════════════════════════════════");
        System.out.println("     Deposit/Withdraw Funds");
        System.out.println("════════════════════════════════\n");

        if (appService.listInvestors().isEmpty()) {
            System.out.println("No investors available!");
            return;
        }

        System.out.print("Select Investor ID: ");
        int investorID = scanner.nextInt();
        scanner.nextLine();

        Investor investor = appService.getInvestor(investorID);
        if (investor == null) {
            System.out.println("Investor not found!");
            return;
        }

        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.print("Choose: ");
        int option = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        if (option == 1) {
            boolean ok = appService.depositToInvestor(investorID, amount);
            if (ok) {
                System.out.println("[SUCCESS] Deposit completed!");
                System.out.println("New Balance: $" + investor.getBalance());
            } else {
                System.out.println("[ERROR] Could not complete deposit.");
            }
        } else if (option == 2) {
            double currentBalance = investor.getBalance();
            if (amount <= currentBalance) {
                appService.withdrawFromInvestor(investorID, amount);
                System.out.println("[SUCCESS] Withdrawal completed!");
                System.out.println("New Balance: $" + investor.getBalance());
            } else {
                System.out.println("[ERROR] Insufficient funds. Current balance: $" + currentBalance);
            }
        } else {
            System.out.println("[ERROR] Invalid option!");
        }
    }

    private static void viewReports() {
        System.out.println("\n════════════════════════════════");
        System.out.println("         Reports");
        System.out.println("════════════════════════════════\n");

        if (appService.listInvestors().isEmpty()) {
            System.out.println("No investors available!");
            return;
        }

        for (Investor investor : appService.listInvestors()) {
            System.out.println("\n" + "═".repeat(50));
            System.out.println("Investor: " + investor.getName());
            System.out.println("Balance: $" + investor.getBalance());
            System.out.println("Risk Level: " + investor.getRiskLevel());

            for (Portfolio portfolio : appService.listPortfolios(investor.getUserID())) {
                System.out.println("\n  Portfolio #" + portfolio.getId());
                
                if (portfolio.getInvestments().isEmpty()) {
                    System.out.println("    No investments");
                } else {
                    System.out.println("    Investments:");
                    for (Investment inv : portfolio.getInvestments()) {
                        double profitLoss = inv.calculateProfitLoss();
                        System.out.println("    - " + inv.getName() + " - Profit/Loss: $" + profitLoss);
                    }
                    double[] perf = appService.portfolioPerformance(investor.getUserID(), portfolio.getId());
                    if (perf != null) {
                        System.out.println("    Performance: invested=" + perf[0] + ", current=" + perf[1]);
                    }
                }

                System.out.println("    Transactions: " + portfolio.getTransactions().size());
                for (Transaction trans : portfolio.getTransactions()) {
                    System.out.println("    - " + trans.getType() + " - $" + trans.getAmount() + " (" + trans.getStatus() + ")");
                }
            }
        }
    }

    private static Portfolio findPortfolio(int investorId, int portfolioID) {
        for (Portfolio p : appService.listPortfolios(investorId)) {
            if (p.getId() == portfolioID) {
                return p;
            }
        }
        return null;
    }
}