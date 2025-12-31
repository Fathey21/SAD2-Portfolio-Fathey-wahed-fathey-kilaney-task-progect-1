import java.util.List;
import java.util.Collections;

public class InvestmentAppService {
    private final InvestorRepository investorRepository;

    public InvestmentAppService(InvestorRepository investorRepository) {
        this.investorRepository = investorRepository;
    }

    public Investor addInvestor(int id, String name, String email, String password, double balance, String riskLevel) {
        Investor investor = new Investor(id, name, email, password, balance, riskLevel);
        return investorRepository.save(investor);
    }

    public Investor getInvestor(int investorId) {
        return investorRepository.findById(investorId);
    }

    public List<Investor> listInvestors() {
        return Collections.unmodifiableList(investorRepository.findAll());
    }

    public List<Portfolio> listPortfolios(int investorId) {
        Investor investor = investorRepository.findById(investorId);
        if (investor == null) return Collections.emptyList();
        return Collections.unmodifiableList(investor.getPortfolios());
    }

    public Portfolio addPortfolio(int investorId, int portfolioId) {
        Investor investor = investorRepository.findById(investorId);
        if (investor == null) return null;
        Portfolio portfolio = new Portfolio(portfolioId, investor);
        investor.addPortfolio(portfolio);
        return portfolio;
    }

    public Investment addInvestment(int investorId, int portfolioId, int investmentId, String name, String type, int quantity, double purchasePrice, double currentPrice) {
        Portfolio portfolio = findPortfolio(investorId, portfolioId);
        if (portfolio == null) return null;
        Investment inv = new Investment(investmentId, name, type, quantity, purchasePrice, currentPrice);
        portfolio.addInvestment(inv);
        return inv;
    }

    public Transaction addTransaction(int investorId, int portfolioId, int transactionId, String type, double amount, String date) {
        Portfolio portfolio = findPortfolio(investorId, portfolioId);
        if (portfolio == null) return null;
        Transaction t = new Transaction(transactionId, type, amount, date);
        portfolio.addTransaction(t);
        return t;
    }

    public boolean depositToInvestor(int investorId, double amount) {
        Investor investor = investorRepository.findById(investorId);
        if (investor == null || amount < 0) return false;
        investor.depositFunds(amount);
        return true;
    }

    public boolean withdrawFromInvestor(int investorId, double amount) {
        Investor investor = investorRepository.findById(investorId);
        if (investor == null || amount < 0) return false;
        return investor.withdrawFunds(amount);
    }

    public double[] portfolioPerformance(int investorId, int portfolioId) {
        Portfolio portfolio = findPortfolio(investorId, portfolioId);
        if (portfolio == null) return null;
        return portfolio.calculatePerformance();
    }

    private Portfolio findPortfolio(int investorId, int portfolioId) {
        Investor investor = investorRepository.findById(investorId);
        if (investor == null) return null;
        for (Portfolio p : investor.getPortfolios()) {
            if (p.getId() == portfolioId) {
                return p;
            }
        }
        return null;
    }
}


