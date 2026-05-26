import strategie.ReactiveStrategy;
import strategie.MovingAverageStrategy;
import strategie.PanicStrategy;
import strategie.Strategy;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class NewProjectMarket  extends JFrame {
    private List<Company> companies = new ArrayList<>();
    private Company currentCompany; //obecna firma, wyswtlana na wykresie

    private Bot botSafe;
    private Bot botPanic;
    private Bot botReactive;

    private MyChartPanel chartPanel; //wykres
    private JTextArea logArea;//sys info
    private JComboBox<String> companySelector; //manewrowanie spolkami wywitlanaymi i ich dodawnie

    public NewProjectMarket() {
        setTitle("Market Bot Simulation");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // logi
        logArea = new JTextArea(8, 50);
        logArea.setEditable(false);
        JScrollPane scrollLog = new JScrollPane(logArea);
        scrollLog.setBorder(BorderFactory.createTitledBorder("BOT MESSAGES"));

        botSafe = new Bot("Moving Average bot", new MovingAverageStrategy(5), logArea);
        botPanic = new Bot("Panic bot", new PanicStrategy(0.05), logArea);
        botReactive=new Bot("Reaction bot", new ReactiveStrategy(5), logArea);

        //manewrowanie firmami
        JPanel topPanel = new JPanel(new GridLayout(2,1,5,5));
        JPanel row1 = new JPanel(new GridLayout(1, 2, 10, 0));
        // dodawnaie
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addPanel.setBorder(BorderFactory.createTitledBorder("ADD A NEW COMPANY"));
        JTextField nameField = new JTextField(10);
        JTextField priceField = new JTextField(5);
        JButton btnAdd = new JButton("ADD");

        addPanel.add(new JLabel("Name:"));
        addPanel.add(nameField);
        addPanel.add(new JLabel("Starter price:"));
        addPanel.add(priceField);
        addPanel.add(btnAdd);


        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("MARKET MANIPULATION"));
        companySelector = new JComboBox<>();
        companySelector.setPreferredSize(new Dimension(120, 25));

        JButton btnNextDay = new JButton("GENERATE NEW MARKET DAY");
       // btnNextDay.setBackground(new Color(200, 255, 200));

        controlPanel.add(new JLabel("Show chart for:"));
        controlPanel.add(companySelector);
       // controlPanel.add(Box.createHorizontalStrut(20));
        controlPanel.add(btnNextDay);

        row1.add(addPanel);
        row1.add(controlPanel);

        JPanel settingsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        settingsPanel.setBorder(BorderFactory.createTitledBorder("BOT PARAMETERS"));

        JTextField txtAvgDays = new JTextField("5", 3);
        JTextField txtPanicVal = new JTextField("0.05", 4);
        JTextField txtMoodDays = new JTextField("10", 3);
        JTextField txtUpDays=new JTextField("75",3);
        JTextField txtDownDays=new JTextField("60", 3);

        JButton btnUpdateStrategies = new JButton("UPDATE BOTS");
        //btnUpdateStrategies.setBackground(new Color(255, 255, 200));

        JPanel group1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        group1.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.LIGHT_GRAY)); // Linia oddzielająca
        group1.add(new JLabel("Avg Days:"));
        group1.add(txtAvgDays);
        group1.add(Box.createHorizontalStrut(10));
        group1.add(new JLabel("Panic Threshhold:"));
        group1.add(txtPanicVal);


        JPanel group2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        group2.add(new JLabel("Reactive Days:"));
        group2.add(txtMoodDays);
        group2.add(new JLabel("Up%:"));
        group2.add(txtUpDays);
        group2.add(new JLabel("Down%:"));
        group2.add(txtDownDays);

        settingsPanel.add(group1);
        settingsPanel.add(group2);
        settingsPanel.add(btnUpdateStrategies);


        topPanel.add(row1);
        topPanel.add(settingsPanel);

        add(topPanel, BorderLayout.NORTH);

        // wykres
        chartPanel = new MyChartPanel();
        add(chartPanel, BorderLayout.CENTER);
        add(scrollLog, BorderLayout.SOUTH);

        // nowa firma
        btnAdd.addActionListener(e -> {
            try {
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());

                if(name.isEmpty()) return;

                Company newCompany = new Company(name, price);

                //boty dla nowej firmy
                newCompany.addObserver(botSafe);
                newCompany.addObserver(botPanic);
                newCompany.addObserver(botReactive);

                // dodanie do selectora
                companies.add(newCompany);
                companySelector.addItem(name);

                //usuniecie wpisow
                nameField.setText("");
                priceField.setText("");

                logArea.append("SYSTEM: added new company: " + name + "\n");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Incorrect starting price");
            }
        });

        // zmiana wykresu czyli uaktywnienie spolki
        companySelector.addActionListener(e -> {
            String selectedName = (String) companySelector.getSelectedItem();
            if (selectedName != null) {
                for(Company c : companies) {
                    if(c.getName().equals(selectedName)) {
                        currentCompany = c;
                        chartPanel.setCompany(c);
                        break;
                    }
                }
            }
        });

        // generowanie dnia
        btnNextDay.addActionListener(e -> {
            if (companies.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No company charts to show, add a company!");
                return;
            }

            for(Company c : companies) {
                if(c==currentCompany)
                {
                    c.simulateDay();

                }
            }
            if (currentCompany != null) {
                chartPanel.setCompany(currentCompany);
            }
        });

        btnUpdateStrategies.addActionListener(e -> {
            try {
                int avgDays = Integer.parseInt(txtAvgDays.getText());
                double panicVal = Double.parseDouble(txtPanicVal.getText());
                int moodDays = Integer.parseInt(txtMoodDays.getText());
                int upDays=Integer.parseInt(txtUpDays.getText());
                int downDays=Integer.parseInt(txtDownDays.getText());


                Strategy s1 = botSafe.getStrategy();
                if (s1 instanceof MovingAverageStrategy) {
                    ((MovingAverageStrategy) s1).setDaysToCheck(avgDays);
                }

                Strategy s2 = botPanic.getStrategy();
                if (s2 instanceof PanicStrategy) {
                    ((PanicStrategy) s2).setPanicThreshold(panicVal);
                }


                Strategy s3 = botReactive.getStrategy();
                if (s3 instanceof ReactiveStrategy) {
                    ((ReactiveStrategy) s3).setPeriod(moodDays);
                    ((ReactiveStrategy) s3).setUpDays(upDays);
                    ((ReactiveStrategy) s3).setDownDays(downDays);
                }

                logArea.append("SYSTEM: updated bot parameters!\n");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "error! incorrect number formats.");
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new NewProjectMarket().setVisible(true);
        });
    }
}
