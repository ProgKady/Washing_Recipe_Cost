
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextArea;
import com.jfoenix.controls.JFXTextField;
import java.awt.Desktop;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Menu;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TablePosition;
import javafx.scene.control.TableView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.util.Callback;
import javax.swing.JOptionPane;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.controlsfx.control.Notifications;
import org.controlsfx.control.table.TableFilter;

/**
 * FXML Controller class
 *
 * @author ahmed.elkady
 */
public class DisplayDataController implements Initializable {

    
    @FXML
    private Menu getalldata;

    @FXML
    private TableView<String> table;
    
    @FXML
    private JFXTextField filter,columnname,columnnymber;
    
    
    
    @FXML
    private JFXButton update,delete;
    
    
    Connection conn=null;
    ResultSet rs=null;
    PreparedStatement pst=null;
    
    
    
    
    
    
    
    @FXML
    void pdfaction(ActionEvent event) throws IOException {
        
             ////////////////////////////Start Report//////////////////////////////
        
    Date currentDate = GregorianCalendar.getInstance().getTime();
    DateFormat df = DateFormat.getDateInstance();
    String dateString = df.format(currentDate);
    Date d = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    String timeString = sdf.format(d);
    String value0 = timeString;
    String value00 = value0.replace("/", "_");
    String repname = "Cost_Report_Of_" + value00;
    String reppath = System.getProperty("user.home") + "\\Desktop";
    FileChooser dialog = new FileChooser();
    dialog.setInitialDirectory(new File(reppath));
    dialog.setInitialFileName(repname);
    dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", new String[] { "*.pdf" }));
    File dialogResult = dialog.showSaveDialog(null);
    String filePath = dialogResult.getAbsolutePath().toString();
    try {
      DateFormat dff = new SimpleDateFormat("dd/MM/yyyy");
      Date dd = new Date();
      String todate = dff.format(dd);
      Calendar cal = Calendar.getInstance();
      cal.add(5, -2);
      Date d1 = cal.getTime();
      String fromdate = dff.format(d1);
      com.itextpdf.text.Document myDocument = new com.itextpdf.text.Document();
      PdfWriter myWriter = PdfWriter.getInstance(myDocument, new FileOutputStream(filePath));
      PdfPTable table = new PdfPTable(10);
      table.size();
      //table.setHorizontalAlignment(1);
      myDocument.open();
      float[] columnWidths = { 8.0F, 8.0F,8.0F,8.0F,8.0F,8.0F,8.0F,8.0F,8.0F,8.0F };
      table.setWidths(columnWidths);
      table.setWidthPercentage(100.0F);
      Image image = Image.getInstance(Files_Dirs.index_dir_X + "\\tandc.png");
      myDocument.add((com.itextpdf.text.Element)image);
      //Input Notes.
      JFXTextField grr = new JFXTextField();
      grr.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
      grr.setLabelFloat(true);
      grr.setPromptText("Click To Add Recipe Name .... ");
      grr.setMinSize(500.0D, 250.0D);
      Alert aloo = new Alert(Alert.AlertType.INFORMATION);
      aloo.setTitle("Add Recipe Name!");
      aloo.setGraphic((Node)grr);
      aloo.setResizable(false);
      aloo.showAndWait();
      
      /////////////////////////////////////////////////////////
      
      
      
      /////////////////////////////////////////////////////////
      
      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------"));
      myDocument.add((com.itextpdf.text.Element)new Paragraph("All Cost Report.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------------------------------------------------------------------"));
      //table.addCell(new PdfPCell((Phrase)new Paragraph("ID", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("Date", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("Washing Name", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("Washing Type", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("Minutes", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("Hours", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("Water In M3", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("Water Price", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("Chemicals Price", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("PCS", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      table.addCell(new PdfPCell((Phrase)new Paragraph("One Garment Price", FontFactory.getFont("Times-Roman", 6.0F, 1))));
      
      String sql = "select * from RecipeData";
      this.pst = this.conn.prepareStatement(sql);
      this.rs = this.pst.executeQuery();
      
      while (rs.next()) {
          
        //table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(0), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        //table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(1), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(2), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(3), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(4), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(5), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(6), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(7), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(8), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(9), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(10), FontFactory.getFont("Times-Roman", 6.0F, 0))));
        table.addCell(new PdfPCell((Phrase)new Paragraph(rs.getString(11), FontFactory.getFont("Times-Roman", 6.0F, 0))));
       
      
      } 
      myDocument.add((com.itextpdf.text.Element)table);
      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------"));
      JFXTextArea gr = new JFXTextArea();
      gr.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
      gr.setLabelFloat(true);
      gr.setPromptText("Click To Add Some Notes .... ");
      gr.setMinSize(500.0D, 250.0D);
      Alert alo = new Alert(Alert.AlertType.INFORMATION);
      alo.setTitle("Add Notes?");
      alo.setGraphic((Node)gr);
      alo.setResizable(false);
      alo.showAndWait();
      myDocument.add((com.itextpdf.text.Element)new Paragraph(gr.getText(), FontFactory.getFont("Courier-Bold", 10.0F, 1)));
      myDocument.setPageSize(PageSize.A4.rotate());
      myDocument.close();
      Alert alooo = new Alert(Alert.AlertType.CONFIRMATION);
      alooo.setTitle("Info");
      alooo.setHeaderText("Info!");
      alooo.setContentText("Report was generated successfully");
      alooo.setResizable(true);
      alooo.showAndWait();
    } catch (Exception e) {
      JOptionPane.showMessageDialog(null, e);
    } finally {
      try {
       
      } catch (Exception e) {
        JOptionPane.showMessageDialog(null, e);
      } 
    } 
    Desktop de = Desktop.getDesktop();
    de.open(new File(reppath + "\\" + repname + ".pdf"));
    ////
        
        ////////////////////////////End Report////////////////////////////////

        
        
    }
    
    
    
    
    
    
    @FXML
    void excelaction(ActionEvent event) throws FileNotFoundException, IOException {
        
           /////////////////////////////////////////////////////////////////////////
        
        Workbook workbook = new HSSFWorkbook();
        Sheet spreadsheet = workbook.createSheet("Kadysoft");

        Row row = spreadsheet.createRow(0);

        for (int j = 0; j < table.getColumns().size(); j++) {
            row.createCell(j).setCellValue(table.getColumns().get(j).getText());
        }

        for (int i = 0; i < table.getItems().size(); i++) {
            row = spreadsheet.createRow(i + 1);
            for (int j = 0; j < table.getColumns().size(); j++) {
                if(table.getColumns().get(j).getCellData(i) != null) { 
                    row.createCell(j).setCellValue(table.getColumns().get(j).getCellData(i).toString()); 
                }
                else {
                    row.createCell(j).setCellValue("");
                }
                
            }
           
        }
        
     
        FileChooser dialog = new FileChooser();
        dialog.setInitialDirectory(new File(System.getProperty("user.home")+"\\Desktop"));
        dialog.setInitialFileName("Kadysoft");
        dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("Excel Files", new String[] { "*.xls" }));
        File dialogResult = dialog.showSaveDialog(null);
        String filePath = dialogResult.getAbsolutePath().toString();
        FileOutputStream fileOut = new FileOutputStream(filePath);
        workbook.write(fileOut);
        fileOut.close();
        Desktop desk=Desktop.getDesktop();
        desk.open(new File (filePath));
        
