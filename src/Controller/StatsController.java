package Controller;

import Model.Dish;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

public class StatsController {
    private final CheckController checkController;
    public StatsController(CheckController checkController){
        this.checkController = checkController;
    }
    public String calculateAverage(){
        double result =  checkController.getChecksMap().values().stream()
                .mapToDouble(order -> order.stream()
                        .mapToDouble(Dish::getPrice)
                        .sum())
                .average()
                .orElse(0);
        if(result == 0){
            return "0 руб.";
        }
        else {
            return String.format("%.2f", result);
        }
    }
    public String valueOrders(){
        return Integer.toString(checkController.getNumberCheck());
    }
    public String findMostFrequentDish(){
        return checkController.getChecksMap().values().stream()
                .flatMap(Collection::stream)
                .collect(Collectors.groupingBy(Dish::getName, Collectors.counting()))
                .entrySet().stream()
                .collect(Collectors.groupingBy(Map.Entry::getValue, Collectors.mapping(Map.Entry::getKey, Collectors.joining("\n"))))
                .entrySet().stream()
                .max(Map.Entry.comparingByKey())
                .map(e -> e.getValue() + " (" + e.getKey() + " раз)")
                .orElse("Нет заказов");
    }
    public void reportWriteInFile(String averageCheck, String orderValues, String popularDish){
        String fileName = "report.txt";
        ObservableList<String> tempObsList = FXCollections.observableArrayList(averageCheck, orderValues, popularDish);
        try {
            Files.write(Paths.get(fileName), tempObsList);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
