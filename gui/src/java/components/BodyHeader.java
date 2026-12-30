package components;

import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

public class BodyHeader extends FlowPane{
    private VBox textbox;
    private HBox toolbar;

    public BodyHeader(String title, String desc1, String desc2, Node ... nodes){
        this.textbox = createTextbox(title, desc1, desc2);
        this.toolbar = createStatsPanel(nodes);

        this.getChildren().addAll(textbox, toolbar);
        this.setAlignment(Pos.TOP_LEFT);
        this.setRowValignment(VPos.BOTTOM);
        this.setHgap(20);
        this.setVgap(30);

        this.getStyleClass().add("bodyheader");
        this.getStylesheets().add(getClass().getResource("/stylesheets/components/bodyheader.css").toExternalForm());
    }
    public static VBox createStatBox(Label valueLabel, String description){
        Label descLabel = new Label(description);
        valueLabel.getStyleClass().add("stat");
        descLabel.getStyleClass().add("desc");

        VBox statBox = new VBox(5, valueLabel, descLabel);
        statBox.setAlignment(Pos.CENTER_LEFT);
        statBox.getStyleClass().add("statbox");

        return statBox;
    }
    
    private VBox createTextbox(String title, String desc1, String desc2){
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("title");
        Rectangle line = new Rectangle(20, 1);
        titleLabel.setGraphic(line);
        titleLabel.setContentDisplay(ContentDisplay.LEFT);
        titleLabel.setGraphicTextGap(8);
        
        // splits to [beginning:lastword]
        String[] tokens = desc1.strip().split("\\s+(?=\\S+$)", 2);
        Text desc1white = new Text(tokens.length == 2 ? tokens[0] + " " : "");
        Text desc1muted = new Text(tokens[tokens.length - 1]);

        Label desc1Label = new Label();
        desc1Label.setGraphic(new TextFlow(desc1white, desc1muted));
        desc1Label.getStyleClass().add("desc1");
        desc1muted.getStyleClass().add("muted");

        Label desc2Label = new Label(desc2);
        desc2Label.setWrapText(true);
        desc2Label.getStyleClass().add("desc2");
        
        VBox textbox = new VBox(titleLabel, desc1Label, desc2Label);
        textbox.getStyleClass().add("textbox");
        return textbox;
    }

    private HBox createStatsPanel(Node ... nodes){
        HBox toolbar = new HBox(nodes);

        toolbar.setAlignment(Pos.CENTER_LEFT);
        toolbar.setSpacing(10);
        toolbar.getStyleClass().add("statspanel");
        return toolbar;
    }

    @Override
    protected void layoutChildren(){
        super.layoutChildren();

        if (this.toolbar.getLayoutX() > this.textbox.getLayoutX()) {
            double rightEdge = getWidth() - snappedRightInset();
            this.toolbar.setLayoutX(rightEdge - this.toolbar.getWidth());
        }  
    }
}
