package View;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.control.*;
import Controller.*;
public class HistoryChecksView {
    private final HistoryChecksController historyChecksController;
    private final CheckController checkController;
    public HistoryChecksView(HistoryChecksController historyChecksController, CheckController checkController){
        this.historyChecksController = historyChecksController;
        this.checkController = checkController;
    }
    public Pane getShow(){
        Label label = new Label("Чеки");
        label.getStyleClass().add("cafe-info-label");
        ListView<Integer> numberChecksListView = new ListView<>(checkController.getNumberChecksObsList());
        numberChecksListView.getStyleClass().add("checks");
        numberChecksListView.setOnMouseClicked((e) -> historyChecksController.showCheckView(e.getClickCount(), numberChecksListView.getSelectionModel().getSelectedIndex() + 1));
        VBox layout = new VBox(label, numberChecksListView);
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setPadding(new Insets(10));
        return layout;
    }
}
