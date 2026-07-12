/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.tempcon.hms2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 *
 * @author User
 */
public class Guestlist {

    @FXML
    private TextArea area;

    @FXML
    private void guest(ActionEvent event) {
        String guest = "";
        Scanner file = null;
        try {
            file = new Scanner(new File("src/main/resources/13.4.6.txt"));
        } catch (FileNotFoundException ex) {
            System.out.println("error");
        }
        while (file.hasNextLine()) {

            guest = guest + file.nextLine()+"\n" ;

            area.setText(guest);
            
      
               

        }
    }
 

    @FXML
    void back(ActionEvent event) throws IOException {
         ((Node) (event.getSource())).getScene().getWindow().hide();
     
    }

   
}
