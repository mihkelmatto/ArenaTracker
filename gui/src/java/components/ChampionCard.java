package components;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import models.Champion;

// TODO: add icon, games to Champion class

public class ChampionCard extends HBox{
    private Champion champion;

    private SVGLogo icon;
    private Label name;
    private Label fame;
    private Label games;

    public ChampionCard(){
        this.setSpacing(10);

        this.champion = new Champion("Loading", 0);

        this.icon = new SVGLogo("M4.5 21a7.5 7.5 0 0 1 15 0 " + "M12 3a4.5 4.5 0 1 1 0 9a4.5 4.5 0 1 1 0-9");
        this.icon.getStyleClass().add("icon");

        this.name = new Label();
        this.name.getStyleClass().add("name");

        this.fame = new Label();
        this.fame.getStyleClass().add("fame");

        this.games = new Label("1");
        this.games.getStyleClass().add("games");

        this.getChildren().addAll(this.icon, this.name, this.fame, this.games);
        this.getStylesheets().add(getClass().getResource("/stylesheets/components/championcard.css").toExternalForm());
    }

    public void setChampion(Champion champion){
        this.champion = champion;
        update();
    }
    
    private void update(){
        this.name.setText(this.champion.getName());
        this.fame.setText(String.valueOf(this.champion.getFame()));
    }
}
