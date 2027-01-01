package eventhandlers;

import events.ShowEvent;
import javafx.collections.FXCollections;
import javafx.event.EventHandler;
import javafx.event.EventType;
import javafx.scene.control.ListView;
import logic.ChampionService;
import models.Champion;

public class ShowEventHandler implements EventHandler<ShowEvent>{
    private final ChampionService service;
    private final ListView<Champion> championsList;

    public ShowEventHandler(ChampionService service, ListView<Champion> championsList){
        this.service = service;
        this.championsList = championsList;
    }

    @Override
    public void handle(ShowEvent event){
        championsList.setItems(FXCollections.observableArrayList(service.getChampions()));
        
        int amount = switch (event.getEventType()) {
            case EventType<?> type when type == ShowEvent.SHOW10 -> 10;
            case EventType<?> type when type == ShowEvent.SHOW50 -> 50;
            default -> Integer.MAX_VALUE;
        };

        int size = championsList.getItems().size();
        int from = Math.min(amount, size);

        this.championsList.getItems().remove(from, size);
        System.out.printf("Showing %s items\n", championsList.getItems().size());
    }
}
