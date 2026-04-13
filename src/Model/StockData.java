package Model;

import java.time.LocalDateTime;

public class StockData {
    private Value value;
    private LocalDateTime timeStamp;

    public StockData(Value value, LocalDateTime timeStamp) {
        this.value = value;
        this.timeStamp = timeStamp;
    }

    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
