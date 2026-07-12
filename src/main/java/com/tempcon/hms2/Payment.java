/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tempcon.hms2;

import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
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
import javafx.scene.control.TextField;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author User
 */
public class Payment implements Initializable {

    @FXML
    private Button buttoncalc;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        Guest a = new Guest();
        
        
    }


    @FXML
    private TextField cost;

    @FXML
    private TextField paid;

    @FXML
    private TextField exchange;
    
    @FXML
    public Label getroom;

    @FXML
    private Label getroomtype;
    @FXML
    void setrt(String text){
    getroomtype.setText(text);
    }
     @FXML
    void setr(String text){
    getroom.setText(text);
    }

    @FXML
    void savedata(ActionEvent event) throws Throwable {

        ((Node) (event.getSource())).getScene().getWindow().hide();
        
       

    }

    @FXML
    void exchcalc(ActionEvent event) {

        double x = Double.parseDouble(paid.getText());
        double y = Double.parseDouble(cost.getText());
        double ex = x - y;
        exchange.setText(String.valueOf(ex));
        
        if(event.getSource() == buttoncalc) {
            
            TextField a = new  TextField();
            a.setText("Sheiram cream ");
            a.setId("invoked text  field");
        } 
        }
        
    }


