package views;

import components.ChampionCard;
import eventhandlers.FameRefreshedHandler;
import eventhandlers.ShowEventHandler;
import events.ArenaEvent;
import events.ShowEvent;
import components.BodyHeader;
import components.SVGLogo;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import models.Champion;
import store.ChampionStore;
import store.LocalChampionStore;
import utils.ChampionCompare;

public class HomeView extends VBox{
    private final ChampionStore store;

    private final ListView<Champion> championsList;
    private final Label fame3;
    private final Label totalFame;
    private final Button refresh;

    public HomeView(){
        this.store = new LocalChampionStore();
        
        this.championsList = createChampionsList();
        this.fame3 = new Label(String.valueOf(store.getFame3Count()));
        this.totalFame = new Label(String.valueOf(store.getTotalFame()));
        this.refresh = new Button("Refresh");

        refresh.setOnAction(e -> {
            this.fireEvent(new ArenaEvent(ArenaEvent.REFRESH_FAME));
        });

        BodyHeader bodyHeader = new BodyHeader(
            "A R E N A  R O S T E R",
            "Your season journey",
            "Track your arena pool, compare fame levels, and keep your strongest picks within reach.",
            BodyHeader.createStatBox(fame3, "AT FAME 3"),
            BodyHeader.createStatBox(totalFame, "TOTAL FAME"),
            refresh
        );

        this.addEventHandler(
            ArenaEvent.REFRESH_FAME, 
            new FameRefreshedHandler(store, championsList, fame3, totalFame, refresh)
        );

        this.addEventHandler(
            ShowEvent.SHOW, new ShowEventHandler(store, championsList)
        );

        this.getChildren().addAll(bodyHeader, createToolbar(), createListHeader(), championsList);
        this.setPadding(new Insets(10, 0, 20, 0));

        this.getStyleClass().add("view");
        this.getStylesheets().add(getClass().getResource("/stylesheets/views/homeview.css").toExternalForm());
    }

    private HBox createToolbar(){
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox toolBar = new HBox(10, createSearchBox(), spacer, createSortBox(), createShowButtons());
        toolBar.setAlignment(Pos.CENTER_LEFT);
        toolBar.getStyleClass().add("toolbar");

        return toolBar;
    }

    private HBox createSearchBox(){
        SVGLogo searchLogo = new SVGLogo("M18 11 A7 7 0 1 0 4 11 A7 7 0 1 0 18 11 Z M20 20 L16 16");

        TextField searchBar = new TextField();
        searchBar.setPromptText("Search by champion name...");
        searchBar.getStyleClass().add("searchbar");
        
        HBox searchBox = new HBox(searchLogo, searchBar);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.getStyleClass().add("searchbox");

        searchBar.setOnKeyPressed(key -> {
            if(key.getCode() == KeyCode.ENTER){
                String query = searchBar.getText().strip();
                searchBar.clear();
                System.out.println("Searching champion: " + query);
                
                Champion champion = store.findChampion(query);

                if(champion == null){
                    searchBar.setPromptText("Champion not found");
                    return;
                }

                ObservableList<Champion> obsList = championsList.getItems();

                obsList.removeAll(champion);
                obsList.addFirst(champion);

                searchBar.setPromptText("Search by champion name...");
            }
        });

        return searchBox;
    }

    private HBox createSortBox(){
        ComboBox<String> sortBy = new ComboBox<>(
            FXCollections.observableArrayList("Name", "Fame", "Games")
        );
        sortBy.setValue("Name");
        sortBy.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                System.out.println("Sorting champions by " + newValue);
                championsList.getItems().sort(ChampionCompare.getComparator(newValue));
                championsList.refresh();
            }
        });

        Label sortLabel = new Label("Sort");

        HBox sortBox = new HBox(sortLabel, sortBy);
        sortBox.getStyleClass().add("sortbox");
        sortBox.setAlignment(Pos.CENTER_LEFT);

        return sortBox;
    }

    private HBox createShowButtons(){
        ObjectProperty<Node> active = new SimpleObjectProperty<>();
        active.addListener((observable, oldValue, newValue) -> {
            if(oldValue != null) oldValue.getStyleClass().remove("active");
            if(newValue != null) newValue.getStyleClass().add("active");
        });

        Label showLabel = new Label("Show");
        Button show10 = new Button("10");
        show10.setOnAction(e -> {
            active.setValue(show10);
            this.fireEvent(new ShowEvent(ShowEvent.SHOW10));
        });
        
        Button show50 = new Button("50");
        show50.setOnAction(e -> {
            active.setValue(show50);
            this.fireEvent(new ShowEvent(ShowEvent.SHOW50));
        });
        
        Button showAll = new Button("All");
        showAll.setOnAction(e -> {
            active.setValue(showAll);
            this.fireEvent(new ShowEvent(ShowEvent.SHOW));
        });

        active.setValue(showAll);

        HBox buttonsBox = new HBox(showLabel, show10, show50, showAll);
        buttonsBox.setAlignment(Pos.CENTER_LEFT);
        buttonsBox.getStyleClass().add("buttonsbox");

        return buttonsBox;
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
            FXCollections.observableArrayList(store.getChampions())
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
                
                card.setChampion(champion);
                setGraphic(card);
            }
        });

        VBox.setVgrow(view, Priority.ALWAYS);
        view.getStyleClass().add("championslist");

        return view;
    }

}