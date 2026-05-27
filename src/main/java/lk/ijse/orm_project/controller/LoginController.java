package lk.ijse.orm_project.controller;

import lk.ijse.orm_project.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lk.ijse.orm_project.bo.BOFactory;
import lk.ijse.orm_project.bo.custom.UserBO;
import lk.ijse.orm_project.bo.impl.UserBOImpl;
import lk.ijse.orm_project.dto.UserDTO;
import lk.ijse.orm_project.exception.DuplicateEntryException;
import lk.ijse.orm_project.exception.InvalidCredentialsException;
import lk.ijse.orm_project.exception.MissingFieldException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    UserBO userBO = (UserBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.USER);

    @FXML
    private void loginOnHand(ActionEvent event) throws Exception {
        String uname = usernameField.getText().trim();
        String pass = passwordField.getText().trim();

        System.out.println(uname + " - " + pass);
        if (uname.isEmpty() || pass.isEmpty()) {
            new Alert(Alert.AlertType.INFORMATION, "Please enter username and password").show();
        }
        else {

            try{
                UserDTO user = userBO.validateLogin(uname, pass);

                if (user != null) {
                    new Alert(Alert.AlertType.INFORMATION, "Login Successful").show();

                    App.setRootWithUser("Layout1",user);
                }else{
                    new Alert(Alert.AlertType.ERROR, "Invalid username or password").show();
                }

            }catch (InvalidCredentialsException e) {

                new Alert(Alert.AlertType.ERROR,
                        e.getMessage())
                        .show();

            }catch (MissingFieldException e) {

                new Alert(Alert.AlertType.WARNING,
                        e.getMessage())
                        .show();

            }catch(Exception e){
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
            }
        }



    }

}
