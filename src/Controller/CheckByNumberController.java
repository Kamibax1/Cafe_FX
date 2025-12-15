package Controller;

import Model.Dish;
import javafx.collections.ObservableList;

public class CheckByNumberController {
    public String calculateSum(ObservableList<Dish> checkList){
        double sumResult = 0.0;
        for(Dish dish : checkList){
            sumResult += dish.getPrice();
        }
        return sumResult + "₽";
    }
}
