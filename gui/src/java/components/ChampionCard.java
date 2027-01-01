package components;

import java.io.File;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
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

public class ChampionCard extends HBox{
    private ObjectProperty<Champion> championProperty;

    private ImageView icon;
    private Label name;
    private Label fameLabel;
    private ProgressBar fameProgress;
    private Label games;
    
    public ChampionCard(){
        this.setSpacing(10);
        this.setAlignment(Pos.CENTER_LEFT);

        this.championProperty = new SimpleObjectProperty<>(new Champion("Loading", -1));
        this.championProperty.addListener(e -> {
            update();
        });

        this.icon = new ImageView();
        this.icon.setPreserveRatio(true);
        this.icon.getStyleClass().add("icon");

        this.name = new Label();
        this.name.getStyleClass().add("name");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        this.fameLabel = new Label();
        this.fameLabel.getStyleClass().add("fame");

        this.fameProgress = new ProgressBar();
        this.fameProgress.getStyleClass().add("fame-progress");
        HBox.setMargin(fameProgress, new Insets(0, 30, 0, 5));

        this.games = new Label("1");
        this.games.getStyleClass().add("games");

        this.getChildren().addAll(this.icon, this.name, spacer, fameLabel, fameProgress, this.games);
        this.getStylesheets().add(getClass().getResource("/stylesheets/components/championcard.css").toExternalForm());
    }

    public void setChampion(Champion champion){
        this.championProperty.setValue(champion);
    }

    private void update(){
        Champion champion = this.championProperty.getValue();

        File img = new File("data/images/", this.championProperty.getValue().getImage());
        String imageUrl = img.isFile()
            ? img.toURI().toString()
            : getClass().getResource("/images/windowicon.png").toExternalForm();

        this.icon.setImage(new Image(imageUrl));
        
        this.name.setText(champion.getName());
        this.fameLabel.setText(String.valueOf(champion.getFame()));
        this.fameProgress.setProgress(champion.getFame() / 3.0);
        this.games.setText(String.valueOf(champion.getGames()));
    }
}
