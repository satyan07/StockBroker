import java.time.LocalDateTime;

import Model.Currency;
import Model.StockData;
import Model.StockSymbol;
import Model.Value;
import Publishers.NSEExchangePublisher;
import Subscribers.StockSubscriber;

public class App {
    public static void main(String[] args) {
        runDriverTests();
    }

    private static void runDriverTests() {
        System.out.println("Running Stock Broker driver tests...");

        testNewStockIsAdded();
        testLatestTimestampWins();
        testOlderTimestampIsIgnored();
        testMultipleSymbolsAreTrackedIndependently();

        System.out.println("All driver tests passed.");
    }

    private static void testNewStockIsAdded() {
        NSEExchangePublisher publisher = new NSEExchangePublisher("NSE");
        StockSubscriber subscriber = new StockSubscriber();
        publisher.addSubscriber(subscriber);

        LocalDateTime timestamp = LocalDateTime.of(2026, 4, 13, 10, 0);
        publisher.notify(StockSymbol.APPLE, new Value(Currency.USD, 210.50, null), timestamp);

        StockData latest = subscriber.getStockData(StockSymbol.APPLE);
        assertCondition(latest != null, "New stock should be added for first update");
        assertCondition(latest.getValue().getAmount() == 210.50, "Stored amount should match first update");
        assertCondition(latest.getTimeStamp().equals(timestamp), "Stored timestamp should match first update");

        System.out.println("[PASS] testNewStockIsAdded");
    }

    private static void testLatestTimestampWins() {
        NSEExchangePublisher publisher = new NSEExchangePublisher("NSE");
        StockSubscriber subscriber = new StockSubscriber();
        publisher.addSubscriber(subscriber);

        LocalDateTime firstTime = LocalDateTime.of(2026, 4, 13, 10, 0);
        LocalDateTime latestTime = LocalDateTime.of(2026, 4, 13, 10, 5);

        publisher.notify(StockSymbol.MSFT, new Value(Currency.USD, 410.25, null), firstTime);
        publisher.notify(StockSymbol.MSFT, new Value(Currency.USD, 415.75, null), latestTime);

        StockData latest = subscriber.getStockData(StockSymbol.MSFT);
        assertCondition(latest.getValue().getAmount() == 415.75, "Latest value should replace previous value");
        assertCondition(latest.getTimeStamp().equals(latestTime), "Latest timestamp should be stored");

        System.out.println("[PASS] testLatestTimestampWins");
    }

    private static void testOlderTimestampIsIgnored() {
        NSEExchangePublisher publisher = new NSEExchangePublisher("NSE");
        StockSubscriber subscriber = new StockSubscriber();
        publisher.addSubscriber(subscriber);

        LocalDateTime latestTime = LocalDateTime.of(2026, 4, 13, 11, 0);
        LocalDateTime olderTime = LocalDateTime.of(2026, 4, 13, 10, 45);

        publisher.notify(StockSymbol.GOOGL, new Value(Currency.USD, 155.20, null), latestTime);
        publisher.notify(StockSymbol.GOOGL, new Value(Currency.USD, 150.10, null), olderTime);

        StockData latest = subscriber.getStockData(StockSymbol.GOOGL);
        assertCondition(latest.getValue().getAmount() == 155.20, "Older update should not overwrite latest value");
        assertCondition(latest.getTimeStamp().equals(latestTime), "Older update should not overwrite timestamp");

        System.out.println("[PASS] testOlderTimestampIsIgnored");
    }

    private static void testMultipleSymbolsAreTrackedIndependently() {
        NSEExchangePublisher publisher = new NSEExchangePublisher("NSE");
        StockSubscriber subscriber = new StockSubscriber();
        publisher.addSubscriber(subscriber);

        publisher.notify(StockSymbol.APPLE, new Value(Currency.USD, 201.10, null), LocalDateTime.of(2026, 4, 13, 9, 30));
        publisher.notify(StockSymbol.SAMSNG, new Value(Currency.USD, 98.45, null), LocalDateTime.of(2026, 4, 13, 9, 31));

        assertCondition(subscriber.getTrackedStockCount() == 2, "Subscriber should track two independent symbols");
        assertCondition(subscriber.getStockData(StockSymbol.APPLE) != null, "APPLE should be present");
        assertCondition(subscriber.getStockData(StockSymbol.SAMSNG) != null, "SAMSNG should be present");

        System.out.println("[PASS] testMultipleSymbolsAreTrackedIndependently");
    }

    private static void assertCondition(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException("Driver test failed: " + message);
        }
    }
}
