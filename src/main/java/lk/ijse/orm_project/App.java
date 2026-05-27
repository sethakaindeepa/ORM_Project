package lk.ijse.orm_project;

import lk.ijse.orm_project.config.FactoryConfiguration;
import lk.ijse.orm_project.controller.LayoutController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lk.ijse.orm_project.dto.UserDTO;


import java.util.Objects;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws Exception {

        scene = new Scene(loadFXML("login1"));

        stage.setScene(scene);
        stage.setTitle("Serenity Mental Health");
        stage.show();
    }

    public static void setRoot(String fxml) throws Exception {
        scene.setRoot(loadFXML(fxml));
    }

    public static void setRootWithUser(String fxml,
                                       UserDTO user) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                Objects.requireNonNull(
                        App.class.getResource(
                                "/view/" + fxml + ".fxml"
                        )
                )
        );

        Parent root = loader.load();

        Object controller = loader.getController();

        if (controller instanceof LayoutController) {
            ((LayoutController) controller)
                    .setLoggedUser(user);
        }

        scene.setRoot(root);
    }

    public static Parent loadFXML(String fxml)
            throws Exception {

        return FXMLLoader.load(
                Objects.requireNonNull(
                        App.class.getResource(
                                "/view/" + fxml + ".fxml"
                        )
                )
        );
    }



    public static void main(String[] args) {

        FactoryConfiguration.getInstance().getSession();



        System.out.println("Hibernate Started");





        launch(args);
    }
}