import Model.Dish;
import Controller.*;
import View.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import java.nio.file.*;
import java.io.IOException;
import java.util.Objects;
import java.util.stream.Collectors;

public class Main extends Application {
    MainController mainController = new MainController();
    String fileName = "Menu.txt";
    @Override
    public void init() throws Exception {
        try {
            Files.readAllLines(Paths.get(fileName)).forEach(line -> {
                String[] parts = line.split(",");
                if (parts.length == 4)
                    mainController.getMenuObsList().add(new Dish(parts[0], Integer.parseInt(parts[1]), parts[2], parts[3]));
            });
        } catch (IOException e) {
            System.out.println("Файл не найден, начинаем с пустого списка");
        }
    }

    @Override
    public void start(Stage stage) throws Exception {
        AddDishInOrderController addDishInOrderController = new AddDishInOrderController(mainController);
        AddDishInOrderView addDishInOrderView = new AddDishInOrderView(mainController, addDishInOrderController);
        CheckController checkController = new CheckController(addDishInOrderController.getOrderObservableList());
        StatsController statsController = new StatsController(checkController);
        CheckView checkView = new CheckView(checkController);
        CheckByNumberController checkByNumberController = new CheckByNumberController();
        HistoryChecksController historyChecksController = new HistoryChecksController(checkController, checkByNumberController);
        HistoryChecksView historyChecksView = new HistoryChecksView(historyChecksController, checkController);
        MainView mainView = new MainView(mainController, addDishInOrderView, checkView, checkController);
        Tab mainTab = new Tab("Меню", mainView.getView());
        mainTab.setClosable(false);
        StatsView statsView = new StatsView(statsController);
        Tab statsTab = new Tab("Статистика", statsView.getShow());
        statsTab.setClosable(false);
        Tab historyChecksTab = new Tab("История чеков", historyChecksView.getShow());
        historyChecksTab.setClosable(false);
        TabPane tabPane = new TabPane(mainTab, statsTab, historyChecksTab);

        Scene scene = new Scene(tabPane, 550,400);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("style.css")).toExternalForm());
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop() throws Exception {
        try {
            Files.write(Paths.get(fileName),
                    mainController.getMenuObsList().stream()
                            .map(t->t.getName() + "," + t.getPrice() + "," + t.getCategory() + "," + t.getPathFile())
                            .collect(Collectors.toList()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
