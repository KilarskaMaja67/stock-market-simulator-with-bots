import strategie.Strategy;

import javax.swing.*;

public class Bot implements Observer{
    private String botName;
    private Strategy strategy;
    private JTextArea logOutput;

    public Bot(String name, Strategy strategy, JTextArea output) {
        this.botName = name;
        this.strategy = strategy;
        this.logOutput = output;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    @Override
    public void update(Company company) {
        String decision = strategy.analyze(company.getName(), company.getHistory());
        if (!decision.startsWith("WAIT")) {
            logOutput.append("[" + botName + "] " + company.getName() + "  " + decision+ "\n");
            logOutput.setCaretPosition(logOutput.getDocument().getLength());//dół ekranu
        }
    }
}
