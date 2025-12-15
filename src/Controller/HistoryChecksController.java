package Controller;

import View.CheckByNumberView;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HistoryChecksController {
    private final CheckController checkController;
    private final CheckByNumberController checkByNumberController;

    public HistoryChecksController(CheckController checkController, CheckByNumberController checkByNumberController){
        this.checkController = checkController;
        this.checkByNumberController = checkByNumberController;
    }

    public void showCheckView(int clickCount, int keyInMap){
        if(clickCount == 2){
            Stage showCheckStage = new Stage();
            CheckByNumberView checkByNumberView = new CheckByNumberView(checkController, checkByNumberController, keyInMap);
            Scene showCheckScene = new Scene(checkByNumberView.getShow(), 350, 400);
            showCheckStage.setScene(showCheckScene);
            showCheckStage.show();
        }
    }
}
