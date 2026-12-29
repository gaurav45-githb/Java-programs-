import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class InputDemo extends Application {
    @Override
    public void start(Stage stage) {
        Label l1 = new Label("Enter your name:");
        TextField tf = new TextField();
        Button b = new Button("Display");
        Label result = new Label();

        b.setOnAction(e -> {
            result.setText("Hello, " + tf.getText());
        });

        VBox root = new VBox(10, l1, tf, b, result);

        Scene scene = new Scene(root, 300, 200);
        stage.setTitle("Input Demo");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}