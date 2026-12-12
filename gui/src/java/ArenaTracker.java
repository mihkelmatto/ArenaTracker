import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class ArenaTracker extends Application{
    @Override
    public void start(Stage stage){
        stageInit(stage);

        stage.show();
    }

    private void stageInit(Stage stage){
        Image icon = new Image("/images/windowicon.png");
        stage.getIcons().add(icon);
        stage.setTitle("ArenaTracker");

        stage.setWidth(1000);
        stage.setHeight(750);

        stage.setOnCloseRequest(event -> {
            //

            Platform.exit();
            System.exit(0);
        });
    }
}
