import java.util.List;

public interface InvestorRepository {
    Investor save(Investor investor);
    Investor findById(int id);
    List<Investor> findAll();
}


