package Controller;

import Model.Dish;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MainController {
    private ObservableList<Dish> menuObsList = FXCollections.observableArrayList();
    public ObservableList<Dish> getMenuObsList(){
        return menuObsList;
    }
}
