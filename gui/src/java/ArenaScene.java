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
        this.shell.setPadding(new Insets(0, 20, 0, 20));
        this.shell.setMinWidth(0);
        this.shell.setMaxWidth(1404);
        this.shell.getStyleClass().add("shell");
        
        this.router = new Router(this.shell);
        this.router.setView(Routes.HOME);

        BorderPane root = (BorderPane) this.getRoot();
        root.setCenter(this.shell);
        
        this.header = new Header();
        this.shell.setTop(this.header);

        getPreferences().setColorScheme(ColorScheme.DARK);
        this.getStylesheets().add(getClass().getResource("/stylesheets/ArenaTracker.css").toExternalForm());
    }
}
