package components;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

public class Header extends HBox{
    private Button login;

    public Header(){
        this.login = createLogin();
        initLayout();
        initListeners();
    }

    private void initLayout(){
        Brand brand = new Brand();
        Region spacer = new Region();


        this.setSpacing(10);
        HBox.setHgrow(spacer, Priority.ALWAYS);
        this.login.getStyleClass().add("login");

        this.setAlignment(Pos.CENTER_LEFT);

        this.getChildren().addAll(brand, spacer, this.login);
        this.getStylesheets().add(getClass().getResource("/stylesheets/components/header.css").toExternalForm());
    }

    private void initListeners(){
        this.login.setOnAction(e -> {
            System.out.println("Login action");
        });
    }

    private Button createLogin(){
        Button button = new Button("Sign in");
        SVGLogo profIcon = new SVGLogo("M4.5 21a7.5 7.5 0 0 1 15 0 " + "M12 3a4.5 4.5 0 1 1 0 9a4.5 4.5 0 1 1 0-9");
        StackPane circle = new StackPane();

        circle.getChildren().add(profIcon);
        button.setGraphic(circle);

        button.getStyleClass().add("login");
        circle.getStyleClass().add("circle");
        
        return button;
    }
}
