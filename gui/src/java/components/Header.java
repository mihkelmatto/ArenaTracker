package components;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class Header extends HBox{

    public Header(){
        Brand brand = new Brand();

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Button login = createLogin();

        this.setSpacing(10);
        this.setAlignment(Pos.CENTER_LEFT);
        this.getChildren().addAll(brand, spacer, login);

        this.getStylesheets().add(getClass().getResource("/stylesheets/components/header.css").toExternalForm());
    }

    private Button createLogin(){
        SVGLogo icon = new SVGLogo("M4.5 21a7.5 7.5 0 0 1 15 0 " + "M12 3a4.5 4.5 0 1 1 0 9a4.5 4.5 0 1 1 0-9");
        
        StackPane circle = new StackPane(icon);
        circle.getStyleClass().add("circle");
        
        Button button = new Button("Sign in");
        button.setGraphic(circle);
        button.getStyleClass().add("login");
        button.setOnAction(e -> System.out.println("Login action"));

        return button;
    }
}
