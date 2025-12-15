package View;

import Controller.CheckController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import Controller.MainController;
import Model.Dish;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Objects;

public class MainView {
    private final MainController mainController;
    private final AddDishInOrderView addDishInOrderView;
    private final CheckController checkController;
    private final CheckView checkView;
    public MainView(MainController mainController, AddDishInOrderView addDishInOrderView, CheckView checkView, CheckController checkController){
        this.mainController = mainController;
        this.addDishInOrderView = addDishInOrderView;
        this.checkView = checkView;
        this.checkController = checkController;
    }
    public Pane getView(){
        Label cafeInfoLabel = new Label("Coffeeman");
        cafeInfoLabel.getStyleClass().add("cafe-info-label");
        TableView<Dish> menuTableView = new TableView<>();
        menuTableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        Image image = new Image("/Image/CafeLogo.png");
        ImageView imageView = new ImageView(image);
        TableColumn<Dish, String> nameDishCol = new TableColumn<>("Название");
        nameDishCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameDishCol.setPrefWidth(200);
        TableColumn<Dish, Integer> priceDishCol = new TableColumn<>("Цена");
        priceDishCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceDishCol.setPrefWidth(50);
        menuTableView.getColumns().addAll(nameDishCol, priceDishCol);
        menuTableView.setItems(mainController.getMenuObsList());
        menuTableView.setMaxHeight(267);

        Button addDishButton = CheckController.createStyledButton("Добавить блюда", "#28a745");
        Button showCheckButton = CheckController.createStyledButton("Показать чек", "#17a2b8");

        VBox vBoxCafeInfoLabel = new VBox(cafeInfoLabel);
        vBoxCafeInfoLabel.setPadding(new Insets(0, 0, 10, 0));
        vBoxCafeInfoLabel.setAlignment(Pos.CENTER);
        HBox hBoxButtons = new HBox(10);
        hBoxButtons.getChildren().addAll(addDishButton, showCheckButton);
        hBoxButtons.setAlignment(Pos.CENTER);
        VBox vBoxImage = new VBox(imageView);
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(vBoxCafeInfoLabel);
        borderPane.setLeft(menuTableView);
        borderPane.setRight(vBoxImage);
        borderPane.setBottom(hBoxButtons);
        borderPane.setPadding(new Insets(10));

        menuTableView.setOnMouseClicked((e) -> {
            try {
                imageView.setImage(new Image(menuTableView.getSelectionModel().getSelectedItem().getPathFile()));
            } catch (NullPointerException ex) {
                System.out.println("Сортировка");
            }
        });
        addDishButton.setOnAction((e)->{
            Stage addDishStage = new Stage();
            Scene addDishScene = new Scene(addDishInOrderView.getShow(), 310,400);
            addDishScene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm());
            addDishStage.initModality(Modality.APPLICATION_MODAL);
            addDishStage.setScene(addDishScene);
            addDishStage.showAndWait();

        });
        showCheckButton.setOnAction((e)->{
            Stage showCheckStage = new Stage();
            Scene showCheckScene = new Scene(checkView.getShow(), 350, 500);
            showCheckStage.setScene(showCheckScene);
            showCheckStage.show();
        });
        return borderPane;
    }
}
