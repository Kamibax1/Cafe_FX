package Controller;

import Model.Dish;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CheckController {
    private final ObservableList<Dish> checkList;
    private final Map<Integer, List<Dish>> checksMap;
    private final ObservableList<Integer> numberChecksObsList;
    private static int numberCheck;
    public CheckController(ObservableList<Dish> items) {
        this.checkList = items;
        checksMap = new HashMap<>();
        numberChecksObsList = FXCollections.observableArrayList();
        numberCheck = 0;
    }
    public int getNumberCheck(){
        return numberCheck;
    }
    public ObservableList<Dish> getCheckList() {
        return checkList;
    }
    public Map<Integer, List<Dish>> getChecksMap(){
        return checksMap;
    }
    public ObservableList<Integer> getNumberChecksObsList(){
        return numberChecksObsList;
    }
    public static Button createStyledButton(String text, String color) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15; -fx-background-radius: 5; -fx-cursor: hand;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: derive(" + color + ", -20%); -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15; -fx-background-radius: 5; -fx-cursor: hand;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15; -fx-background-radius: 5; -fx-cursor: hand;"));
        return button;
    }
    public String calculateSum(){
        double sumResult = 0.0;
        for(Dish dish : checkList){
            sumResult += dish.getPrice();
        }
        return sumResult + "₽";
    }

    public void printButton() {
        System.out.println("Печать чека");
    }

    public void paymentButton() {
        numberCheck++;
        List<Dish> tempList = new ArrayList<>(checkList);
        checksMap.put(numberCheck, tempList);
        numberChecksObsList.clear();
        numberChecksObsList.addAll(checksMap.keySet());
        checkList.clear();
    }
}
