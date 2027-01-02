package eventhandlers;

import components.SearchBar;
import events.ChampionSearchEvent;
import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.event.EventType;
import models.Champion;
import store.ChampionStore;

public class ChampionSearchEventHandler implements EventHandler<ChampionSearchEvent>{
    private final ChampionStore store;
    private final SearchBar searchBar;
    private final ObservableList<Champion> championsListItems;

    public ChampionSearchEventHandler(ChampionStore store, SearchBar searchBar, ObservableList<Champion> championsListItems){
        this.store = store;
        this.searchBar = searchBar;
        this.championsListItems = championsListItems;
    }

    // TODO: add threading to search
    @Override
    public void handle(ChampionSearchEvent event){
        ObservableList<String> previewItems = searchBar.getPreviewItems();
        previewItems.clear();

        String query = event.getQuery();

        if(query.isBlank()){
            searchBar.setPromptText("Champion not found");
            return;
        }

        switch(event.getEventType()){
            case EventType<?> type when type == ChampionSearchEvent.SEARCH
                -> search(query);
            case EventType<?> type when type == ChampionSearchEvent.PREVIEW
                -> preview(query);
            default
                -> {}
        }
    }

    private void search(String query){
        Champion champion = store.findChampion(query);

        if(champion == null){
            searchBar.setPromptText("Champion not found");
            return;
        }

        championsListItems.remove(champion);
        championsListItems.addFirst(champion);
        searchBar.setPromptText("Search by champion name");
    }

    private void preview(String query){
        Champion champion = store.findChampion(query);
        if(champion == null){
            return;
        }

        searchBar.getPreviewItems().add(champion.getName());
    }
}