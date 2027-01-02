package events;

import javafx.event.EventType;

public class ChampionSearchEvent extends SearchEvent{
    public static final EventType<ChampionSearchEvent> SEARCH = 
        new EventType<>(SearchEvent.SEARCH, "searchChampions");

    public static final EventType<ChampionSearchEvent> PREVIEW = 
        new EventType<>(SearchEvent.PREVIEW, "previewChampions");        

    public ChampionSearchEvent(EventType<? extends ChampionSearchEvent> eventType, String query){
        super(eventType, query);
    }
}