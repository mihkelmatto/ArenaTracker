package components;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import models.Champion;

// TODO: add icon, games to Champion class

public class ChampionCard extends HBox{
    private Champion champion;
    private IntegerProperty fame;

    private ImageView icon;
    private Label name;
    private Label games;

    public ChampionCard(){
        this.setSpacing(10);
        this.setAlignment(Pos.CENTER_LEFT);

        this.champion = new Champion("Loading", 0);
        this.fame = new SimpleIntegerProperty(0);

        this.icon = new ImageView(new Image(getClass().getResourceAsStream("/images/champion-icon.png")));
        this.icon.setPreserveRatio(true);
        this.icon.getStyleClass().add("icon");

        this.name = new Label();
        this.name.getStyleClass().add("name");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label fameLabel = new Label();
        fameLabel.textProperty().bind(this.fame.asString());
        fameLabel.getStyleClass().add("fame");

        ProgressBar fameProgress = new ProgressBar();
        fameProgress.progressProperty().bind(this.fame.divide(3.0));
        fameProgress.getStyleClass().add("fame-progress");
        HBox.setMargin(fameProgress, new Insets(0, 30, 0, 5));

        this.games = new Label("1");
        this.games.getStyleClass().add("games");

        this.getChildren().addAll(this.icon, this.name, spacer, fameLabel, fameProgress, this.games);
        this.getStylesheets().add(getClass().getResource("/stylesheets/components/championcard.css").toExternalForm());
    }

    public void setChampion(Champion champion){
        this.champion = champion;
        update();
    }
    
    private void update(){
        this.name.setText(this.champion.getName());
        this.fame.setValue(this.champion.getFame());
    }
}
