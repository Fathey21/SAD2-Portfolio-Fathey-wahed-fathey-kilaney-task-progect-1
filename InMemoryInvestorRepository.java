import java.util.ArrayList;
import java.util.List;

public class InMemoryInvestorRepository implements InvestorRepository {
    private final List<Investor> investors = new ArrayList<>();

    @Override
    public Investor save(Investor investor) {
        if (findById(investor.getUserID()) == null) {
            investors.add(investor);
        }
        return investor;
    }

    @Override
    public Investor findById(int id) {
        for (Investor inv : investors) {
            if (inv.getUserID() == id) return inv;
        }
        return null;
    }

    @Override
    public List<Investor> findAll() {
        return List.copyOf(investors);
    }
}


