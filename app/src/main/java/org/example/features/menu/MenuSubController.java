package org.example.features.menu;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.example.router.SceneRouter;

public class MenuSubController {
  @FXML private Button itemButton1;
  @FXML private Button itemButton2;
  @FXML private Button itemButton3;

  @FXML
  public void goToSubCategoryPage(ActionEvent actionEvent) {
    System.out.println("SubCategory Button clicked");
    SceneRouter.goToSubCategoryPage();
  }
}
