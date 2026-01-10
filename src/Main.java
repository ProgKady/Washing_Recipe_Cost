

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

public class Main extends Application {
   public void start(Stage stage) throws Exception {
      Parent root = (Parent)FXMLLoader.load(this.getClass().getResource("Cost.fxml"));
      Scene scene = new Scene(root);
      stage.setTitle("Coaster By Kadysoft Ltd..");
      stage.centerOnScreen();
      stage.setResizable(true);
      stage.setMaximized(true);
      stage.centerOnScreen();
      stage.setScene(scene);
      stage.show();
   }

   public static void main(String[] args) {
      launch(args);
   }
}
