package Publishers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import Model.StockSymbol;
import Model.Value;
import Subscribers.Subscriber;

public class NSEExchangePublisher implements Publisher {

    private final String name;
    private String apiKey;
    private String url;
    private List<Subscriber> subscribers;

    public NSEExchangePublisher(String name) {
        this.name = "NSE Exchange";
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void addSubscriber(Subscriber s) {
        this.subscribers.add(s);
    }

    @Override
    public void removeSubscriber(Subscriber s) {
        this.subscribers.remove(s);
    }

    @Override
    public void notify(StockSymbol symbol, Value value, LocalDateTime timestamp) {
        for (Subscriber s : subscribers) {
            s.update(symbol, value, timestamp);
        }
    }

}
