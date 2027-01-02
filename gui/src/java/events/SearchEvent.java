package events;

import javafx.event.EventType;

public class SearchEvent extends ArenaEvent{
    public static final EventType<SearchEvent> SEARCH = 
        new EventType<>(ArenaEvent.ANY, "search");

    public static final EventType<SearchEvent> PREVIEW = 
        new EventType<>(ArenaEvent.ANY, "preview");

    private final String query;

    public SearchEvent(EventType<? extends SearchEvent> eventType, String query){
        super(eventType);
        this.query = query;
    }

    public String getQuery(){
        return query;
    }
}
