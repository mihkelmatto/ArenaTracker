package components;


import events.ChampionSearchEvent;
import javafx.animation.PauseTransition;
import javafx.beans.binding.Bindings;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Bounds;
import javafx.geometry.Pos;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.HBox;
import javafx.stage.Popup;
import javafx.stage.PopupWindow.AnchorLocation;
import javafx.util.Duration;

public class SearchBar extends HBox{
    private final TextField textfield;
    private final Popup popup;
    private final ListView<String> popupView;

    public SearchBar(){
        SVGLogo logo = new SVGLogo("M18 11 A7 7 0 1 0 4 11 A7 7 0 1 0 18 11 Z M20 20 L16 16");
        this.textfield = new TextField();
        this.popup = new Popup();
        this.popupView = createPopupView();

        PauseTransition previewDelay = new PauseTransition(Duration.millis(300));
        textfield.textProperty().addListener((obs, oldVal, newVal) -> {
            previewDelay.playFromStart();
        });
        previewDelay.setOnFinished(e -> {
            if(textfield.getText().isBlank()){
                return;
            }
            this.fireEvent(new ChampionSearchEvent(ChampionSearchEvent.PREVIEW, textfield.getText()));
            showPopup();
        });


        textfield.setOnKeyPressed(key -> {
            if(key.getCode() == KeyCode.ENTER){
                search(textfield.getText());
            }
        });
        popup.getScene().addEventFilter(KeyEvent.KEY_PRESSED, key -> {
            if(key.getCode() == KeyCode.ENTER){
                key.consume();
                search(textfield.getText());
            }
        });
        
        popup.getContent().add(popupView);
        popup.setAutoHide(true);
        
        this.setAlignment(Pos.CENTER_LEFT);
        this.getChildren().addAll(logo, textfield);
        this.getStylesheets().add(getClass().getResource("/stylesheets/components/searchbar.css").toExternalForm());
        popupView.getStylesheets().addAll(
            getClass().getResource("/stylesheets/ArenaTracker.css").toExternalForm(),
            getClass().getResource("/stylesheets/components/searchbar.css").toExternalForm()
        );
    }

    private ListView<String> createPopupView(){
        ListView<String> listView = new ListView<>(FXCollections.observableArrayList());

        double rowHeight = 35;
        listView.setFixedCellSize(rowHeight);
        listView.setMinHeight(rowHeight);
        listView.setMaxHeight(3 * rowHeight);
        listView.prefHeightProperty().bind(
            Bindings.createDoubleBinding(
                () -> rowHeight * Math.max(1, Math.min(3, listView.getItems().size())),
                listView.getItems()
        ));

        listView.setCellFactory(view -> {
            ListCell<String> cell = new ListCell<>(){
                @Override
                protected void updateItem(String item, boolean empty){
                    super.updateItem(item, empty);
                    setText(empty ? null : item);
                }
            };

            cell.setOnMouseClicked(event -> {
                if(!cell.isEmpty() && event.getButton() == MouseButton.PRIMARY){
                    search(cell.getItem());
                    popup.hide();
                }
            });

            return cell;
        });

        return listView;
    }

    private void search(String query){
        textfield.clear();
        popup.hide();
        this.fireEvent(new ChampionSearchEvent(ChampionSearchEvent.SEARCH, query));
    }

    private void showPopup(){
        if(popup.isShowing()){
            return;
        }

        Bounds bounds = textfield.localToScreen(textfield.getBoundsInLocal());
        popup.setAnchorLocation(AnchorLocation.WINDOW_TOP_LEFT);
        popup.show(textfield, bounds.getMinX(), bounds.getMaxY() + 3);
    }

    public ObservableList<String> getPreviewItems(){
        return popupView.getItems();
    }

    public void setPromptText(String text){
        textfield.setPromptText(text);
    }
}
