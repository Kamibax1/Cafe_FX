package View;

import Controller.AddDishInOrderController;
import Controller.CheckController;
import Model.Dish;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import Controller.MainController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.control.*;

public class AddDishInOrderView {
    private final MainController mainController;
    private final AddDishInOrderController addDishInOrderController;
    public AddDishInOrderView(MainController mainController, AddDishInOrderController addDishInOrderController){
        this.mainController = mainController;
        this.addDishInOrderController = addDishInOrderController;
    }
    public Pane getShow() {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        Label addDishInOrderLabel = new Label("Добавьте блюдо в заказ");

        ListView<Dish> orderListView = new ListView<>(addDishInOrderController.getOrderObservableList());
        orderListView.getStyleClass().add("checks");
        ObservableList<String> categoryDishList = FXCollections.observableArrayList("Горячее", "Гарниры", "Кофе");
        ComboBox<String> categoryDishComboBox = new ComboBox<>(categoryDishList);
        ComboBox<String> dishesComboBox = new ComboBox<>();
        Button addDishInListView = CheckController.createStyledButton("Добавить","#28a745");
        Button removeDishInListView = CheckController.createStyledButton("Удалить","#17a2b8");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox vBoxAddDishInOrderLabel = new VBox(addDishInOrderLabel);
        vBoxAddDishInOrderLabel.setAlignment(Pos.CENTER);
        VBox vBoxButtons = new VBox(10, addDishInListView, removeDishInListView);
        vBoxButtons.setAlignment(Pos.CENTER);
        VBox vBoxComboBoxes = new VBox(10, categoryDishComboBox);
        HBox hBoxComboBoxesAndButtons = new HBox(10);
        hBoxComboBoxesAndButtons.getChildren().addAll(vBoxComboBoxes, spacer, vBoxButtons);
        VBox layout = new VBox(10, orderListView, hBoxComboBoxesAndButtons);
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(vBoxAddDishInOrderLabel);
        borderPane.setCenter(layout);
        borderPane.setPadding(new Insets(10));

        addDishInListView.setOnAction((e)-> {
            addDishInOrderController.addDishInList(dishesComboBox.getValue(), alert);
        });
        removeDishInListView.setOnAction((e)-> {
            addDishInOrderController.removeDishInList(orderListView.getSelectionModel().getSelectedItem());
        });

        categoryDishComboBox.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            addDishInOrderController.categoryDishComboBoxListener(newValue, vBoxComboBoxes, dishesComboBox);
        });
        return borderPane;
    }
}
