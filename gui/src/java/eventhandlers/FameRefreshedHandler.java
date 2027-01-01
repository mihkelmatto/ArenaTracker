package eventhandlers;

import events.ArenaEvent;
import javafx.concurrent.Task;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import logic.ChampionService;
import models.Champion;

public class FameRefreshedHandler implements EventHandler<ArenaEvent>{
    private final ChampionService service;
    private final ListView<Champion> championslist;
    private final Label lvl3;
    private final Label total;
    private final Button refresh;
    
    private boolean refreshing;

    public FameRefreshedHandler(
        ChampionService service,
        ListView<Champion> championslist,
        Label lvl3,
        Label total,
        Button refresh
    ){
        this.service = service;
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
        this.refresh.setText("Refreshing...");
        this.refresh.getStyleClass().add("refreshing");

        Task<Void> task = new Task<Void>() {
            @Override
            protected Void call() throws Exception{
                service.refreshFame();
                return null;
            }
        };

        task.setOnSucceeded(done -> {
            this.lvl3.setText(String.valueOf(service.getFame3Count()));
            this.total.setText(String.valueOf(service.getTotalFame()));
            this.championslist.refresh();

            this.refresh.setText("Refresh");
            this.refresh.getStyleClass().remove("refreshing");
            refreshing = false;
        });

        task.setOnFailed(failed -> {
            System.out.println("Fame update failed: " + failed.getSource().getException());

            this.refresh.setText("Refresh");
            this.refresh.getStyleClass().remove("refreshing");
            refreshing = false;
        });

        Thread thread = new Thread(task);
        thread.setDaemon(true);
        thread.start();
    }
}
