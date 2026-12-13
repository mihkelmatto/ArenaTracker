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
        initLayout();
    }

    private void initLayout(){
        Label name = new Label("ArenaTracker");
        Label subtitle = new Label("C H A M P I O N  I N D E X");
        VBox textbox = new VBox(name, subtitle);

        Pane logo = createLogo();

        HBox content = new HBox(logo, textbox);
        content.setSpacing(10);

        this.setGraphic(content);
        this.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);

        name.getStyleClass().add("brand-title");
        subtitle.getStyleClass().addAll("brand-subtitle");


        this.getStylesheets().add(getClass().getResource("/stylesheets/components/brand.css").toExternalForm());
    }

    private Pane createLogo(){
        Pane logo = new Pane();
        
        logo.setMinSize(30, 30);
        logo.setMaxSize(30, 30);
        logo.getStyleClass().add("logo");

        Rectangle left = new Rectangle(6, 6, 1, 16);
        Rectangle bottom = new Rectangle(14, 23, 10, 1);
        Rectangle right = new Rectangle(23, 6, 1, 10);

        logo.getChildren().addAll(left, bottom, right);
        logo.setRotate(45);

        return logo;
    }
}
