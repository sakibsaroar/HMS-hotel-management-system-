/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tempcon.hms2;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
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
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author User
 */
public class Guest implements Initializable {

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        
        Payment a = new Payment();
        
        a.setr("102");
        a.setrt("AC");
        
    }

    @FXML
    public TextField rtype;

    @FXML
    private TextField nation;

    @FXML
    private TextField chakout;

    @FXML
    private TextField dob;

    @FXML
    private TextField name;

    @FXML
    private TextField mobile;

    @FXML
    public TextField room;

    @FXML
    private TextField chekdat;

    @FXML
    void chkin(ActionEvent event) throws IOException {

        String x, x1, x2, x4, x5, x6, x7, x8, x9;
        x = "Check in date :" + chekdat.getText();
        x1 = "room no:" + room.getText();
        x2 = "phone:" + mobile.getText();

        x4 = "name :" + name.getText();
        x5 = "date of birth:" + dob.getText();
        x6 = "check out date:" + chakout.getText();
        x7 = "Nationality:" + nation.getText();
        x8 = "Room type :" + rtype.getText();

        x9 = "Status: paid";

        try {

            File file = new File("src/main/resources/" + chekdat.getText() + ".txt");

            int increase = 1;

            while (file.exists()) {

                increase++;
                file = new File("src/main/resources/" + chekdat.getText() + increase + ".txt");
            }
            if (!file.exists()) {

                String content = file.toString();

                file.createNewFile();

                FileWriter fw = new FileWriter(file.getAbsoluteFile());
                try (BufferedWriter bw = new BufferedWriter(fw)) {
                    bw.write(content);
                    bw.write('\n');
                    bw.write(x);
                    bw.write('\n');
                    bw.write(x1);
                    bw.write('\n');
                    bw.write(x2);
                    bw.write('\n');
                    bw.write(x4);
                    bw.write('\n');
                    bw.write(x5);
                    bw.write('\n');
                    bw.write(x6);
                    bw.write('\n');
                    bw.write(x7);
                    bw.write('\n');
                    bw.write(x8);
                    bw.write('\n');
                    bw.write(x9);
                    bw.write('\n');
                } catch (IOException e) {
                    System.out.println("error");
                }

            }

        } catch (IOException e) {
            System.out.println("error");
        }

        ((Node) (event.getSource())).getScene().getWindow().hide();
        Parent root = FXMLLoader.load(getClass().getResource("/fxml/Payment.fxml"));

        Scene scene = new Scene(root);
        scene.getStylesheets().add("/styles/Styles.css");
        Stage stage = new Stage();
        stage.setTitle("Payment");

        stage.setScene(scene);
        stage.show();
    }

    @FXML
    void cancel(ActionEvent event) throws IOException {
        ((Node) (event.getSource())).getScene().getWindow().hide();

    }
    
}
