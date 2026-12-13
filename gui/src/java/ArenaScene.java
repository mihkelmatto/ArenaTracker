import components.Header;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import router.Router;
import router.Routes;
import javafx.application.ColorScheme;

public class ArenaScene extends Scene{
    private BorderPane shell;
    private Header header;

    private Router router;

    public ArenaScene(){
        super(new BorderPane());
        this.shell = new BorderPane();
        this.header = new Header();
        this.router = new Router(this.shell);
        
        initLayout();

        this.getStylesheets().add(getClass().getResource("/stylesheets/ArenaTracker.css").toExternalForm());
    }

    private void initLayout(){
        getPreferences().setColorScheme(ColorScheme.DARK);
        BorderPane root = (BorderPane) this.getRoot();
        root.setCenter(this.shell);
        
        shell.setPadding(new Insets(0, 20, 0, 20));
        shell.setMinWidth(0);
        shell.setMaxWidth(1404);

        shell.getStyleClass().add("shell");

        shell.setTop(this.header);
        router.setView(Routes.HOME);
    }
}
