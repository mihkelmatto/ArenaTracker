package eventhandlers;

import events.ArenaEvent;
import javafx.concurrent.Task;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import models.Champion;
import store.ChampionStore;

public class FameRefreshedHandler implements EventHandler<ArenaEvent>{
    private final ChampionStore store;
    private final ListView<Champion> championslist;
    private final Label lvl3;
    private final Label total;
    private final Button refresh;
    
    private boolean refreshing;

    public FameRefreshedHandler(
        ChampionStore store,
        ListView<Champion> championslist,
        Label lvl3,
        Label total,
        Button refresh
    ){
        this.store = store;
        this.championslist = championslist;
        this.refreshing = false;
        this.lvl3 = lvl3;
        this.total = total;
        this.refresh = refresh;
    }
    
    @Override
    public void handle(ArenaEvent event){
        if(refreshing){
            return;
        }
        refreshing = true;
        refresh.setText("Refreshing...");
        refresh.getStyleClass().add("refreshing");

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception{
                store.refreshFame();
                return null;
            }
        };

        task.setOnSucceeded(done -> {
            lvl3.setText(String.valueOf(store.getFame3Count()));
            total.setText(String.valueOf(store.getTotalFame()));
            championslist.refresh();

            refresh.setText("Refresh");
            refresh.getStyleClass().remove("refreshing");
            refreshing = false;
        });

        task.setOnFailed(failed -> {
            System.out.println("Fame update failed: " + failed.getSource().getException());

            refresh.setText("Refresh");
            refresh.getStyleClass().remove("refreshing");
            refreshing = false;
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }
}