        /////////////////////////////////////////////////////////////////////////
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    @FXML
    void getalldataaction(ActionEvent event) {

            
        table.getColumns().clear();
        
        ////////////////////////////////////////////////////////////////////
        ObservableList <ObservableList> data;
        data=FXCollections.observableArrayList();
        
        ////////////////////////////////////////////////////////////////////
        
        
         try{
            
            String sql ="select * from RecipeData";
            pst=conn.prepareStatement(sql);  
            rs=pst.executeQuery();
            
        ///////////////////////////////////////////////////////////////
            
        for (int i=0;i<rs.getMetaData().getColumnCount();i++) {
            final int j=i;
            TableColumn col=new TableColumn(rs.getMetaData().getColumnName(i+1));
            col.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<ObservableList,String>,ObservableValue<String>>(){
                
                public ObservableValue<String> call(TableColumn.CellDataFeatures<ObservableList, String> param) {
                     return new SimpleStringProperty(param.getValue().get(j).toString());
                     
                }
                
            });
            table.getColumns().addAll(col);
            
            
        }
        
        //While getting info
        
        while (rs.next()) {
            ObservableList<String> row=FXCollections.observableArrayList();
            for (int i=1;i<=rs.getMetaData().getColumnCount();i++) {
                row.add(rs.getString(i));
            }
            data.add(row);
            
        }
        
        table.setItems((ObservableList)data);
          
       ////////////////////////////////////////////////////////////////
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, e);
        }
        finally {
            
            try{
                
                rs.close();
                pst.close();

            }
            catch(Exception e){
                
            }
         } 
         
        // getauditbtn.setDisable(true);
        
          TableFilter filter = new TableFilter(table);

        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void tableaction(MouseEvent event) { 
      TablePosition pos= (TablePosition) table.getSelectionModel().getSelectedCells().get(0);
      int idd=(int) table.getSelectionModel().getSelectedIndices().get(0);
      int iddd=idd+1;
      String idddd=Integer.toString(iddd);
      String h= pos.getTableColumn().getCellData(pos.getRow()).toString();
      String colname=pos.getTableColumn().getText();
      filter.setText(h);
      columnname.setText(colname);
      columnnymber.setText(idddd);
      
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void updateaction(ActionEvent event) { 
        
        
          String value1 = columnnymber.getText();
          String value2 = columnname.getText();
          String value3 = filter.getText();
            
       
            try {
            
                String sql= "update RecipeData set ID='"+value1+"','"+value2+"'='"+value3+"' where ID='"+value1+"'";

                pst=conn.prepareStatement(sql);
                pst.execute();
              
            }catch(Exception e){
                JOptionPane.showMessageDialog(null, e);
            }
            
            Date currentDate = GregorianCalendar.getInstance().getTime();
            DateFormat df = DateFormat.getDateInstance();
            String dateString = df.format(currentDate);

            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String timeString = sdf.format(d);

            String value0 = timeString;
            String values = timeString;
            
            
            
            

        
            columnnymber.setText("");
            columnname.setText("");
            filter.setText("");
          table.getColumns().clear();
        
        //////////////////////////////////////////////////
        
            ObservableList <ObservableList> data;
            data=FXCollections.observableArrayList();   
      
         try{
        String sql ="select * from RecipeData";
        pst=conn.prepareStatement(sql);
        rs=pst.executeQuery();
        //////////////////////////////////
        
             
        for (int i=0;i<rs.getMetaData().getColumnCount();i++) {
            final int j=i;
            TableColumn col=new TableColumn(rs.getMetaData().getColumnName(i+1));
            col.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<ObservableList,String>,ObservableValue<String>>(){
                
                public ObservableValue<String> call(TableColumn.CellDataFeatures<ObservableList, String> param) {
                     return new SimpleStringProperty(param.getValue().get(j).toString());
                     
                }
                
            });
            table.getColumns().addAll(col);
            
            
        }
        
        while (rs.next()) {
            ObservableList<String> row=FXCollections.observableArrayList();
            for (int i=1;i<=rs.getMetaData().getColumnCount();i++) {
                row.add(rs.getString(i));
            }
            data.add(row);
            
        }
        
        table.setItems((ObservableList)data);
          
       
        
        //////////////////////////////////
    }
    catch(Exception e){
    JOptionPane.showMessageDialog(null, e);
    }
    finally {
            
            try{
                rs.close();
                pst.close();
                
            }
            catch(Exception e){
                
            }
        }
     ///////////////////////////////////AIAR////////////////////////////////////////////////////  
        
        
        
        
        
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void deleteaction(ActionEvent event) { 
        
        
           ////////////////////////////////////////////////    
               
               
      Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
      alert.setTitle("Delete Index");
      alert.setHeaderText("Are you sure want to Delete this Record ?");
      

      // option != null.
      Optional<ButtonType> option = alert.showAndWait();

      if (option.get() == null) {
         
      } else if (option.get() == ButtonType.OK) {
             try {
               
      String namec=columnname.getText();
      String sql = "delete from RecipeData where "+namec+"=? ";
      this.pst = this.conn.prepareStatement(sql);
      this.pst.setString(1, this.filter.getText());
      this.pst.execute();
      Notifications noti = Notifications.create();
      noti.title("Delete!");
      noti.text("Record Successfully Deleted");
      noti.position(Pos.CENTER);
      noti.showInformation();
    } catch (Exception e) {
    //  JOptionPane.showMessageDialog(null, e);
    } finally {
      try {
        this.rs.close();
        this.pst.close();
      } catch (Exception exception) {}
    } 
    
    this.table.getColumns().clear();
    ObservableList<ObservableList> data = FXCollections.observableArrayList();
    try {
      String sql = "select * from RecipeData";
      this.pst = this.conn.prepareStatement(sql);
      this.rs = this.pst.executeQuery();
      for (int i = 0; i < this.rs.getMetaData().getColumnCount(); i++) {
        final int j = i;
        TableColumn<Object, Object> col = new TableColumn<>(this.rs.getMetaData().getColumnName(i + 1));
        col.setCellValueFactory((Callback)new Callback<TableColumn.CellDataFeatures<ObservableList, String>, ObservableValue<String>>() {
              public ObservableValue<String> call(TableColumn.CellDataFeatures<ObservableList, String> param) {
                return new SimpleStringProperty(((ObservableList<String>)param.getValue()).get(j).toString());
              }
            });
        this.table.getColumns().addAll((TableColumn<String, ?>[]) new Object[] { col });
      } 
      while (this.rs.next()) {
        ObservableList<String> row = FXCollections.observableArrayList();
        for (int j = 1; j <= this.rs.getMetaData().getColumnCount(); j++)
          row.add(this.rs.getString(j)); 
        data.add(row);
      } 
      this.table.setItems((ObservableList)data);
    } catch (Exception e) {
  //    JOptionPane.showMessageDialog(null, e);
    } finally {
      try {
        this.rs.close();
        this.pst.close();
      } catch (Exception exception) {}
    }
    
    
      } else if (option.get() == ButtonType.CANCEL) {
      Notifications noti = Notifications.create();
      noti.title("Cancel!");
      noti.text("Operation Cancelled, Record wasn't deleted.");
      noti.position(Pos.CENTER);
      noti.showInformation();
      } else {
         
      }
               
         columnnymber.setText("");
            columnname.setText("");
            filter.setText("");
          table.getColumns().clear();   
          
           //////////////////////////////////////////////////
        
            ObservableList <ObservableList> data;
            data=FXCollections.observableArrayList();   
      
         try{
        String sql ="select * from RecipeData";
        pst=conn.prepareStatement(sql);
        rs=pst.executeQuery();
        //////////////////////////////////
        
             
        for (int i=0;i<rs.getMetaData().getColumnCount();i++) {
            final int j=i;
            TableColumn col=new TableColumn(rs.getMetaData().getColumnName(i+1));
            col.setCellValueFactory(new Callback<TableColumn.CellDataFeatures<ObservableList,String>,ObservableValue<String>>(){
                
                public ObservableValue<String> call(TableColumn.CellDataFeatures<ObservableList, String> param) {
                     return new SimpleStringProperty(param.getValue().get(j).toString());
                     
                }
                
            });
            table.getColumns().addAll(col);
            
            
        }
        
        while (rs.next()) {
            ObservableList<String> row=FXCollections.observableArrayList();
            for (int i=1;i<=rs.getMetaData().getColumnCount();i++) {
                row.add(rs.getString(i));
            }
            data.add(row);
            
        }
        
        table.setItems((ObservableList)data);
          
       
        
        //////////////////////////////////
    }
    catch(Exception e){
    JOptionPane.showMessageDialog(null, e);
    }
    finally {
            
            try{
                rs.close();
                pst.close();
                
            }
            catch(Exception e){
                
            }
        }
     ///////////////////////////////////AIAR////////////////////////////////////////////////////  
        
        
               
         /////////////////////////////////////////////////   
          
         
        
        
        
    }
    
    
    
    
    
    

    
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
        
          conn=db.java_db();
        
        
    }    
    
}
