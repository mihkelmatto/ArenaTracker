package views;

import components.ChampionCard;
import components.SVGLogo;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import logic.ChampionService;
import models.Champion;

public class HomeView extends VBox{
    private ChampionService service;

    public HomeView(){
        this.service = new ChampionService();
        this.setPadding(new Insets(10, 0, 20, 0));

        ListView<Champion> championsList = createChampionsList();
        VBox.setVgrow(championsList, Priority.ALWAYS);

        this.getChildren().addAll(createToolbar(), createListHeader(), championsList);

        this.getStyleClass().add("view");
        this.getStylesheets().add(getClass().getResource("/stylesheets/views/homeview.css").toExternalForm());
    }

    private HBox createToolbar(){
        SVGLogo searchLogo = new SVGLogo("M18 11 A7 7 0 1 0 4 11 A7 7 0 1 0 18 11 Z M20 20 L16 16");
        TextField searchBar = new TextField();
        searchBar.setPromptText("Search by champion name...");
        searchBar.getStyleClass().add("searchbar");
        HBox searchBox = new HBox(searchLogo, searchBar);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.getStyleClass().add("searchbox");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);


        ComboBox<String> sortBy = new ComboBox<>(
            FXCollections.observableArrayList("Name", "Fame", "Games")
        );
        sortBy.setValue("Name");

        Label sortLabel = new Label("Sort");
        HBox sortBox = new HBox(sortLabel, sortBy);
        sortBox.getStyleClass().add("sortbox");
        sortBox.setAlignment(Pos.CENTER_LEFT);


        Label showLabel = new Label("Show");
        Button show10 = new Button("10");
        Button show50 = new Button("50");
        Button showAll = new Button("All");
        HBox buttonsBox = new HBox(showLabel, show10, show50, showAll);
        buttonsBox.setAlignment(Pos.CENTER_LEFT);
        buttonsBox.getStyleClass().add("buttonsbox");

        
        HBox toolBar = new HBox(10, searchBox, spacer, sortBox, buttonsBox);
        toolBar.setAlignment(Pos.CENTER_LEFT);
        toolBar.getStyleClass().add("toolbar");

        return toolBar;
    }

    private HBox createListHeader(){
        Label name = new Label("CHAMPION");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label fame = new Label("FAME");
        Label games = new Label("GAMES");
        HBox.setMargin(games, new Insets(0, 0, 0, 125));

        HBox listHeader = new HBox(name, spacer, fame, games);
        listHeader.setAlignment(Pos.CENTER_LEFT);
        listHeader.getStyleClass().add("listheader");

        return listHeader;
    }

    private ListView<Champion> createChampionsList(){
        ListView<Champion> view = new ListView<>(
            FXCollections.observableArrayList(this.service.getChampions())
        );
        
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

        view.getItems().addListener((ListChangeListener<Champion>) change -> {
            if(change.wasAdded()){
                
            }
        });

        view.getStyleClass().add("championslist");
        return view;
    }

}