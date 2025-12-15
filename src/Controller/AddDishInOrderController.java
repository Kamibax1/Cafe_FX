package Controller;

import Model.Dish;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;

public class AddDishInOrderController {
    private final ObservableList<Dish> orderObservableList;
    private final MainController mainController;
    public AddDishInOrderController(MainController mainController){
        this.orderObservableList = FXCollections.observableArrayList();
        this.mainController = mainController;
    }
    public ObservableList<Dish> getOrderObservableList(){
        return orderObservableList;
    }
    public void addDishInList(String temp, Alert alert){
        if(temp == null){
            alert.setContentText("Ошибка! Выберите блюдо");
            alert.showAndWait();
        }
        else{
            for(Dish dish : mainController.getMenuObsList()){
                if(dish.getName().equals(temp)){
                    orderObservableList.add(dish);
                }
            }
        }
    }
    public void removeDishInList(Dish dish){
        orderObservableList.remove(dish);
    }
    public void categoryDishComboBoxListener(String newValue, VBox vBoxComboBoxes, ComboBox<String> dishesComboBox){
        ObservableList<String> dishesList = FXCollections.observableArrayList();
        if (newValue != null) {
            mainController.getMenuObsList().forEach(dish -> {
                if (dish.getCategory().equals(newValue)) {
                    dishesList.add(dish.getName());
                }
            });
            if (!vBoxComboBoxes.getChildren().contains(dishesComboBox)) {
                vBoxComboBoxes.getChildren().add(dishesComboBox);
            }
        }
        else {
            vBoxComboBoxes.getChildren().remove(dishesComboBox);
        }

        dishesComboBox.setItems(dishesList);
        dishesComboBox.setValue(null);
    }
}
