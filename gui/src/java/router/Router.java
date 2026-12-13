package router;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import views.HomeView;

public class Router {
    private BorderPane shell;

    public Router(BorderPane shell){
        this.shell = shell;
    }

    public void setView(Routes route){
        Pane view = switch(route){
            case HOME -> new HomeView();
        };

        this.shell.setCenter(view);
    }
}
