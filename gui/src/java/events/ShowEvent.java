package events;

import javafx.event.EventType;

public class ShowEvent extends ArenaEvent{
    public static final EventType<ShowEvent> SHOW =
        new EventType<>(ArenaEvent.ANY, "show");

    public static final EventType<ShowEvent> SHOW10 =
        new EventType<>(SHOW, "show10");

    public static final EventType<ShowEvent> SHOW50 =
        new EventType<>(SHOW, "show50");
    
    public ShowEvent(EventType<? extends ShowEvent> eventType){
        super(eventType);
    }
}
