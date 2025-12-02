/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextField;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

/**
 * FXML Controller class
 *
 * @author ahmed.elkady
 */
public class SaveToDBController implements Initializable {

    
    
    @FXML
    private JFXTextField date;

    @FXML
    private JFXTextField washname;

    @FXML
    private JFXTextField washingtype;

    @FXML
    private JFXTextField minutes;

    @FXML
    private JFXTextField hours;

    @FXML
    private JFXTextField waterinm3;

    @FXML
    private JFXTextField waterprice;

    @FXML
    private JFXTextField chemicalstotalprice;

    @FXML
    private JFXTextField pceno;

    @FXML
    private JFXTextField onegarmentprice;

    @FXML
    private JFXButton save;

    @FXML
    void saveaction(ActionEvent event) {

    }
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
            Date currentDate = GregorianCalendar.getInstance().getTime();
            DateFormat df = DateFormat.getDateInstance();
            String dateString = df.format(currentDate);
            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String timeString = sdf.format(d);
            String value0 = timeString;
            date.setText(value0);
            
            
        
        
        
        
    }    
    
}
