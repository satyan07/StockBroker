package Publishers;

import java.time.LocalDateTime;

import Model.StockSymbol;
import Model.Value;
import Subscribers.Subscriber;

public interface Publisher {
    void addSubscriber(Subscriber s);
    void removeSubscriber(Subscriber s);
    void notify(StockSymbol symbol, Value value, LocalDateTime time);
}
