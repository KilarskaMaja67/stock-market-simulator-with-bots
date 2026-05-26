package strategie;

import java.util.List;

public class MovingAverageStrategy implements Strategy {
    private int daysToCheck; //okres ktory sprawczamy średnai kroczacą

    public MovingAverageStrategy(int days) {
        this.daysToCheck = days;
    }

    public void setDaysToCheck(int d)
    {
        this.daysToCheck=d;
    }

    @Override
    public String analyze(String companyName, List<Double> history) {
        if(history.size()<daysToCheck)
            return "WAIT";
        double currentPrice = history.get(history.size() - 1);
        double sum = 0;
        for (int i = history.size() - daysToCheck; i < history.size(); i++) {
            sum += history.get(i);
        }
        double average = sum / daysToCheck;//srednia z ostatnich dni

        if (currentPrice > average) {
            return "BUY (Current price is higher than average from the last days " + String.format("%.2f", currentPrice) + " > " + String.format("%.2f", average) + ")";
        } else {
            return "WAIT";
        }
    }


}
