package components;

import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class Brand extends Hyperlink{

    public Brand(){
        HBox layout = new HBox(10, createLogo(), createTextbox());

        this.setGraphic(layout);
        this.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        this.getStylesheets().add(getClass().getResource("/stylesheets/components/brand.css").toExternalForm());
    }

    private VBox createTextbox(){
        Label name = new Label("ArenaTracker");
        Label subtitle = new Label("C H A M P I O N  I N D E X");

        VBox textbox = new VBox(name, subtitle);

        name.getStyleClass().add("brand-title");
        subtitle.getStyleClass().addAll("brand-subtitle");

        return textbox;
    }

    private Pane createLogo(){
        Rectangle left = new Rectangle(6, 6, 1, 16);
        Rectangle bottom = new Rectangle(14, 23, 10, 1);
        Rectangle right = new Rectangle(23, 6, 1, 10);

        Pane logo = new Pane(left, bottom, right);
        
        logo.setMinSize(30, 30);
        logo.setMaxSize(30, 30);
        logo.setRotate(45);
        logo.getStyleClass().add("logo");

        return logo;
    }
}
