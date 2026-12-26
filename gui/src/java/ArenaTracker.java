import java.io.File;
import java.net.URISyntaxException;
import java.util.Locale;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ArenaTracker extends Application{

    @Override
    public void start(Stage stage){
        loadFonts();
        stageInit(stage);
        
        stage.setScene(new ArenaScene());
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

    private void loadFonts(){
        try{
            File dir = new File(ArenaTracker.class.getResource("/fonts").toURI());

            for(String family : new String[] {"DM_Mono", "Manrope"}){
                File familyDir = new File(dir, family);
                File[] fontFiles = familyDir.listFiles(file -> file.isFile() && file.getName().toLowerCase(Locale.ROOT).endsWith(".ttf"));
                
                for(File file : fontFiles){
                    Font.loadFont(file.toURI().toString(), 14);
                }
            }
        }
        catch(URISyntaxException e){
            e.printStackTrace();
            System.exit(-1);
        }
    }
}
