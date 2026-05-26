package strategie;

import java.util.List;

public class PanicStrategy implements Strategy {
    private double panicThreshold;

    public PanicStrategy(double thresholdPercent) {
        this.panicThreshold = thresholdPercent;
    }

    public void setPanicThreshold(double threshold) {
        this.panicThreshold = threshold;
    }

    @Override
    public String analyze(String companyName, List<Double> history) {
        double currentPrice = history.get(history.size() - 1);
        double previousPrice = history.get(history.size() - 2);

        if (currentPrice < previousPrice) {
            double drop = (previousPrice - currentPrice) / previousPrice;//procent o ile spadlo
            if (drop >= panicThreshold) {
                return "SELL (Stocks fell by " + String.format("%.1f", drop * 100) + "%)";
            }
        }
        return "WAIT";
    }
}
