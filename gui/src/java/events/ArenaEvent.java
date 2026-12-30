package events;

import javafx.event.Event;
import javafx.event.EventType;

public class ArenaEvent extends Event{
    public static final EventType<ArenaEvent> REFRESH_FAME =
        new EventType<>(ArenaEvent.ANY, "refreshFame");

    public ArenaEvent(EventType<? extends ArenaEvent> eventType){
        super(eventType);
    }
}
