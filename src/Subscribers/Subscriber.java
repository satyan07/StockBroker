package Subscribers;

import java.time.LocalDateTime;

import Model.StockSymbol;
import Model.Value;

public interface Subscriber {
    void update(StockSymbol symbol, Value value, LocalDateTime timeStamp);

}
