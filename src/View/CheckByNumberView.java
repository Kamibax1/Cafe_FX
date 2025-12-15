package View;

import Controller.CheckByNumberController;
import Controller.CheckController;
import Model.Dish;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class CheckByNumberView {
    private final CheckController checkController;
    private final CheckByNumberController checkByNumberController;
    private final int keyInMap;
    public CheckByNumberView(CheckController checkController, CheckByNumberController checkByNumberController, int keyInMap){
        this.checkController = checkController;
        this.checkByNumberController = checkByNumberController;
        this.keyInMap = keyInMap;
    }
    public Pane getShow(){
        Label cafeName = new Label("Coffeeman");
        cafeName.setFont(Font.font("System", FontWeight.BOLD, 24));
        cafeName.setTextFill(Color.web("#8B4513"));
        cafeName.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 2, 0.5, 1, 1);");

        TableView<Dish> table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setStyle("-fx-background-color: white; -fx-border-radius: 8; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 6, 0, 0, 2);");

        TableColumn<Dish, String> nameColumn = new TableColumn<>("НАИМЕНОВАНИЕ");
        nameColumn.setPrefWidth(250);
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TableColumn<Dish, String> priceColumn = new TableColumn<>("ЦЕНА");
        priceColumn.setPrefWidth(100);
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceColumn.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        table.getColumns().addAll(nameColumn, priceColumn);
        ObservableList<Dish> tempObsList = FXCollections.observableArrayList();
        tempObsList.addAll(checkController.getChecksMap().get(keyInMap));
        table.setItems(tempObsList);

        VBox totalsSection = new VBox(10);
        totalsSection.setAlignment(Pos.CENTER_RIGHT);
        totalsSection.setPadding(new Insets(10, 50, 10, 10));
        Separator separator = new Separator();
        separator.setPrefWidth(250);
        HBox totalRow = new HBox(20);
        totalRow.setAlignment(Pos.CENTER_RIGHT);
        Label totalLabel = new Label();
        Label totalText = new Label("ИТОГО К ОПЛАТЕ:");
        totalText.setFont(Font.font("System", FontWeight.BOLD, 16));
        totalLabel.setFont(Font.font("System", FontWeight.BOLD, 18));
        totalLabel.setTextFill(Color.web("#dc3545"));
        totalLabel.setText(checkByNumberController.calculateSum(tempObsList));
        totalRow.getChildren().addAll(totalText, totalLabel);
        totalsSection.getChildren().addAll(separator, totalRow);

        VBox layout = new VBox(10);
        layout.setSpacing(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle("-fx-background-color: #f8f9fa; -fx-border-color: #dee2e6; -fx-border-width: 1;");
        layout.getChildren().addAll(cafeName, table, totalsSection);
        return layout;
    }
}
