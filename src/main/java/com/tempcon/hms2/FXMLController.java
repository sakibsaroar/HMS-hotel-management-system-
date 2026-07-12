package com.tempcon.hms2;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
public class FXMLController implements Initializable {
    
    @FXML
    private Button button;

    @FXML
    private PasswordField password;

    @FXML
    private Label label;

    @FXML
    private Label label1;

    @FXML
    private TextField username;
    
  
    
    @FXML
    private void handleButtonAction(ActionEvent event) throws IOException {
        
        
        
        
         String a = username.getText().trim();
        String b = password.getText().trim();
        if (a.equals("") && b.equals("")) {
        
        ((Node) (event.getSource())).getScene().getWindow().hide();
       Parent root = FXMLLoader.load(getClass().getResource("/fxml/Menu.fxml"));
        
        Scene scene = new Scene(root);
     
        Stage stage = new Stage();
        stage.setTitle("JavaFX and Maven");
        
        stage.setScene(scene);
        stage.show();}
        
        else{label.setText("Invalid user");}
    }
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
}
