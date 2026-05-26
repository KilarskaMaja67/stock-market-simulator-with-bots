import strategie.MovingAverageStrategy;
import strategie.PanicStrategy;
import strategie.ReactiveStrategy;

import java.util.Arrays;
import java.util.List;

public class Tests {

    public static void main(String[] args)
    {
        System.out.println("START TESTS");

        testPanicStrategy();
        testAverageStrategy();
        testReactiveStrategyUp();
        testReactiveStrategyDown();

        System.out.println("TESTS END");
    }

    public static void testPanicStrategy()
    {
        System.out.println("testing panic strategy - when big drop is noticed announce BUY: ");
        List<Double> history= Arrays.asList(100.0, 50.0);//symulowany spadek 50%
        PanicStrategy strategy=new PanicStrategy(0.20); //powinno reagowac na spadek 20%

        String results=strategy.analyze("test", history);

        if(results.contains("SELL"))
        {
            System.out.println("PASSED");
        }
        else {
            System.out.println("FAILED! Expected SELL, recieved: "+ results);
        }
    }

    public static void testAverageStrategy() {
        System.out.println("testing moving average strategy - detects when current price is higher than average from previous days: ");
        List<Double> history = Arrays.asList(10.0, 10.0, 10.0, 15.0);//srednia 10, onecna 15
        MovingAverageStrategy strategy = new MovingAverageStrategy(3); //z 3 ostatnich dni

        String results = strategy.analyze("test", history);

        if (results.contains("BUY")) {
            System.out.println("PASSED");
        } else {
            System.out.println("FAILED! Expected BUY, recieved: " + results);
        }
    }
        public static void testReactiveStrategyUp()
        {
            System.out.println("testing reactive strategy version 1 - detects if we've been 'late' - market is overbought: ");
            List<Double> history= Arrays.asList(10.0, 11.0, 12.0, 13.0, 15.0);//rosnace
            ReactiveStrategy strategy=new ReactiveStrategy(4); //z 4 ostatnich dni

            String results=strategy.analyze("test", history);

            if(results.contains("SELL"))
            {
                System.out.println("PASSED");
            }
            else {
                System.out.println("FAILED! Expected SELL, recieved: "+ results);
            }
    }

    public static void testReactiveStrategyDown()
    {
        System.out.println("testing reactive strategy version 2 - detects if we've been 'late' - market is oversold: ");
        List<Double> history= Arrays.asList(15.0, 14.0, 13.0, 12.0, 11.0, 10.0);//rosnace
        ReactiveStrategy strategy=new ReactiveStrategy(5); //z 4 ostatnich dni

        String results=strategy.analyze("test", history);

        if(results.contains("BUY"))
        {
            System.out.println("PASSED");
        }
        else {
            System.out.println("FAILED! Expected BUY, recieved: "+ results);
        }
    }


}
