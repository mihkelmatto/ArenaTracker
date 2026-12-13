package views;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class HomeView extends VBox{

    public HomeView(){
        initLayout();
    }

    private void initLayout(){        
        Label l1 = new Label("label 1");
        Label l2 = new Label("label 2");
        Label l3 = new Label("label 3");

        this.getChildren().addAll(l1, l2, l3);
        this.getStyleClass().add("view");
        this.getStylesheets().add(getClass().getResource("/stylesheets/views/HomeView.css").toExternalForm());
    }
}