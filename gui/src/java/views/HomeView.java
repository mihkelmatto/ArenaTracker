package views;

import components.ChampionCard;
import eventhandlers.FameRefreshedHandler;
import events.ArenaEvent;
import components.BodyHeader;
import components.SVGLogo;
import javafx.collections.FXCollections;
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
    private Label fame3;
    private Label totalFame;
    private Button refresh;

    public HomeView(){
        this.service = new ChampionService();
        this.setPadding(new Insets(10, 0, 20, 0));

        this.fame3 = new Label("0");
        this.totalFame = new Label("0");
        this.refresh = new Button("Refresh");

        refresh.setOnAction(e -> {
            this.fireEvent(new ArenaEvent(ArenaEvent.REFRESH_FAME));
        });

        BodyHeader bHeader = createBodyHeader();

        ListView<Champion> championsList = createChampionsList();
        VBox.setVgrow(championsList, Priority.ALWAYS);

        this.addEventHandler(
            ArenaEvent.REFRESH_FAME, 
            new FameRefreshedHandler(this.service, championsList, this.fame3, this.totalFame, this.refresh)
        );

        this.getChildren().addAll(bHeader, createToolbar(), createListHeader(), championsList);

        this.getStyleClass().add("view");
        this.getStylesheets().add(getClass().getResource("/stylesheets/views/homeview.css").toExternalForm());
    }

    private BodyHeader createBodyHeader(){
        Label fame3Desc = new Label("AT FAME 3");
        VBox fame3Box = new VBox(5, this.fame3, fame3Desc);
        fame3Box.setAlignment(Pos.BOTTOM_CENTER);
        fame3Box.setAlignment(Pos.CENTER_LEFT);

        this.fame3.getStyleClass().add("stat");
        fame3Desc.getStyleClass().add("desc");
        fame3Box.getStyleClass().add("statbox");


        Label totalDesc = new Label("TOTAL FAME");
        VBox totalBox = new VBox(5, this.totalFame, totalDesc);
        totalBox.setAlignment(Pos.BOTTOM_CENTER);
        totalBox.setAlignment(Pos.CENTER_LEFT);

        this.totalFame.getStyleClass().add("stat");
        totalDesc.getStyleClass().add("desc");
        totalBox.getStyleClass().add("statbox");

        BodyHeader bodyHeader = new BodyHeader(
            "A R E N A  R O S T E R",
            "Your season journey",
            "Track your arena pool, compare fame levels, and keep your strongest picks within reach.",
            fame3Box,
            totalBox,
            refresh
        );

        return bodyHeader;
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

        view.getStyleClass().add("championslist");
        return view;
    }

}