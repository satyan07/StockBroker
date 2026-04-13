package Subscribers;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import Model.StockData;
import Model.StockSymbol;
import Model.Value;

public class StockSubscriber implements Subscriber {

    private final Map<StockSymbol, StockData> stockMap;

    public StockSubscriber() {
        this.stockMap = new HashMap<>();
    }

    @Override
    public void update(StockSymbol symbol, Value value, LocalDateTime time) {
        if (!stockMap.containsKey(symbol)) {
            StockData stockData = new StockData(value, time);
            stockMap.put(symbol, stockData);
            System.out.println("Adding the latest stock price of " + symbol + " " + stockData.getValue().getAmount()
                    + " at" + stockData.getTimeStamp());
        } else {
            LocalDateTime prevTime = stockMap.get(symbol).getTimeStamp();
            StockData stockData = new StockData(value, time);
            if (prevTime.isBefore(stockData.getTimeStamp())) {
                stockMap.put(symbol, stockData);
                System.out.println("Updated the latest stock price of " + symbol + " "
                        + stockData.getValue().getAmount() + "at" + stockData.getTimeStamp());
            } else {
                System.out.println("We already have the latest updates");
            }
        }
    }

    public StockData getStockData(StockSymbol symbol) {
        return stockMap.get(symbol);
    }

    public int getTrackedStockCount() {
        return stockMap.size();
    }
}
