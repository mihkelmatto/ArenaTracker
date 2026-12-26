package views;

import components.ChampionCard;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import logic.ChampionService;
import models.Champion;

public class HomeView extends VBox{
    private ChampionService service;

    public HomeView(){
        this.service = new ChampionService();
        this.setPadding(new Insets(0, 0, 20, 0));

        ListView<Champion> championsList = createChampionsList();
        VBox.setVgrow(championsList, Priority.ALWAYS);

        this.getChildren().addAll(championsList);

        this.getStyleClass().add("view");
        this.getStylesheets().add(getClass().getResource("/stylesheets/views/homeview.css").toExternalForm());
    }

    private ListView<Champion> createChampionsList(){
        ListView<Champion> view = new ListView<>(FXCollections.observableArrayList(this.service.getChampions()));
        
        view.setCellFactory(list -> new ListCell<Champion>(){
            private final ChampionCard card = new ChampionCard();

            @Override
            protected void updateItem(Champion champion, boolean empty){
                super.updateItem(champion, empty);

                if(empty || champion == null){
                    setGraphic(null);
                    return;
                }
                
                this.card.setChampion(champion);
                setGraphic(card);
            }
        });

        view.getStyleClass().add("championslist");
        return view;
    }
}