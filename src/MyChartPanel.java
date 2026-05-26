import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MyChartPanel extends JPanel {
    private XYSeries series; // Seria danych (punkty na wykresie)
    private XYSeriesCollection dataset; // Zbiór serii (kontener na dane)
    private JFreeChart chart; // Obiekt wykresu
    private ChartPanel chartPanel; // Komponent Swingowy z biblioteki

    public MyChartPanel() {
        setLayout(new BorderLayout());

        // pusta seria
        series = new XYSeries("stock price");
        dataset = new XYSeriesCollection(series);

        chart = ChartFactory.createXYLineChart(
                "stock chart",
                "Day",
                "stock price",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        chartPanel = new ChartPanel(chart);
        chartPanel.setMouseWheelEnabled(true);
        add(chartPanel, BorderLayout.CENTER);
    }

    private void setMouseWheelEnabled(boolean b) {
    }

    public void setCompany(Company company) {
        series.clear();
        if (company == null) {
            chart.setTitle("No company selected");
            return;
        }

        chart.setTitle("stocks for: " + company.getName());
        List<Double> history = company.getHistory();

        //  i\numer dnia x, price -  y
        for (int i = 0; i < history.size(); i++) {
            series.add(i, history.get(i));
        }

    }

    public void refresh() {
        chartPanel.repaint();
    }
}