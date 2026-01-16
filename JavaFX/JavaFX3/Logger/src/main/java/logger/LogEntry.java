package logger;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Created: 01.06.2023
 *
 * @author Maximilian Ertl (maxer)
 */
public class LogEntry {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.uuuu HH:mm:ss");
    private final String  description;
    private final LocalDateTime timestamp;

    public LogEntry(LocalDateTime timestamp, String description) {
        this.timestamp = timestamp;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return getTimestamp().format(formatter) + ": " + getDescription();
    }
}
