package model;

public class Event {
    private final String sensorType;
    private final String message;
    private final long timestamp;
    private final int producerId;

    public Event(String sensorType, String message, int producerId) {
        this.sensorType = sensorType;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
        this.producerId = producerId;
    }

    public String getSensorType() {
        return sensorType;
    }

    public String getMessage() {
        return message;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public int getProducerId() {
        return producerId;
    }

    @Override
    public String toString() {
        return "Event{" +
                "sensorType='" + sensorType + '\'' +
                ", message='" + message + '\'' +
                ", timestamp=" + timestamp +
                ", producerId=" + producerId +
                '}';
    }
}
