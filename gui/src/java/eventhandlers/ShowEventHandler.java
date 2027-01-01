package eventhandlers;

import events.ShowEvent;
import javafx.collections.FXCollections;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.control.ListView;
import models.Champion;
import store.ChampionStore;

public class ShowEventHandler implements EventHandler<ShowEvent>{
    private final ChampionStore store;
    private final ListView<Champion> championsList;

    public ShowEventHandler(ChampionStore store, ListView<Champion> championsList){
        this.store = store;
        this.championsList = championsList;
    }

    @Override
    public void handle(ShowEvent event){
        championsList.setItems(FXCollections.observableArrayList(store.getChampions()));
        
        int amount = switch (event.getEventType()) {
            case EventType<?> type when type == ShowEvent.SHOW10 -> 10;
            case EventType<?> type when type == ShowEvent.SHOW50 -> 50;
            default -> Integer.MAX_VALUE;
        };

        int size = championsList.getItems().size();
        int from = Math.min(amount, size);

        championsList.getItems().remove(from, size);
        System.out.printf("Showing %s items\n", championsList.getItems().size());
    }
}
