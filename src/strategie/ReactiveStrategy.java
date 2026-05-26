package strategie;

import java.util.List;

public class ReactiveStrategy implements Strategy {
    private int period;
    private double upDays;
    private double downDays;

    public ReactiveStrategy(int period) {
        this.period = period;
        this.upDays=0.75;
        this.downDays=0.6;
    }

    public void setPeriod(int period) {
        this.period = period;
    }

    public void setDownDays(int d)
    {
        this.downDays=(double)d/100;
    }

    public void setUpDays(int d)
    {
        this.upDays=(double)d/100;
    }


    @Override
    public String analyze(String companyName, List<Double> history) {
        int ups = 0;
        int downs = 0;

        for (int i = history.size() - period; i < history.size(); i++) {
            double today = history.get(i);
            double yesterday = history.get(i - 1);

            if (today > yesterday) ups++;
            else if (today < yesterday) downs++;
        }

        if (ups >= (period * upDays)) {
            return "SELL (most people have bought, prices are high)";
        } else if (downs >= (period * downDays)) {
            return "BUY (most people have sold, prices are low)";
        }

        return "WAIT";
    }
}
