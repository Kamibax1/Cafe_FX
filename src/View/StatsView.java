package View;

import Controller.CheckController;
import Controller.StatsController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.scene.control.*;

public class StatsView {
    private final StatsController statsController;
    public StatsView(StatsController statsController){
        this.statsController = statsController;
    }
    public Pane getShow(){
        VBox statisticsTabContent = new VBox(15);
        statisticsTabContent.setPadding(new Insets(15));
        statisticsTabContent.setAlignment(Pos.TOP_CENTER);

        Label statisticsLabel = new Label("Статистика");
        statisticsLabel.getStyleClass().add("cafe-info-label");

        Label averageCheckLabel = new Label("Средний чек:");
        Label averageCheckValue = new Label("0 руб.");
        Label totalOrdersLabel = new Label("Всего заказов:");
        Label totalOrdersValue = new Label("0");
        Label popularDishLabel = new Label("Самые популярные блюда:");
        Label popularDishValue = new Label("Нет заказов");

        GridPane metricsGrid = new GridPane();
        metricsGrid.setHgap(20);
        metricsGrid.setVgap(10);
        metricsGrid.setPadding(new Insets(10));
        metricsGrid.add(averageCheckLabel, 0, 0);
        metricsGrid.add(averageCheckValue, 1, 0);
        metricsGrid.add(totalOrdersLabel, 0, 1);
        metricsGrid.add(totalOrdersValue, 1, 1);
        metricsGrid.add(popularDishLabel, 0, 2);
        metricsGrid.add(popularDishValue, 1, 2);

        HBox statsButtons = new HBox(10);
        statsButtons.setAlignment(Pos.CENTER);
        Button refreshStatsButton = CheckController.createStyledButton("Обновить", "#17a2b8");
        Button generateReportButton = CheckController.createStyledButton("Отчет", "#28a745");
        statsButtons.getChildren().addAll(refreshStatsButton, generateReportButton);
        statisticsTabContent.getChildren().addAll(statisticsLabel, metricsGrid, statsButtons);

        refreshStatsButton.setOnAction((e) -> {
            averageCheckValue.setText(statsController.calculateAverage());
            totalOrdersValue.setText(statsController.valueOrders());
            popularDishValue.setText(statsController.findMostFrequentDish());
        });
        generateReportButton.setOnAction((e) -> {
            statsController.reportWriteInFile(averageCheckLabel.getText() + "\t" + averageCheckValue.getText(),
                    totalOrdersLabel.getText() + "\t" + totalOrdersValue.getText(),
                    popularDishLabel.getText() + "\t" + popularDishValue.getText());
        });
        return statisticsTabContent;
    }
}
