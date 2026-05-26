import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Company {
    private String name;
    private double currentPrice;
    private List<Double> priceHistory;
    private List<Observer> observers;
    private Random random;

    public Company(String name, double startPrice) {
        this.name = name;
        this.currentPrice = startPrice;
        this.priceHistory = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.priceHistory.add(startPrice);
        this.random = new Random();

        generateHistory(startPrice);
    }

    public void generateHistory(double startPrice)
    {
        double tempPrice = startPrice;

        for (int i = 0; i < 30; i++) {//na 30 dni do tylu
            this.priceHistory.add(tempPrice);

            double change = (random.nextDouble() * 0.10) - 0.05; // zmiana miedzy -5% a +5%
            tempPrice = tempPrice * (1.0 + change);

            if (tempPrice < 0.01) tempPrice = 0.01;
        }
        this.currentPrice = tempPrice;
    }

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void simulateDay() {
        double change = (random.nextDouble() * 0.10) - 0.05; //taka sama zmiana

        this.currentPrice = this.currentPrice * (1.0 + change);
        if (this.currentPrice < 0.01) this.currentPrice = 0.01;
        this.priceHistory.add(this.currentPrice);
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(this);
        }
    }

    public String getName() { return name; }
    public double getCurrentPrice() { return currentPrice; }
    public List<Double> getHistory() { return priceHistory; }

}
