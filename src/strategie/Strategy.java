package strategie;

import java.util.List;

public interface Strategy {
    String analyze(String companyName, List<Double> priceHistory);
}
