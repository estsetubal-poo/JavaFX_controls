package ips.poo;
import ips.poo.view.MainWindow;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;



/**
 * JavaFX App
 */
public class App extends Application {
  private static final int SPACING=10;
    @Override
    public void start(Stage primaryStage) {

               
                MainWindow mainWindow=  new MainWindow(SPACING);

                // Scene
                Scene scene = new Scene(mainWindow, 700, 300);

                // Stage
                primaryStage.setTitle("JavaFX Controls Example");
                primaryStage.setScene(scene);
                primaryStage.show();
            }




    public static void main(String[] args) {

        launch();
    }

}
