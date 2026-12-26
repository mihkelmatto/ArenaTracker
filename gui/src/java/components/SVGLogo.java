package components;

import javafx.scene.layout.StackPane;
import javafx.scene.shape.SVGPath;

public class SVGLogo extends StackPane{
    private SVGPath path;

    public SVGLogo(String svgPath){
        this.path = new SVGPath();
        this.path.setContent(svgPath);
        this.getChildren().add(this.path);
        this.prefWidthProperty().bind(this.heightProperty());
    }

    public void setSVG(String path){
        this.path.setContent(path);
    }
}
