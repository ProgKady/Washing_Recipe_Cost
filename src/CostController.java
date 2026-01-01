

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXTextArea;
import com.jfoenix.controls.JFXTextField;
import com.spire.xls.FileFormat;
import com.spire.xls.Workbook;
import com.spire.xls.Worksheet;
import java.awt.Desktop;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URL;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.cell.TextFieldListCell;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.web.WebView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;
import javax.swing.JOptionPane;
import org.controlsfx.control.Notifications;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

/**
 * FXML Controller class
 *
 * @author ahmed.elkady
 */
public class CostController implements Initializable {

   
    @FXML
    private MenuItem createnewproject;

    @FXML
    private MenuItem createnewrecipe;

    @FXML
    private MenuItem openarecipe,savetodb,fulll;
    
    @FXML
    private JFXButton crop,load,gettime,getche,getche1,chename,dilutionn,waterreport,timereport,calcbtn,calcbtn1,getgarment,chereport,deleteelement,update,getalltime,gettempp,updatecalcs;
    
    @FXML
    private JFXTextField waterprice,priceofwater,dilutionfield,pcs;
    
    @FXML
    private Label sumofliters,min,hour,sumofliters1,amountlabel,pricelabel,totallabell,onegarment;

    @FXML
    private WebView webview;
    
    public static String klll;

    @FXML
    private Menu recentfiles;

    @FXML
    private MenuItem exit,opennewrecipeadv,fix,fixmul,refreshh;
    
    @FXML
    private ListView list,watro;
    
    @FXML
    private ListView timelist;
    
    @FXML
    private ListView amounts,stageslist;
    
    @FXML
    private ListView units,chelist,pricelist,totallist,dily,tempover;
    
    @FXML
    private JFXTextArea dilutionlist,aero,rora;
    
    @FXML
    private Pane waterpane,timepane,chemicalspane;
    
    @FXML
    private Label recipetime,loadremovestone,loadremoveproduct,temptime,extraction,chemicaldosage,fillemptank,allrecipetime,loadstone,removestone,cleaningstone,allrecipetime1;
    
    @FXML
    private JFXTextField stonepath,loadproduct,removeproduct,temprature,filltank,emptytank,chemicaldosagefield,numoftemp;
    

    public static String roroname;
    
    
    Connection conn = null;
  
    ResultSet rs = null;
  
    PreparedStatement pst = null;
    
    
    
    
    @FXML
void fulllreportaction(ActionEvent event) throws IOException {
    //////////////////////////// Start Full Report //////////////////////////////
    Date currentDate = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    String dateString = sdf.format(currentDate);
    String fileDate = dateString.replace("/", "_");
    String repname = "Full_Report_Of_" + roroname + "_" + fileDate;
    String reppath = System.getProperty("user.home") + "\\Desktop";

    FileChooser dialog = new FileChooser();
    dialog.setInitialDirectory(new File(reppath));
    dialog.setInitialFileName(repname);
    dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
    File dialogResult = dialog.showSaveDialog(null);
    if (dialogResult == null) return;

    String filePath = dialogResult.getAbsolutePath();

    try {
        com.itextpdf.text.Document document = new com.itextpdf.text.Document(PageSize.A4, 30, 30, 40, 40);
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        // الألوان الموحدة
        BaseColor primaryColor = new BaseColor(0, 102, 204);    // أزرق أساسي
        BaseColor headerColor = new BaseColor(0, 83, 166);      // أزرق غامق للهيدر
        BaseColor lightRow = new BaseColor(240, 248, 255);      // خلفية صفوف زوجية
        BaseColor textGray = new BaseColor(80, 80, 80);

        // لوجو الشركة
        try {
            Image logo = Image.getInstance(Files_Dirs.index_dir_X + "\\tandc.png");
            logo.scaleToFit(130, 130);
            logo.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            document.add(logo);
        } catch (Exception ignored) {}

        // العنوان الرئيسي
        Paragraph title = new Paragraph("Full Production Report", FontFactory.getFont(FontFactory.TIMES_BOLD, 22, primaryColor));
        title.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        title.setSpacingAfter(8);
        document.add(title);

        Paragraph subtitle = new Paragraph("Recipe: " + roroname, FontFactory.getFont(FontFactory.TIMES_BOLD, 16, textGray));
        subtitle.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        subtitle.setSpacingAfter(10);
        document.add(subtitle);

        Paragraph datePara = new Paragraph("Report Date: " + dateString, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
        datePara.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        datePara.setSpacingAfter(20);
        document.add(datePara);

        Font headerFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 11, BaseColor.WHITE);
        Font bodyFont = FontFactory.getFont(FontFactory.TIMES_ROMAN, 10);

        // ==================== قسم المياه ====================
        Paragraph waterTitle = new Paragraph("Water Consumption", FontFactory.getFont(FontFactory.TIMES_BOLD, 14, primaryColor));
        waterTitle.setSpacingAfter(8);
        document.add(waterTitle);

        PdfPTable waterTable = new PdfPTable(3);
        waterTable.setWidthPercentage(95);
        waterTable.setWidths(new float[]{10f, 50f, 40f});
        waterTable.setSpacingAfter(15);

        String[] waterHeaders = {"Stage", "Stage Name", "Water (Liters)"};
        for (String h : waterHeaders) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setBackgroundColor(headerColor);
            cell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            cell.setVerticalAlignment(com.itextpdf.text.Element.ALIGN_MIDDLE);
            cell.setPadding(7);
            waterTable.addCell(cell);
        }

        int stageNo = 1;
        for (int i = 0; i < list.getItems().size(); i++) {
            BaseColor rowColor = (stageNo % 2 == 0) ? lightRow : BaseColor.WHITE;

            PdfPCell noCell = new PdfPCell(new Phrase(String.valueOf(stageNo++), bodyFont));
            noCell.setBackgroundColor(rowColor);
            noCell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            noCell.setPadding(6);
            waterTable.addCell(noCell);

            PdfPCell nameCell = new PdfPCell(new Phrase(stageslist.getItems().get(i).toString(), bodyFont));
            nameCell.setBackgroundColor(rowColor);
            nameCell.setPadding(6);
            waterTable.addCell(nameCell);

            PdfPCell qtyCell = new PdfPCell(new Phrase(list.getItems().get(i).toString() + " Lt.", bodyFont));
            qtyCell.setBackgroundColor(rowColor);
            qtyCell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            qtyCell.setPadding(6);
            waterTable.addCell(qtyCell);
        }
        document.add(waterTable);

        // ملخص المياه
        PdfPTable waterSummary = new PdfPTable(2);
        waterSummary.setWidthPercentage(85);
        waterSummary.setWidths(new float[]{60f, 40f});
        waterSummary.setSpacingAfter(15);

        Font labelFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 11, primaryColor);
        Font valueFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 12, headerColor);

        String[][] waterSummaryData = {
            {"Total Water (Liters)", sumofliters.getText() + " Lt."},
            {"Total Water (M³)", sumofliters1.getText() + " M³"},
            {"Price per M³", waterprice.getText() + " EGP"},
            {"Total Water Cost", priceofwater.getText() + " EGP"}
        };

        for (String[] row : waterSummaryData) {
            PdfPCell label = new PdfPCell(new Phrase(row[0], labelFont));
            label.setBackgroundColor(new BaseColor(250, 250, 250));
            label.setPadding(8);
            label.setBorder(Rectangle.NO_BORDER);
            waterSummary.addCell(label);

            PdfPCell value = new PdfPCell(new Phrase(row[1], valueFont));
            value.setBackgroundColor(new BaseColor(230, 240, 255));
            value.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            value.setPadding(8);
            value.setBorder(Rectangle.NO_BORDER);
            waterSummary.addCell(value);
        }
        document.add(waterSummary);

        // ==================== قسم الوقت ====================
        Paragraph timeTitle = new Paragraph("Time Breakdown", FontFactory.getFont(FontFactory.TIMES_BOLD, 14, primaryColor));
        timeTitle.setSpacingBefore(10);
        timeTitle.setSpacingAfter(8);
        document.add(timeTitle);

        // جدول وقت كل مرحلة
        PdfPTable timeTable = new PdfPTable(2);
        timeTable.setWidthPercentage(70);
        timeTable.setWidths(new float[]{20f, 80f});
        timeTable.setSpacingAfter(15);

        String[] timeHeaders = {"Stage", "Time (Minutes)"};
        for (String h : timeHeaders) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setBackgroundColor(headerColor);
            cell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            cell.setVerticalAlignment(com.itextpdf.text.Element.ALIGN_MIDDLE);
            cell.setPadding(7);
            timeTable.addCell(cell);
        }

        stageNo = 1;
        for (int i = 0; i < timelist.getItems().size(); i++) {
            BaseColor rowColor = (stageNo % 2 == 0) ? lightRow : BaseColor.WHITE;

            PdfPCell noCell = new PdfPCell(new Phrase(String.valueOf(stageNo++), bodyFont));
            noCell.setBackgroundColor(rowColor);
            noCell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            noCell.setPadding(6);
            timeTable.addCell(noCell);

            PdfPCell timeCell = new PdfPCell(new Phrase(timelist.getItems().get(i).toString() + " Minutes", bodyFont));
            timeCell.setBackgroundColor(rowColor);
            timeCell.setPadding(6);
            timeTable.addCell(timeCell);
        }
        document.add(timeTable);

        // جدول تفاصيل الوقت الإضافية
        PdfPTable detailsTable = new PdfPTable(8);
        detailsTable.setWidthPercentage(100);
        detailsTable.setSpacingAfter(15);

        String[] detailsHeaders = {"Stone Path", "Recipe Time", "Load/Remove Stone", "Load/Remove Product",
                                   "Temp Time", "Extraction", "Chemical Dosage", "Fill/Empty Tank"};
        for (String h : detailsHeaders) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setBackgroundColor(headerColor);
            cell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            cell.setPadding(6);
            detailsTable.addCell(cell);
        }

        detailsTable.addCell(new PdfPCell(new Phrase(stonepath.getText(), bodyFont)));
        detailsTable.addCell(new PdfPCell(new Phrase(recipetime.getText(), bodyFont)));
        detailsTable.addCell(new PdfPCell(new Phrase(loadremovestone.getText(), bodyFont)));
        detailsTable.addCell(new PdfPCell(new Phrase(loadremoveproduct.getText(), bodyFont)));
        detailsTable.addCell(new PdfPCell(new Phrase(temptime.getText(), bodyFont)));
        detailsTable.addCell(new PdfPCell(new Phrase(extraction.getText(), bodyFont)));
        detailsTable.addCell(new PdfPCell(new Phrase(chemicaldosage.getText(), bodyFont)));
        detailsTable.addCell(new PdfPCell(new Phrase(fillemptank.getText(), bodyFont)));

        document.add(detailsTable);

        // ملخص الوقت
        PdfPTable timeSummary = new PdfPTable(2);
        timeSummary.setWidthPercentage(85);
        timeSummary.setWidths(new float[]{60f, 40f});

        String[][] timeSummaryData = {
            {"Recipe Time (Minutes)", min.getText() + " Minutes"},
            {"Recipe Time (Hours)", hour.getText() + " Hours"},
            {"Total Time (Minutes)", allrecipetime.getText() + " Minutes"},
            {"Total Time (Hours)", allrecipetime1.getText() + " Hours"}
        };

        for (String[] row : timeSummaryData) {
            PdfPCell label = new PdfPCell(new Phrase(row[0], labelFont));
            label.setBackgroundColor(new BaseColor(250, 250, 250));
            label.setPadding(8);
            label.setBorder(Rectangle.NO_BORDER);
            timeSummary.addCell(label);

            PdfPCell value = new PdfPCell(new Phrase(row[1], valueFont));
            value.setBackgroundColor(new BaseColor(230, 240, 255));
            value.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            value.setPadding(8);
            value.setBorder(Rectangle.NO_BORDER);
            timeSummary.addCell(value);
        }
        document.add(timeSummary);

        // ==================== قسم الكيماويات ====================
        Paragraph chemTitle = new Paragraph("Chemicals Consumption", FontFactory.getFont(FontFactory.TIMES_BOLD, 14, primaryColor));
        chemTitle.setSpacingBefore(10);
        chemTitle.setSpacingAfter(8);
        document.add(chemTitle);

        PdfPTable chemTable = new PdfPTable(7);
        chemTable.setWidthPercentage(100);
        chemTable.setWidths(new float[]{8f, 12f, 10f, 12f, 12f, 14f, 32f});
        chemTable.setSpacingAfter(15);

        String[] chemHeaders = {"Stage", "Amount", "Unit", "Dilution", "Price", "Total Price", "Chemical Name"};
        for (String h : chemHeaders) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setBackgroundColor(headerColor);
            cell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            cell.setVerticalAlignment(com.itextpdf.text.Element.ALIGN_MIDDLE);
            cell.setPadding(6);
            chemTable.addCell(cell);
        }

        stageNo = 1;
        for (int i = 0; i < amounts.getItems().size(); i++) {
            BaseColor rowColor = (stageNo % 2 == 0) ? lightRow : BaseColor.WHITE;

            chemTable.addCell(createCell(String.valueOf(stageNo++), bodyFont, rowColor, com.itextpdf.text.Element.ALIGN_CENTER));
            chemTable.addCell(createCell(amounts.getItems().get(i).toString(), bodyFont, rowColor));
            chemTable.addCell(createCell(units.getItems().get(i).toString(), bodyFont, rowColor));
            chemTable.addCell(createCell(dily.getItems().get(i).toString(), bodyFont, rowColor));
            chemTable.addCell(createCell(pricelist.getItems().get(i).toString(), bodyFont, rowColor));
            chemTable.addCell(createCell(totallist.getItems().get(i).toString(), bodyFont, rowColor));
            chemTable.addCell(createCell(chelist.getItems().get(i).toString(), bodyFont, rowColor));
        }
        document.add(chemTable);

        // ملخص الكيماويات
        PdfPTable chemSummary = new PdfPTable(2);
        chemSummary.setWidthPercentage(85);
        chemSummary.setWidths(new float[]{60f, 40f});

        String[][] chemSummaryData = {
            {"Total Chemicals Cost", totallabell.getText() + " USD"},
            {"Number of Garments", pcs.getText() + " PCS"},
            {"Cost per Garment", onegarment.getText() + " USD"}
        };

        for (String[] row : chemSummaryData) {
            PdfPCell label = new PdfPCell(new Phrase(row[0], labelFont));
            label.setBackgroundColor(new BaseColor(250, 250, 250));
            label.setPadding(8);
            label.setBorder(Rectangle.NO_BORDER);
            chemSummary.addCell(label);

            PdfPCell value = new PdfPCell(new Phrase(row[1], valueFont));
            value.setBackgroundColor(new BaseColor(230, 240, 255));
            value.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            value.setPadding(8);
            value.setBorder(Rectangle.NO_BORDER);
            chemSummary.addCell(value);
        }
        document.add(chemSummary);

        // ==================== الملاحظات ====================
        JFXTextArea notesArea = new JFXTextArea();
        notesArea.setPromptText("اكتب ملاحظات إضافية (اختياري)...");
        notesArea.setMinSize(500, 150);

        Alert notesAlert = new Alert(Alert.AlertType.CONFIRMATION);
        notesAlert.setTitle("إضافة ملاحظات؟");
        notesAlert.setHeaderText(null);
        notesAlert.setGraphic(notesArea);
        notesAlert.getDialogPane().getStylesheets().add(getClass().getResource("cupertino-light.css").toExternalForm());
        notesAlert.showAndWait();

        String notes = notesArea.getText().trim();
        if (!notes.isEmpty()) {
            Paragraph notesTitle = new Paragraph("Notes:", FontFactory.getFont(FontFactory.TIMES_BOLD, 12, primaryColor));
            notesTitle.setSpacingBefore(15);
            notesTitle.setSpacingAfter(6);
            document.add(notesTitle);

            Paragraph notesPara = new Paragraph(notes, FontFactory.getFont(FontFactory.COURIER, 10, textGray));
            document.add(notesPara);
        }

        // تذييل
        Paragraph footer = new Paragraph("Generated on " + dateString + " • By Kadysoft Ltd.", 
                                        FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, BaseColor.LIGHT_GRAY));
        footer.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        footer.setSpacingBefore(30);
        document.add(footer);

        document.close();

        // رسالة نجاح
        Alert success = new Alert(Alert.AlertType.INFORMATION);
        success.setTitle("تم بنجاح");
        success.setHeaderText("تم إنشاء التقرير الكامل");
        success.setContentText("التقرير محفوظ علي سطح المكتب");
        success.getDialogPane().getStylesheets().add(getClass().getResource("cupertino-light.css").toExternalForm());
        success.showAndWait();

        Desktop.getDesktop().open(new File(filePath));

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "خطأ في إنشاء التقرير: " + e.getMessage());
    }
    //////////////////////////// End Full Report //////////////////////////////
}

// دالة مساعدة لإنشاء خلية بسرعة
private PdfPCell createCell(String content, Font font, BaseColor bgColor) {
    PdfPCell cell = new PdfPCell(new Phrase(content, font));
    cell.setBackgroundColor(bgColor);
    cell.setPadding(6);
    return cell;
}

private PdfPCell createCell(String content, Font font, BaseColor bgColor, int alignment) {
    PdfPCell cell = createCell(content, font, bgColor);
    cell.setHorizontalAlignment(alignment);
    return cell;
}
    
    
    
    
    
    
    
    
    
//     @FXML
//    void fulllreportaction(ActionEvent event) throws IOException  {
//        
//        
//       /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////// 
//       
//        
//                    ////////////////////////////Start Report//////////////////////////////
//        
//    Date currentDate = GregorianCalendar.getInstance().getTime();
//    DateFormat df = DateFormat.getDateInstance();
//    String dateString = df.format(currentDate);
//    Date d = new Date();
//    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
//    String timeString = sdf.format(d);
//    String value0 = timeString;
//    String value00 = value0.replace("/", "_");
//    String repname = "Full_Report_Of_" + value00;
//    String reppath = System.getProperty("user.home") + "\\Desktop";
//    FileChooser dialog = new FileChooser();
//    dialog.setInitialDirectory(new File(reppath));
//    dialog.setInitialFileName(repname);
//    dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", new String[] { "*.pdf" }));
//    File dialogResult = dialog.showSaveDialog(null);
//    String filePath = dialogResult.getAbsolutePath().toString();
//    try {
//      DateFormat dff = new SimpleDateFormat("dd/MM/yyyy");
//      Date dd = new Date();
//      String todate = dff.format(dd);
//      Calendar cal = Calendar.getInstance();
//      cal.add(5, -2);
//      Date d1 = cal.getTime();
//      String fromdate = dff.format(d1);
//      
//      ///////////////////////////////////////Table1//////////////////////////////////////////////
//      
//      com.itextpdf.text.Document myDocument = new com.itextpdf.text.Document();
//      PdfWriter myWriter = PdfWriter.getInstance(myDocument, new FileOutputStream(filePath));
//      PdfPTable table11 = new PdfPTable(3);
//      table11.size();
//      //table.setHorizontalAlignment(1);
//      myDocument.open();
//      float[] columnWidths1 = { 15.0F, 15.0F,15.0F };
//      table11.setWidths(columnWidths1);
//      table11.setWidthPercentage(100.0F);
//      Image image = Image.getInstance(Files_Dirs.index_dir_X + "\\tandc.png");
//      myDocument.add((com.itextpdf.text.Element)image);
//    
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Water Report For "+roroname+" Recipe. ", FontFactory.getFont("Times-Bold", 12.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------------------------------------------------------------------"));
//      table11.addCell(new PdfPCell((Phrase)new Paragraph("Number Of Stage", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table11.addCell(new PdfPCell((Phrase)new Paragraph("Stage", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table11.addCell(new PdfPCell((Phrase)new Paragraph("Quantity Of Water In Every Stage", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      int no1=0;
//      int stageno1=1;
//      while (no1<list.getItems().size()) {
//        table11.addCell(new PdfPCell((Phrase)new Paragraph(Integer.toString(stageno1++), FontFactory.getFont("Times-Roman", 8.0F, 0))));
//        table11.addCell(new PdfPCell((Phrase)new Paragraph(stageslist.getItems().get(no1).toString(), FontFactory.getFont("Times-Roman", 8.0F, 0))));
//        table11.addCell(new PdfPCell((Phrase)new Paragraph(list.getItems().get(no1).toString()+"           Lt.", FontFactory.getFont("Times-Roman", 8.0F, 0))));
//        
//        no1++;
//      } 
//      myDocument.add((com.itextpdf.text.Element)table11);
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Total Of Water In Lts:    "+sumofliters.getText()+"          Lt.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Total Of Water In M3:    "+sumofliters1.getText()+"          M3.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Price Of 1 M3:    "+waterprice.getText()+"          EGP.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Total Water Price:    "+priceofwater.getText()+"       EGP.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------------------------------------------------------------------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------------------------------------------------------------------------------"));
//      ////////////////////////////////////////////////////////////////////////////////////////////
//      
//      ///////////////////////////////////////Table2//////////////////////////////////////////////
//      
//      PdfPTable table111 = new PdfPTable(2);
//      table111.size();
//      PdfPTable table112 = new PdfPTable(8);
//      table112.size();
//      //table.setHorizontalAlignment(1);
//      
//      float[] columnWidths2 = { 22.0F, 22.0F };
//      table111.setWidths(columnWidths2);
//      table111.setWidthPercentage(100.0F);
//      float[] columnWidthss2 = { 11.0F, 11.0F,11.0F,11.0F,11.0F,11.0F,11.0F,11.0F };
//      table112.setWidths(columnWidthss2);
//      table112.setWidthPercentage(100.0F);
//      //Input Notes.
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Time Report For "+roroname+" Recipe. ", FontFactory.getFont("Times-Bold", 12.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------------------------------------------------------------------"));
//      table111.addCell(new PdfPCell((Phrase)new Paragraph("Number Of Stage", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table111.addCell(new PdfPCell((Phrase)new Paragraph("Time In Every Stage", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      int no2=0;
//      int stageno2=1;
//      while (no2<timelist.getItems().size()) {
//        table111.addCell(new PdfPCell((Phrase)new Paragraph(Integer.toString(stageno2++), FontFactory.getFont("Times-Roman", 8.0F, 0))));
//        table111.addCell(new PdfPCell((Phrase)new Paragraph(timelist.getItems().get(no2).toString()+"          Minutes.", FontFactory.getFont("Times-Roman", 8.0F, 0))));
//        no2++;
//      } 
//      myDocument.add((com.itextpdf.text.Element)table111);
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("---------------------------------------------------------------------------"));
//      
//      
//      
//      //////////////////////////////////////////
//      
//      table112.addCell(new PdfPCell((Phrase)new Paragraph("Stone Path", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph("Recipe Time", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph("Load/Remove Stone", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph("Load/Remove Product", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph("Temp Time", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph("Extraction", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph("Chemical Dosage", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph("Fill/Empty Tank", FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      
//      table112.addCell(new PdfPCell((Phrase)new Paragraph(stonepath.getText(), FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph(recipetime.getText(), FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph(loadremovestone.getText(), FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph(loadremoveproduct.getText(), FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph(temptime.getText(), FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph(extraction.getText(), FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph(chemicaldosage.getText(), FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      table112.addCell(new PdfPCell((Phrase)new Paragraph(fillemptank.getText(), FontFactory.getFont("Times-Roman", 8.0F, 1))));
//      
//      myDocument.add((com.itextpdf.text.Element)table112);
//      
//      ///////////////////////////////////////////
//      
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Recipe Time In Minutes:    "+min.getText()+"          Minutes.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Recipe Time In Hours:    "+hour.getText()+"          Hours.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Total Of Time In Minutes:    "+allrecipetime.getText()+"          Minutes.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Total Of Time In Hours:    "+allrecipetime1.getText()+"          Hours.", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------------------------------------------------------------------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------------------------------------------------------------------------------"));
//      ///////////////////////////////////////////////////////////////////////////////////////////
//      
//      
//      ///////////////////////////////////////Table3//////////////////////////////////////////////
//      
//      PdfPTable table13 = new PdfPTable(7);
//      table13.size();
//      //table.setHorizontalAlignment(1);
//      
//      float[] columnWidths3 = { 11.0F, 11.0F,11.0F,11.0F,11.0F,11.0F ,11.0F };
//      table13.setWidths(columnWidths3);
//      table13.setWidthPercentage(100.0F);
//     
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Chemicals Report For "+roroname+" Recipe. ", FontFactory.getFont("Times-Bold", 10.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------------------------------------------------------------------"));
//      table13.addCell(new PdfPCell((Phrase)new Paragraph("Number Of Stage", FontFactory.getFont("Times-Roman", 6.0F, 1))));
//      table13.addCell(new PdfPCell((Phrase)new Paragraph("Amount", FontFactory.getFont("Times-Roman", 6.0F, 1))));
//      table13.addCell(new PdfPCell((Phrase)new Paragraph("Unit", FontFactory.getFont("Times-Roman", 6.0F, 1))));
//      table13.addCell(new PdfPCell((Phrase)new Paragraph("Dilution", FontFactory.getFont("Times-Roman", 6.0F, 1))));
//      table13.addCell(new PdfPCell((Phrase)new Paragraph("Price", FontFactory.getFont("Times-Roman", 6.0F, 1))));
//      table13.addCell(new PdfPCell((Phrase)new Paragraph("Total Price", FontFactory.getFont("Times-Roman", 6.0F, 1))));
//      table13.addCell(new PdfPCell((Phrase)new Paragraph("Chemical Name", FontFactory.getFont("Times-Roman", 6.0F, 1))));
//      int no=0;
//      int stageno=1;
//      while (no<amounts.getItems().size()) {
//        table13.addCell(new PdfPCell((Phrase)new Paragraph(Integer.toString(stageno++), FontFactory.getFont("Times-Roman", 6.0F, 0))));
//        table13.addCell(new PdfPCell((Phrase)new Paragraph(amounts.getItems().get(no).toString(), FontFactory.getFont("Times-Roman", 6.0F, 0))));
//        table13.addCell(new PdfPCell((Phrase)new Paragraph(units.getItems().get(no).toString(), FontFactory.getFont("Times-Roman", 6.0F, 0))));
//        table13.addCell(new PdfPCell((Phrase)new Paragraph(dily.getItems().get(no).toString(), FontFactory.getFont("Times-Roman", 6.0F, 0))));
//        table13.addCell(new PdfPCell((Phrase)new Paragraph(pricelist.getItems().get(no).toString(), FontFactory.getFont("Times-Roman", 6.0F, 0))));
//        table13.addCell(new PdfPCell((Phrase)new Paragraph(totallist.getItems().get(no).toString(), FontFactory.getFont("Times-Roman", 6.0F, 0))));
//        table13.addCell(new PdfPCell((Phrase)new Paragraph(chelist.getItems().get(no).toString(), FontFactory.getFont("Times-Roman", 6.0F, 0))));
//        no++;
//      } 
//      myDocument.add((com.itextpdf.text.Element)table13);
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("-------------------------------"));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Total Of Prices:    "+totallabell.getText()+"          $(USD).", FontFactory.getFont("Times-Bold", 8.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("Sum Of Garments:    "+pcs.getText()+"          PCS.", FontFactory.getFont("Times-Bold", 8.0F, 1)));
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("One Garment Price:    "+onegarment.getText()+"          $(USD).", FontFactory.getFont("Times-Bold", 8.0F, 1)));
//      
//      myDocument.add((com.itextpdf.text.Element)new Paragraph("--------------------------------------------------------------------------------------------"));
//      
//      ///////////////////////////////////////////////////////////////////////////////////////////
//     
//      JFXTextArea gr = new JFXTextArea();
//      gr.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
//      gr.setLabelFloat(true);
//      gr.setPromptText("Click To Add Some Notes .... ");
//      gr.setMinSize(500.0D, 250.0D);
//      Alert alo = new Alert(Alert.AlertType.INFORMATION);
//      alo.setTitle("Add Notes?");
//      alo.setGraphic((Node)gr);
//      alo.setResizable(false);
//      DialogPane dialogPanet = alo.getDialogPane();
//      dialogPanet.getStylesheets().add(
//      getClass().getResource("cupertino-light.css").toExternalForm());
//      alo.showAndWait();
//      myDocument.add((com.itextpdf.text.Element)new Paragraph(gr.getText(), FontFactory.getFont("Courier-Bold", 12.0F, 1)));
//      myDocument.setPageSize(PageSize.A4.rotate());
//      myDocument.close();
//      Alert alooo = new Alert(Alert.AlertType.CONFIRMATION);
//      alooo.setTitle("Info");
//      alooo.setHeaderText("Info!");
//      alooo.setContentText("Report was generated successfully");
//      alooo.setResizable(true);
//      DialogPane dialogPaneu = alooo.getDialogPane();
//      dialogPaneu.getStylesheets().add(
//      getClass().getResource("cupertino-light.css").toExternalForm());
//      alooo.showAndWait();
//    } catch (Exception e) {
//    //  JOptionPane.showMessageDialog(null, e);
//    } finally {
//      try {
//       
//      } catch (Exception e) {
//     //   JOptionPane.showMessageDialog(null, e);
//      } 
//    } 
//    Desktop de = Desktop.getDesktop();
//    de.open(new File(reppath + "\\" + repname + ".pdf"));
//    ////
//        
//        ////////////////////////////End Report////////////////////////////////
//        
//       
//        
//       ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//       
//       
//    }
    
    
    
    @FXML
    void refreshhaction(ActionEvent event) throws IOException  {
        
        
        try {

        String lastone=recentfiles.getItems().get(recentfiles.getItems().size()-1).getText();
        
           ///////////////Clear All////////////////////
        updatecalcs.setVisible(false);
        
     
    InputStream inputinstream=new FileInputStream(lastone);
    BufferedReader buf=new BufferedReader (new InputStreamReader (inputinstream,"UTF-8"));

OutputStream instreamm=new FileOutputStream("D:\\Editor\\wysiwyg\\html\\popular\\full.html");
PrintWriter pw = new PrintWriter(new OutputStreamWriter (instreamm,"UTF-8"));

    pw.append("<!DOCTYPE html>\n" +
"<html lang=\"ar\">\n" +
"\n" +
"<head>\n" +
"\n" +
"  <meta charset=\"utf-8\">\n" +
"  <meta name=\"viewport\" content=\"width=device-width, height=device-height, initial-scale=1.0, maximum-scale=1.0\" />\n" +
"  <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.4.0/css/font-awesome.min.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/froala_editor.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/froala_style.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/code_view.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/draggable.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/colors.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/emoticons.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/image_manager.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/image.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/line_breaker.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/table.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/char_counter.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/video.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/fullscreen.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/file.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/quick_insert.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/help.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/third_party/spell_checker.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/special_characters.css\">\n" +
"  <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/codemirror/5.3.0/codemirror.min.css\">\n" +
"\n" +
"  <style>\n" +
"    body {\n" +
"      text-align: center;\n" +
"    }\n" +
"\n" +
"    div#editor {\n" +
"      width: 81%;\n" +
"      margin: auto;\n" +
"      text-align: left;\n" +
"    }\n" +
"\n" +
"    .ss {\n" +
"      background-color: red;\n" +
"    }\n" +
"  </style>\n" +
"</head>\n" +
"\n" +
"<body>\n" +
"  <div id=\"editor\">\n" +
"    <div id='edit' style=\"margin-top: 30px;\">\n" +
"      \n" +
"	  \n" +
"	  ");
    String line;
    while ((line = buf.readLine()) != null)  
    pw.append(line.replace("ﬦ","A")
       .replace("ﬧ","B")
       .replace("ﬨ","C")
       .replace("﬩","D")
       .replace("שׁ","E")    
       .replace("שׂ","F")        
       .replace("שּׁ","G")         
       .replace("שּׂ","H")         
       .replace("אַ","I")         
       .replace("אָ","J")         
       .replace("אּ","K")         
       .replace("בּ","L")         
       .replace("גּ","M")         
       .replace("דּ","N")         
       .replace("הּ","O")         
       .replace("וּ","P")         
       .replace("זּ","Q")         
       .replace("טּ","R")         
       .replace("יּ","S")         
       .replace("ךּ","T")         
       .replace("כּ","U")         
       .replace("לּ","V")
       .replace("מּ","W")         
       .replace("נּ","X")         
       .replace("סּ","Y")         
       .replace("ףּ","Z")         
       .replace("פּ","0")         
       .replace("צּ","1")         
       .replace("קּ","2")         
       .replace("רּ","3")         
       .replace("שּ","4")         
       .replace("תּ","5")         
       .replace("וֹ","6")         
       .replace("בֿ","7")         
       .replace("כֿ","8")
       .replace("פֿ","9")
       .replace("&NBSP;","") + "\n"); 
    pw.append(" \n" +
"	  \n" +
"	  \n" +
"    </div>\n" +
"\n" +
"   \n" +
"  <script type=\"text/javascript\"\n" +
"    src=\"https://cdnjs.cloudflare.com/ajax/libs/codemirror/5.3.0/codemirror.min.js\"></script>\n" +
"  <script type=\"text/javascript\"\n" +
"    src=\"https://cdnjs.cloudflare.com/ajax/libs/codemirror/5.3.0/mode/xml/xml.min.js\"></script>\n" +
"    <script type=\"text/javascript\" src=\"https://cdnjs.cloudflare.com/ajax/libs/dompurify/2.2.7/purify.min.js\"></script>\n" +
"\n" +
"  <script type=\"text/javascript\" src=\"../../js/froala_editor.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/align.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/char_counter.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/code_beautifier.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/code_view.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/colors.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/draggable.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/emoticons.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/entities.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/file.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/font_size.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/font_family.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/fullscreen.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/image.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/image_manager.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/line_breaker.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/inline_style.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/link.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/lists.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/paragraph_format.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/paragraph_style.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/quick_insert.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/quote.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/table.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/save.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/url.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/video.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/help.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/print.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/third_party/spell_checker.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/special_characters.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/word_paste.min.js\"></script>\n" +
"\n" +
"  <script>\n" +
"    (function () {\n" +
"      new FroalaEditor(\"#edit\")\n" +
"    })()\n" +
"  </script>\n" +
"</body>\n" +
"\n" +
"</html>");
    pw.close();
    buf.close();
    URI uri = Paths.get("D:\\Editor\\wysiwyg\\html\\popular\\full.html").toAbsolutePath().toUri();
    this.webview.getEngine().load(uri.toString());
    
    
    
   //   crop.setVisible(true);
   //   load.setVisible(true);
    recentfiles.getItems().addAll(new MenuItem(lastone));
    openarecipe.setDisable(true);
    //opennewrecipeadv.setDisable(true);
    waterpane.setDisable(false);
    timepane.setDisable(false);
    chemicalspane.setDisable(false);
    updatecalcs.setVisible(true);
    
      Notifications noti = Notifications.create();
      noti.title("Recipe Tips");
      noti.text("Welcome, Don't forget to remove the header of the recipe\n"
              + "اهلا بك لو سمحت متنساش تحذف مقدمة الرسيبي وتعدل قبل جلب البيانات لو واجهت اي مشكلة");
      noti.hideAfter(Duration.seconds(5));
      noti.position(Pos.CENTER);
      noti.showInformation();
      
      Notifications notiy = Notifications.create();
      notiy.title("Recipe Tips");
      notiy.text("Welcome, We refreshed recipe successfully.");
      notiy.hideAfter(Duration.seconds(5));
      notiy.position(Pos.CENTER);
      notiy.showInformation();
      
      
      savetodb.setDisable(false);
      
       
      
       /////////////For Water/////////////////
        sumofliters.setText("0");
        sumofliters1.setText("0");
        priceofwater.clear();
        list.getItems().clear();
        stageslist.getItems().clear();
        load.setDisable(false);
        crop.setDisable(false);
        ///////////////////////////////////////
     
        /////////////For Time/////////////////
        stonepath.clear();
        recipetime.setText("0");
        loadremovestone.setText("0");
        loadremoveproduct.setText("0");
        temptime.setText("0");
        extraction.setText("0");
        chemicaldosage.setText("0");
        fillemptank.setText("0");
        numoftemp.setText("0");
        allrecipetime.setText("0");
        allrecipetime1.setText("0");
        min.setText("0");
        hour.setText("0");
        gettempp.setDisable(false);
        gettime.setDisable(false);
        getalltime.setDisable(false);
        update.setDisable(false);
        timelist.getItems().clear();
        tempover.getItems().clear();
        loadstone.setText("0");
        removestone.setText("0");
        cleaningstone.setText("0");
        loadproduct.setText("2.45");
        removeproduct.setText("0.5");
        temprature.setText("1.5");
        filltank.setText("1.5");
        emptytank.setText("3.55");
        chemicaldosagefield.setText("6.3");
        loadremoveproduct.setText("2.95");
        ///////////////////////////////////////
        
        /////////////For Chemicals/////////////
        getche.setDisable(false);
        getche1.setDisable(false);
        chename.setDisable(false);
        dilutionn.setDisable(false);
        amounts.getItems().clear();
        dily.getItems().clear();
        pricelist.getItems().clear();
        chelist.getItems().clear();
        units.getItems().clear();
        totallist.getItems().clear();
        pcs.setText("0");
        dilutionlist.clear();
        totallabell.setText("0");
        onegarment.setText("0");
        ///////////////////////////////////////
        
        
      
      

            
        }
        
        
        catch (Exception h) {
            
      Notifications noti = Notifications.create();
      noti.title("No Opened Recipes");
      noti.text("Open a recipe first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
      
            
            
        }
        
    }
    
    
    
    
    
    @FXML
    void fixmulaction(ActionEvent event) throws IOException  {
        
    Stage kady = new Stage();
    Parent root = FXMLLoader.<Parent>load(getClass().getResource("FixMultiple.fxml"));
    Scene scene = new Scene(root);
    kady.setTitle("Fix Recipe Chemicals");
    kady.centerOnScreen();
    kady.setResizable(false);
    kady.centerOnScreen();
    kady.setScene(scene);
    kady.show();
        
        
    }
    
    
    
    
    
    @FXML
    void fixaction(ActionEvent event) throws FileNotFoundException, IOException  {
        
    //FileChooser to choose recipe.
    FileChooser fcho = new FileChooser();
    fcho.getExtensionFilters().add(new FileChooser.ExtensionFilter("Kadysoft Files", new String[] { "*.ks" }));
    fcho.getExtensionFilters().add(new FileChooser.ExtensionFilter("HTML Files", new String[] { "*.html" }));
    fcho.setTitle("Kady Choose");
    File f = fcho.showOpenDialog((Window)null);
    String nami=f.getName().replace(".ks","").replace(".html","");
    String pathy = f.getAbsolutePath().toString();
   
    rora.clear();
    
    InputStream inputinstream=new FileInputStream(pathy);
    BufferedReader bufy=new BufferedReader (new InputStreamReader (inputinstream,"UTF-8"));
    
    //BufferedReader bufy=new BufferedReader (new FileReader (pathy));
    String liin;
    while ((liin=bufy.readLine())!=null) {
        rora.appendText(liin.replace("ﬦ","A")
       .replace("ﬧ","B")
       .replace("ﬨ","C")
       .replace("﬩","D")
       .replace("שׁ","E")    
       .replace("שׂ","F")        
       .replace("שּׁ","G")         
       .replace("שּׂ","H")         
       .replace("אַ","I")         
       .replace("אָ","J")         
       .replace("אּ","K")         
       .replace("בּ","L")         
       .replace("גּ","M")         
       .replace("דּ","N")         
       .replace("הּ","O")         
       .replace("וּ","P")         
       .replace("זּ","Q")         
       .replace("טּ","R")         
       .replace("יּ","S")         
       .replace("ךּ","T")         
       .replace("כּ","U")         
       .replace("לּ","V")
       .replace("מּ","W")         
       .replace("נּ","X")         
       .replace("סּ","Y")         
       .replace("ףּ","Z")         
       .replace("פּ","0")         
       .replace("צּ","1")         
       .replace("קּ","2")         
       .replace("רּ","3")         
       .replace("שּ","4")         
       .replace("תּ","5")         
       .replace("וֹ","6")         
       .replace("בֿ","7")         
       .replace("כֿ","8")
       .replace("פֿ","9")
       .replace("&NBSP;","") +"\n");
    }
    bufy.close();
    String code = rora.getText();
      if (!code.contains("TABLE")) {
      Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Maybe not a recipe, Open a recipe first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();    
        }
        else {
            Document doc = Jsoup.parse(code);
        for (Element table : doc.select("TABLE")) {
        for (Element row : table.select("TR")) {
            Elements tds = row.select("TD");
            if (tds.get(7).text().isEmpty()) {   
            }
            else {  
             ///////////////////////////////////////////////////////////////
String string=tds.get(7).text();
BufferedReader buf=new BufferedReader (new FileReader (Files_Dirs.index_dir_X + "\\Chemical_Dictionary.kady"));
String line;
String linebeforeequal;
String lineafterequal;
while ((line=buf.readLine())!=null) {
linebeforeequal=line.substring(0,line.indexOf("=")-0);
lineafterequal=line.substring(line.indexOf("=") + 1 , line.length());
if (string.equals(lineafterequal)) {
//System.out.println(string+" = "+linebeforeequal);
tds.get(8).text(linebeforeequal);
//System.out.println(tds.get(8).text());
break;

    }
    else {
        
    }
    
}
buf.close();

             ///////////////////////////////////////////////////////////////
               
            }   
         
         
        }}
       rora.setText(doc.toString());
        }
        
    ////////////////////////////////////////////////////////////////////////////    
    String newrecipecode=rora.getText();
    
    OutputStream instreamm=new FileOutputStream(pathy);
    PrintWriter pwwc = new PrintWriter(new OutputStreamWriter (instreamm,"UTF-8"));
    
    //PrintWriter pwwc=new PrintWriter (new FileWriter (pathy));
    pwwc.println(newrecipecode.replace("A","ﬦ")
       .replace("B","ﬧ")
       .replace("C","ﬨ")
       .replace("D","﬩")
       .replace("E","שׁ")    
       .replace("F","שׂ")        
       .replace("G","שּׁ")         
       .replace("H","שּׂ")         
       .replace("I","אַ")         
       .replace("J","אָ")         
       .replace("K","אּ")         
       .replace("L","בּ")         
       .replace("M","גּ")         
       .replace("N","דּ")         
       .replace("O","הּ")         
       .replace("P","וּ")         
       .replace("Q","זּ")         
       .replace("R","טּ")         
       .replace("S","יּ")         
       .replace("T","ךּ")         
       .replace("U","כּ")         
       .replace("V","לּ")
       .replace("W","מּ")         
       .replace("X","נּ")         
       .replace("Y","סּ")         
       .replace("Z","ףּ")
                
       .replace("0","פּ")         
       .replace("1","צּ")         
       .replace("2","קּ")         
       .replace("3","רּ")         
       .replace("4","שּ")         
       .replace("5","תּ")         
       .replace("6","וֹ")         
       .replace("7","בֿ")         
       .replace("8","כֿ")
       .replace("9","פֿ")
                
       .replace("a","ﬦ")
       .replace("b","ﬧ")
       .replace("c","ﬨ")
       .replace("d","﬩")
       .replace("e","שׁ")    
       .replace("f","שׂ")        
       .replace("g","שּׁ")         
       .replace("h","שּׂ")         
       .replace("i","אַ")         
       .replace("j","אָ")         
       .replace("k","אּ")         
       .replace("l","בּ")         
       .replace("m","גּ")         
       .replace("n","דּ")         
       .replace("o","הּ")         
       .replace("p","וּ")         
       .replace("q","זּ")         
       .replace("r","טּ")         
       .replace("s","יּ")         
       .replace("t","ךּ")         
       .replace("u","כּ")         
       .replace("v","לּ")
       .replace("w","מּ")         
       .replace("x","נּ")         
       .replace("y","סּ")         
       .replace("z","ףּ"));
    pwwc.close();
    
      Notifications noti = Notifications.create();
      noti.title("Successful Operation");
      noti.text("We updated everything successfully!.");
      noti.hideAfter(Duration.seconds(5));
      noti.position(Pos.CENTER);
      noti.showInformation();
    
   //   Desktop desktopp=Desktop.getDesktop();
   //   desktopp.open(new File (pathy));
    
    
    }
    
    
    
    
    
    
    
    
    
    @FXML
    void converttosystemaction(ActionEvent event) throws IOException {
        
    Desktop deskk=Desktop.getDesktop();
    deskk.open(new File ("X:\\Recipe_System\\ExcelToHTML\\index.html"));
        
    Stage kady = new Stage();
    Parent root = FXMLLoader.<Parent>load(getClass().getResource("Saver_1.fxml"));
    Scene scene = new Scene(root);
    kady.setTitle("Convert Excel To System");
    kady.centerOnScreen();
    kady.setResizable(false);
    kady.centerOnScreen();
    kady.setScene(scene);
    kady.show();
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void converttoexcelaction(ActionEvent event) throws IOException {
        
    FileChooser fcho = new FileChooser();
    fcho.getExtensionFilters().add(new FileChooser.ExtensionFilter("Kadysoft Files", new String[] { "*.ks" }));
    fcho.getExtensionFilters().add(new FileChooser.ExtensionFilter("HTML Files", new String[] { "*.html" }));
    
    fcho.setTitle("Kady Choose");
    File f = fcho.showOpenDialog((Window)null);
    String nami=f.getName().replace(".ks","").replace(".html","");
    String pathy = f.getAbsolutePath().toString();
    
    
            Workbook workbook = new Workbook();
            workbook.loadFromHtml(pathy);

            //AutoFit rows
            Worksheet sheet=workbook.getWorksheets().get(0);
            sheet.setName("Made_By_Kadysoft_Ltd");
            
            sheet.autoFitRow(1);

            //Save the document to file
            workbook.saveToFile(System.getProperty("user.home")+"\\Desktop\\"+nami+".xlsx",FileFormat.Version2016);
            
            Desktop desk=Desktop.getDesktop();
            desk.open(new File (System.getProperty("user.home")+"\\Desktop\\"+nami+".xlsx"));
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////
    @FXML
            
    void updatecalcsaction(ActionEvent event) throws IOException {
        
      //  String code = (String)this.webview.getEngine().executeScript("document.documentElement.outerHTML");
        
     //   System.out.println(code);
        
        /////////////For Water/////////////////
        sumofliters.setText("0");
        sumofliters1.setText("0");
        list.getItems().clear();
        stageslist.getItems().clear();
        load.setDisable(false);
        crop.setDisable(false);
        load.fire();
        crop.fire();
        ///////////////////////////////////////
        
        
        
        /////////////For Time/////////////////
        stonepath.clear();
        recipetime.setText("0");
        loadremovestone.setText("0");
        loadremoveproduct.setText("0");
        temptime.setText("0");
        extraction.setText("0");
        chemicaldosage.setText("0");
        fillemptank.setText("0");
        numoftemp.setText("0");
        allrecipetime.setText("0");
        allrecipetime1.setText("0");
        min.setText("0");
        hour.setText("0");
        gettempp.setDisable(false);
        gettime.setDisable(false);
        getalltime.setDisable(false);
        update.setDisable(false);
        timelist.getItems().clear();
        tempover.getItems().clear();
        loadstone.setText("0");
        removestone.setText("0");
        cleaningstone.setText("0");
        
        loadproduct.setText("2.45");
        removeproduct.setText("0.5");
        temprature.setText("1.5");
        filltank.setText("1.5");
        emptytank.setText("3.55");
        chemicaldosagefield.setText("6.3");
        loadremoveproduct.setText("2.95");
        
        gettime.fire();
        gettempp.fire(); 
        ///////////////////////////////////////
        
        
        
        /////////////For Chemicals/////////////
        getche.setDisable(false);
        getche1.setDisable(false);
        chename.setDisable(false);
        dilutionn.setDisable(false);
        amounts.getItems().clear();
        dily.getItems().clear();
        pricelist.getItems().clear();
        chelist.getItems().clear();
        units.getItems().clear();
        totallist.getItems().clear();
        pcs.setText("120");
        dilutionlist.clear();
        totallabell.setText("0");
        onegarment.setText("0");
        getche.fire();
        getche1.fire();
        chename.fire();
        dilutionn.fire();
        calcbtn.fire();
        calcbtn1.fire();
        getgarment.fire();
        
        ///////////////////////////////////////
        
        
        
    }
    /////////////////////////////////////////////////////////////////////////////////////////////////////////////
    


    @FXML
    void createnewprojectaction(ActionEvent event) throws IOException {
        
        if (!webview.getEngine().getDocument().toString().isEmpty()) {
            
            //show confirm
            
      Alert alert = new Alert(AlertType.CONFIRMATION);
      alert.setTitle("Opening new project");
      alert.setHeaderText("Are you sure want to open a new project?");
      alert.setContentText("You will lose everything here!");
      // option != null.
      Optional<ButtonType> option = alert.showAndWait();
      if (option.get() == null) {  
      } else if (option.get() == ButtonType.OK) {
  
      Stage jk = (Stage)this.webview.getScene().getWindow();
      jk.close();
      Stage stage=new Stage();
      Parent root = (Parent)FXMLLoader.load(this.getClass().getResource("Cost.fxml"));
      Scene scene = new Scene(root);
      stage.setTitle("Recipe Cost Calculator.");
      stage.centerOnScreen();
      stage.setResizable(false);
      stage.centerOnScreen();
      stage.setScene(scene);
      stage.show();
  
      }
      else if (option.get() == ButtonType.CANCEL) {
      Notifications noti = Notifications.create();
      noti.title("Cancel!");
      noti.text("Operation has been Cancelled");
      noti.position(Pos.BOTTOM_RIGHT);
      noti.showInformation();
      } else {
         
      }     
        }
        
        else {
            
      //open new fxml
      Stage jk = (Stage)this.webview.getScene().getWindow();
      jk.close();
      Stage stage=new Stage();
      Parent root = (Parent)FXMLLoader.load(this.getClass().getResource("Cost.fxml"));
      Scene scene = new Scene(root);
      stage.setTitle("Recipe Cost Calculator.");
      stage.centerOnScreen();
      stage.setResizable(false);
      stage.centerOnScreen();
      stage.setScene(scene);
      stage.show();
      Notifications noti = Notifications.create();
      noti.title("Starting New Project!");
      noti.text("Your new Project has been started.");
      noti.position(Pos.BOTTOM_RIGHT);
      noti.showInformation();  
      
            
        }
          
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void chenameaction(ActionEvent event) throws IOException {
        
         ////////////////////////////// ❤ ❤ ❤ I Love You ❤ ❤ ❤ /////////////////////////////////
          
            chelist.getItems().clear();
            pricelist.getItems().clear();
        
      String code = (String)this.webview.getEngine().executeScript("document.documentElement.outerHTML");
        
        if (!code.contains("table")) {
            
      Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Open a recipe first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
            
        }
        
        else {
            
             Document doc = Jsoup.parse(code);
        
        for (Element table : doc.select("table")) {
        for (Element row : table.select("tr")) {
            Elements tds = row.select("td");
            
            if (tds.get(8).text().isEmpty()||tds.get(8).text().contains("/")||tds.get(8).text().contains("\\")||tds.get(8).text().contains("CHEMICAL")||tds.get(8).text().contains("SIGN")||tds.get(8).text().contains("CHEMICAL SIGN")||tds.get(5).text().contains("-")||tds.get(8).text().isEmpty()||tds.get(8).text().contains("/")||tds.get(8).text().contains("\\")||tds.get(8).text().contains("CHEMICAL")||tds.get(8).text().contains("chemical")||tds.get(8).text().matches("[0-9_-]+")||tds.get(8).text().contains("TIME")||tds.get(8).text().contains("HOURS")||tds.get(8).text().contains("MINS")||tds.get(8).text().contains("SHOT")||tds.get(8).text().contains("OLD STONE")) {
                
                
            }
            
            else {
                
                
                try {
                    
                
      BufferedReader buf = new BufferedReader(new FileReader(Files_Dirs.index_dir_X+"\\Prices.kady"));
      String line;
      String linebeforeequal;
      String lineafterequal;
      while ((line = buf.readLine()) != null) {
        
String string=tds.get(8).text().toString();
System.out.println(string);
linebeforeequal=line.substring(0,line.indexOf("=")-0);
System.out.println(linebeforeequal);
lineafterequal=line.substring(line.indexOf("=$") + 1 , line.length());
System.out.println(lineafterequal);
if (string.equals(linebeforeequal)) {

chelist.getItems().add(string);
pricelist.getItems().add(line.replace(linebeforeequal+"=$", ""));
//dily.getItems().add("1");

break;

    }
    else {
        
    }
          
     

          
//          String filtertext=tds.get(8).text().toString();
//          if (line.contains(filtertext)) {
//              chelist.getItems().add(filtertext);
//              pricelist.getItems().add(line.replace(filtertext+"=$", ""));
//              dily.getItems().add("1");
//          }
//          else { 
//          }
          
          
      } 
      buf.close();
      } catch (FileNotFoundException fileNotFoundException) {
    
      } catch (IOException iOException) {}
                
            
            try { 
                
String stringg = tds.get(8).text();
BufferedReader bufg = new BufferedReader(new FileReader(Files_Dirs.index_dir_X + "\\Dilution.kady"));
String lineg;
boolean found = false;
while ((lineg = bufg.readLine()) != null) {
String linebeforeequalg = lineg.substring(0, lineg.indexOf("=")).trim();  // Item
String lineafterequalg = lineg.substring(lineg.indexOf("=") + 1).trim();  // Dilution
if (stringg.equals(linebeforeequalg)) {
//double number3 = Double.parseDouble(lineafterequalg);
//dil.add(number3);
dily.getItems().add(lineafterequalg);
found = true;
break;
}
}
if (!found) {
//double number3 = Double.parseDouble("1.0");
dily.getItems().add("1");
}
bufg.close();
                
                
            }   
            
            
            catch (Exception m) {
                
            }
                
                
                
                   
            }
            
      
        }
        
        
    }
        
        }
        
     chename.setDisable(true);

          
          
          ///////////////////////////KADY////////////////////////////////////

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void dilutionnaction(ActionEvent event) throws IOException {
        
        ObservableList<String> obl=chelist.getItems();
        String itemmf;
        for (String itemm:obl) {
            
                try {
      BufferedReader buf = new BufferedReader(new FileReader(Files_Dirs.index_dir_X+"\\Dilution.kady"));
      String line;
      while ((line = buf.readLine()) != null) {
     
          if (line.contains(itemm)) 
              
              if (dilutionlist.getText().contains(line)) {
                  
              }
              else {
              dilutionlist.appendText(line+"\n");    
              }
              
            
         
          
      }
     // dilutionlist.getItems().add("1");
      buf.close();
      } catch (FileNotFoundException fileNotFoundException) {
    
      } catch (IOException iOException) {}
                
            
            ////////////////////////////////////////////////
            
            dilutionn.setDisable(true);
            
            
        }
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    @FXML
    void createnewrecipeaction(ActionEvent event) throws IOException {
        
     //   Desktop desk;
     //   desk=Desktop.getDesktop();
       // desk.open(new File (Files_Dirs.kamalandhany_pc));    

    }
    
    
    
    
    
    
    
    @FXML
    void waterrel(KeyEvent event) {
        
        String val=waterprice.getText();
        
        if (val.isEmpty()) {
            
            Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Write a price first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
            
        }
        
        else {
            
            double water=Double.parseDouble(sumofliters1.getText());
            double price=Double.parseDouble(waterprice.getText());
            double pricess=water*price;
            String pricesss=Double.toString(Math.floor(pricess));
            priceofwater.setText(pricesss+"   "+"EGP");
            
        }
      
        crop.setDisable(true);
       

    }
    
    
    
    
    
    
    @FXML
    void cropaction(ActionEvent event) {
        
        String val=waterprice.getText();
        
        if (val.isEmpty()) {
            
            Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Write a price first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
            
        }
        
        else {
            
            double water=Double.parseDouble(sumofliters1.getText());
            double price=Double.parseDouble(waterprice.getText());
            double pricess=water*price;
            String pricesss=Double.toString(Math.floor(pricess));
            priceofwater.setText(pricesss+"   "+"EGP");
            
        }
      
        crop.setDisable(true);
       

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void loadaction(ActionEvent event) {
        list.getItems().clear();
        
        String code = (String)this.webview.getEngine().executeScript("document.documentElement.outerHTML");
        
        if (!code.contains("table")) {
            
      Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Open a recipe first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
            
        }
        
        else {
            
             Document doc = Jsoup.parse(code);
        
        for (Element table : doc.select("table")) {
        for (Element row : table.select("tr")) {
            Elements tds = row.select("td");
            
            if (tds.get(4).text().isEmpty()||tds.get(4).text().contains("'")||tds.get(4).text().contains("DRYER")||tds.get(4).text().contains("LITER")||tds.get(4).text().contains("/")||tds.get(4).text().contains("\\")||tds.get(4).text().matches("[a-zA-Z_]+")) {}
            
            else {
                
                
                stageslist.getItems().add(tds.get(1).text());
                
                
                int it0=Integer.parseInt(tds.get(4).text());
                list.getItems().add(tds.get(4).text());
                int it=Integer.parseInt(sumofliters.getText());
                int nee=it0+it;
                
                double it00=Double.parseDouble(tds.get(4).text());
                double itt=Double.parseDouble(sumofliters.getText());
                double neee=it00+itt;
                
                double newnee=(it00+itt)/1000;
                sumofliters.setText(Integer.toString(nee));
                sumofliters1.setText(Double.toString(newnee));
               
            }
            
      
        }
        
        
    }
        
        }
        
     load.setDisable(true);

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void gettimeaction(ActionEvent event) throws IOException {
        
        ////////////////////////////////////////////////////////////////////////
        
        
         timelist.getItems().clear();
        
        String code = (String)this.webview.getEngine().executeScript("document.documentElement.outerHTML");
        
        if (!code.contains("table")) {
            
      Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Open a recipe first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
            
        }
        
        else {
            
             Document doc = Jsoup.parse(code);
        
        for (Element table : doc.select("table")) {
        for (Element row : table.select("tr")) {
            Elements tds = row.select("td");
            
            if (tds.get(2).text().isEmpty()||tds.get(2).text().contains("/")||tds.get(2).text().contains("\\")||tds.get(2).text().contains("SPIN")||tds.get(2).text().contains("spin")||tds.get(2).text().contains("TIME")||tds.get(2).text().contains("time")||tds.get(2).text().matches("[a-zA-Z_]+")||tds.get(2).text().contains("PRODUCTION")||tds.get(2).text().contains("RECIPE")||tds.get(2).text().contains("RECIPI")||tds.get(2).text().contains("DATE")||tds.get(2).text().contains("WASH")) {
                
            }
            
            else {
                
                
                double it0=Double.parseDouble(tds.get(2).text().replace(" CONT","").replace(" CONTROL","").replace(" Cont","").replace(" Control","").replace(" cont",""));
                timelist.getItems().add(tds.get(2).text().replace(" CONT","").replace(" CONTROL","").replace(" Cont","").replace(" Control","").replace(" cont","").replace(" CTRL","").replace(" CNTRL",""));
                double it=Double.parseDouble(min.getText());
                double nee=it0+it;
                min.setText(Double.toString(nee));
               
            }
            
      
        }
        
        
    }
            
        }
        
        double o=Double.parseDouble(min.getText());
        if (o>=60) {
            double hours=o/60;
        double res=Math.floor(hours);
        hour.setText(Double.toString(hours));
        
        }
        else {
            hour.setText("Less than an hour");
        }
        
     gettime.setDisable(true);
     
     ///////////////////////////////////////////////////

recipetime.setDisable(false);
loadremovestone.setDisable(false);
loadremoveproduct.setDisable(false);
temptime.setDisable(false);
extraction.setDisable(false);
chemicaldosage.setDisable(false);
fillemptank.setDisable(false);
allrecipetime.setDisable(false);
loadstone.setDisable(false);
removestone.setDisable(false);
cleaningstone.setDisable(false);

stonepath.setDisable(false);
loadproduct.setDisable(false);
removeproduct.setDisable(false);
temprature.setDisable(false);
filltank.setDisable(false);
emptytank.setDisable(false);
chemicaldosagefield.setDisable(false);
update.setDisable(false);
numoftemp.setDisable(false);
getalltime.setDisable(false);
gettempp.setDisable(false);




        
        //////////////////////////////////////////////////////////////////////// 
        
        
       
        
        watro.getItems().clear();
        
        String codeo = (String)this.webview.getEngine().executeScript("document.documentElement.outerHTML");
        
        if (!codeo.contains("table")) {
            
      Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Open a recipe first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
            
        }
        
        else {
            
             Document doc = Jsoup.parse(codeo);
        
        for (Element table : doc.select("table")) {
        for (Element row : table.select("tr")) {
            Elements tds = row.select("td");
            
            if (tds.get(4).text().isEmpty()||tds.get(4).text().contains("'")||tds.get(4).text().contains("DRYER")||tds.get(4).text().contains("LITER")||tds.get(4).text().matches("[a-zA-Z_]+")) {
                
                
            }
            
            else {
                
                
              
                watro.getItems().add(tds.get(4).text());
               
               
            }
            
      
        }
        
        
    }
        
        }
        
        
        
        
        
        
       ///////////////////////////////////////////////////////////////////////// 
        

    }
    
    
    
    
    
    
    
    
    
    
    
    
    

    
    
    @FXML
    void getcheaction(ActionEvent event) {
        
          
        ////////////////////////////////////////////////////////////////////////
        
        
         amounts.getItems().clear();
         
        
        String code = (String)this.webview.getEngine().executeScript("document.documentElement.outerHTML");
        
        if (!code.contains("table")) {
            
      Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Open a recipe first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
            
        }
        
        else {
            
             Document doc = Jsoup.parse(code);
        
        for (Element table : doc.select("table")) {
        for (Element row : table.select("tr")) {
            Elements tds = row.select("td");
            
            
String skip=tds.get(8).text();
if (skip.equals("OLD STONE")) {   
}
else {
            
            
            if (tds.get(5).text().isEmpty()||tds.get(5).text().contains("/")||tds.get(5).text().contains("\\")||tds.get(5).text().contains("OPERATPR")||tds.get(5).text().contains("OPERATOR")||tds.get(5).text().contains("AMOUNT")||tds.get(5).text().contains("AMT")||tds.get(5).text().contains("-")||tds.get(5).text().contains("DATE")||tds.get(5).text().contains("WASH")||tds.get(5).text().contains("WASH NAME")) {
                
            }
            
            
            
            else if (tds.get(6).text().contains("GR")||tds.get(6).text().contains("Gr")||tds.get(6).text().contains("gr")) {
                    
                    double am=(Double.parseDouble(tds.get(5).text().replace(",","."))/1000);
                    String amm=Double.toString(am);
                    if (amm.contains("E")) {
                        
                        BigDecimal bd = new BigDecimal(amm);
                        double val = bd.doubleValue();
                       //float al= BigDecimal.valueOf(am).floatValue();
                       amounts.getItems().add(Double.toString(val));
                       
                    }
                    else {
                        amounts.getItems().add(Double.toString(am));
                      //  dily.getItems().add("1");
                    }
                    
                    
                }
            
            else if (tds.get(6).text().contains("GARDAL")||tds.get(6).text().contains("GARDEL")
                        ||tds.get(6).text().contains("Gardal")||tds.get(6).text().contains("Gardel")||tds.get(6).text().contains("gardal")||tds.get(6).text().contains("gardel")) {
                    
               String sky=tds.get(8).text(); 
                if (sky.equals("FOAM")) {
double am=4/5;
amounts.getItems().add(Double.toString(am));  
}
else {
 double am=Double.parseDouble(tds.get(5).text().replace(",","."))*12;
                    amounts.getItems().add(Double.toString(am));   
}
                
                   
                    
                }
            
            
            
            else {
                
               
                
                    
                    amounts.getItems().add(tds.get(5).text());
                    
                
               
            }
            
        
        } 
            
            
      
        }
        
        
    }
            
        }
        
       
        
     getche.setDisable(true);

        
        
        ////////////////////////////////////////////////////////////////////////   

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
     @FXML
    void getche1action(ActionEvent event) {
        
          
        ////////////////////////////////////////////////////////////////////////
        
        
         
         units.getItems().clear();
        
        String code = (String)this.webview.getEngine().executeScript("document.documentElement.outerHTML");
        
        if (!code.contains("table")) {
            
      Notifications noti = Notifications.create();
      noti.title("Recipe Error");
      noti.text("Open a recipe first!.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
            
        }
        
        else {
            
             Document doc = Jsoup.parse(code);
        
        for (Element table : doc.select("table")) {
        for (Element row : table.select("tr")) {
            Elements tds = row.select("td");
            
            
            String skip=tds.get(8).text();
if (skip.equals("OLD STONE")) {   
}
else {
            
            if (tds.get(6).text().isEmpty()||tds.get(6).text().contains("/")||tds.get(6).text().contains("\\")||tds.get(6).text().contains("DATE")||tds.get(6).text().contains("WASH")||tds.get(6).text().contains("KG:")||tds.get(6).text().contains("KG :")||tds.get(6).text().contains("KG: ")||tds.get(6).text().contains("KG : ")||tds.get(6).text().contains("-")||tds.get(6).text().contains("PCS")||tds.get(6).text().contains("UNIT'S")||tds.get(6).text().contains("UNIT")||tds.get(6).text().contains("WASH NAME")) {
                
            }
            
            
            
            else {
             
                units.getItems().add(tds.get(6).text().replace("GR","KG").replace("Gr","KG").replace("gr","KG").replace("GARDAL","KG").replace("GARDEL","KG").replace("Gardal","KG")
                .replace("Gardel","KG").replace("gardal","KG").replace("gardel","KG").replace("GARDLE","KG"));
                     
            }
            
        }
            
            
        }
        
        
    }
            
        }
        
      getche1.setDisable(true);

        
        
        ////////////////////////////////////////////////////////////////////////   

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    

    @FXML
    void exitaction(ActionEvent event) {
        
        Platform.exit();
        recentfiles.getItems().clear();

    }

    
    
    
    
    
    
    
    
    
    
    
    
    

    @FXML
    void openarecipeaction(ActionEvent event) {
        
    //Opening Recipe File in HTML.
    
    FileChooser dialog = new FileChooser();
    //dialog.setInitialDirectory(new File (Files_Dirs.recipes_dir_W));
    dialog.setTitle("Kadysoft Ltd.");
    dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("HTML Files Only", new String[] { "*.html" }));
    File dialogResult = dialog.showOpenDialog(null);
    String filePath = dialogResult.getAbsolutePath().toString();
    URI uri = Paths.get(filePath).toAbsolutePath().toUri();
    this.webview.getEngine().load(uri.toString());
   //   crop.setVisible(true);
   //   load.setVisible(true);
    recentfiles.getItems().addAll(new MenuItem(filePath));
    openarecipe.setDisable(true);
    opennewrecipeadv.setDisable(true);
    waterpane.setDisable(false);
    timepane.setDisable(false);
    chemicalspane.setDisable(false);
    
      Notifications noti = Notifications.create();
      noti.title("Recipe Tips");
      noti.text("Welcome, Don't forget to remove the header of the recipe\n"
              + "اهلا بك لو سمحت متنساش تحذف مقدمة الرسيبي وتعدل قبل جلب البيانات");
      noti.hideAfter(Duration.seconds(10));
      noti.position(Pos.CENTER);
    //  noti.showInformation();

    }

   
    
    
    
    
    @FXML
    void calcbtn1action(ActionEvent event) {
        
        totallabell.setText("0");
        
        totallist.getSelectionModel().select(0);
        int ippp=0;
        while (ippp<totallist.getItems().size()) {
            
            totallist.getSelectionModel().select(ippp);
            
            
       String hl=totallist.getSelectionModel().getSelectedItem().toString();
       double km=Double.parseDouble(hl);
       double nb=Double.parseDouble(totallabell.getText());
       double xc=km+nb;
       String zx=Double.toString(xc);
       
       totallabell.setText(zx);
            
           
            
            ippp++;
            
        }
        
        
    }
    
     
    
    
    
    
    
    
    
    
    @FXML
    void calcbtnaction(ActionEvent event) {
        
        /////////////////////////////////////////////////////////////////
        
//        ObservableList<String> ite1=amounts.getItems();
//        ObservableList<String> ite2=dily.getItems();
//        ObservableList<String> ite3=pricelist.getItems();
      
totallist.getItems().clear();

       amounts.getSelectionModel().select(0);
       dily.getSelectionModel().select(0);
       pricelist.getSelectionModel().select(0);
       
       int ipp=0;
       
       while (ipp<amounts.getItems().size()) {
       amounts.getSelectionModel().select(ipp);
       dily.getSelectionModel().select(ipp);
       pricelist.getSelectionModel().select(ipp);
           
       String c1=amounts.getSelectionModel().getSelectedItem().toString();
       String c2=dily.getSelectionModel().getSelectedItem().toString();
       String c3=pricelist.getSelectionModel().getSelectedItem().toString();
       
       double x1=Double.parseDouble(c1);
       double x2=Double.parseDouble(c2);
       double x3=Double.parseDouble(c3);
       double res=(x1/x2)*x3;
       
       String result=Double.toString(res);
       totallist.getItems().add(result);
       
       
       ipp++;
       
           
       }
    
        
        /////////////////////////////////////////////////////////////////
        
        //Texts
//       String amt=amountlabel.getText();
//       String dilt=dilutionfield.getText();
//       String prit=pricelabel.getText();
//       //Ints
//       double amd=Double.parseDouble(amt);
//       double dild=Double.parseDouble(dilt);
//       double prid=Double.parseDouble(prit);
//       
//       double ecu=(amd/dild)*prid;
//       String result=Double.toString(ecu);
//       
//       totallist.getItems().add(result);
//       
//       dilutionfield.setText("1");
//       amountlabel.setText("0");
//       pricelabel.setText("0");
       

    }
    
    
    
    
    
    
    
    @FXML
    void getgarmentaction(ActionEvent event) {
        
     String za=pcs.getText();
     String ml=totallabell.getText();
     
     double pi=Double.parseDouble(za);
     double fg=Double.parseDouble(ml);
     
     double sa=fg/pi;
     
     String mj=Double.toString(sa);
     
     onegarment.setText(mj);
       

    }
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void mouseaction(MouseEvent event) {
        
//       String hl=totallist.getSelectionModel().getSelectedItem().toString();
//       double km=Double.parseDouble(hl);
//       
//       double nb=Double.parseDouble(totallabell.getText());
//       double xc=km+nb;
//       String zx=Double.toString(xc);
//       
//       totallabell.setText(zx);
       

    }
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void relaction(KeyEvent event) {
        
//    KeyCode keycode = event.getCode();
//    if (keycode == KeyCode.ENTER) {
//       String hl=totallist.getSelectionModel().getSelectedItem().toString();
//       double km=Double.parseDouble(hl);
//       
//       double nb=Double.parseDouble(totallabell.getText());
//       double xc=km+nb;
//       String zx=Double.toString(xc);
//       
//       totallabell.setText(zx);
    
   // }
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void amountclicked(MouseEvent event) {
        
       String ite=amounts.getSelectionModel().getSelectedItem().toString();
       amountlabel.setText(ite);

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void pricesclicked(MouseEvent event) {
        
//       String ite=pricelist.getSelectionModel().getSelectedItem().toString();
//       pricelabel.setText(ite);

    }
    
    
    
    
    
    @FXML
    void printPilotDirectory(ActionEvent event) throws FileNotFoundException, UnsupportedEncodingException, IOException, InterruptedException {
        
        
          
      
    
                            
    
      File op = new File(klll);
      
      
      if (!klll.contains(".ks")||!klll.contains(".ks")) {
          
          //Noti
      Notifications noti = Notifications.create();
      noti.title("Error");
      noti.text("Please Choose One Recipe First.");
      noti.position(Pos.CENTER);
      noti.hideAfter(Duration.seconds(3));
      noti.showError();
      }
      
      else {
         
          
    InputStream inputinstream=new FileInputStream(klll);
    BufferedReader bi=new BufferedReader (new InputStreamReader (inputinstream,"UTF-8"));
    
    
    OutputStream instreamm=new FileOutputStream("C:\\Editor\\index.html");
    PrintWriter pwe = new PrintWriter(new OutputStreamWriter (instreamm,"UTF-8"));
    pwe.append("<html lang=\"ar\">\n<head><title>Kadysoft Ltd - Ahmed Elkady.</title>"
            + ""
            
            + "<style>\n" +
"        body {\n" +
"            user-select: none;\n" +
"            -webkit-user-select: none;\n" +
"            -moz-user-select: none;\n" +
"            -ms-user-select: none;\n" +
"        }\n" +
"    </style>"
            
          +"<script>\n" +
"        document.addEventListener('dragstart', function(event) {\n" +
"            event.preventDefault();\n" +
"        });\n" +
"\n" +
"        document.addEventListener('drop', function(event) {\n" +
"            event.preventDefault();\n" +
"        });\n" +
"\n" +
"        document.addEventListener('contextmenu', function(event) {\n" +
"            event.preventDefault();\n" +
"        });\n" +
"    </script>"  
            
            
            + "<script>\n" +
"  \n" +
"  window.addEventListener(`contextmenu`, (e) => {\n" +
"    e.preventDefault();\n" +
"});\n" +
"  \n" +
"  </script>"
            + ""
            + "\n<meta charset=\"UTF-8\"/>\n<meta name=\"viewport\" content=\"width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0\"/>\n\t\t<meta http-equiv=\"X-UA-Compatible\" content=\"ie=edge\" />"
            + ""
            + "<script>\n" +
"            \n" +
"            document.addEventListener('keydown', event => {\n" +
"  console.log(`User pressed: ${event.key}`);\n" +
"  event.preventDefault();\n" +
"  return false;\n" +
"});\n" +
"            \n" +
"            </script>"
            
            
         +"<script>\n" +
"        document.addEventListener('keydown', function (event) {\n" +
"            // Disable specific keys or key combinations\n" +
"            event.preventDefault();\n" +
"        });\n" +
"    </script>"   
            
            
            + ""
            + "\n\t\t<title></title>\n\t\t<link rel=\"stylesheet\" href=\"./app.css\" />\n\t\t<link rel=\"stylesheet\" href=\"./build/jodit.min.css\" />\n\t\t<script src=\"./build/jodit.js\"></script>\n\t</head>\n\t<body>\n\t\t<style>\n\t\t\t#box {\n\t\t\t\tpadding: 100px;\n\t\t\t\tmargin: 20px;\n\t\t\t\tposition: relative;\n\t\t\t\theight: 500px;\n\t\t\t}\n\n\t\t\t@media (max-width: 480px) {\n\t\t\t\t#box {\n\t\t\t\t\tpadding: 0;\n\t\t\t\t}\n\t\t\t}\n\t\t</style>\n\t\t<div id=\"box\">\n\t\t\t<textarea id=\"editor\">\n\n\n\n\n");
    String line;
    while ((line = bi.readLine()) != null)  
    pwe.append(line
            
            
       .replace("ﬦ","A")
       .replace("ﬧ","B")
       .replace("ﬨ","C")
       .replace("﬩","D")
       .replace("שׁ","E")    
       .replace("שׂ","F")        
       .replace("שּׁ","G")         
       .replace("שּׂ","H")         
       .replace("אַ","I")         
       .replace("אָ","J")         
       .replace("אּ","K")         
       .replace("בּ","L")         
       .replace("גּ","M")         
       .replace("דּ","N")         
       .replace("הּ","O")         
       .replace("וּ","P")         
       .replace("זּ","Q")         
       .replace("טּ","R")         
       .replace("יּ","S")         
       .replace("ךּ","T")         
       .replace("כּ","U")         
       .replace("לּ","V")
       .replace("מּ","W")         
       .replace("נּ","X")         
       .replace("סּ","Y")         
       .replace("ףּ","Z")         
       .replace("פּ","0")         
       .replace("צּ","1")         
       .replace("קּ","2")         
       .replace("רּ","3")         
       .replace("שּ","4")         
       .replace("תּ","5")         
       .replace("וֹ","6")         
       .replace("בֿ","7")         
       .replace("כֿ","8")
       .replace("פֿ","9")
       .replace("&NBSP;","")
            
            + "\n");   
    pwe.append("\n\n\n</textarea>\n\t\t</div>\n\t\t<script>\n\t\t\tconst editor = Jodit.make('#editor' ,{\n\t\t\t\tuploader: {\n\t\t\t\t\t\n\t\t\t\t},\n\t\t\t\tfilebrowser: {\n\t\t\t\t\tajax: {\n\t\t\t\t\t\t\n\t\t\t\t\t}\n\t\t\t\t}\n\t\t\t});\n\t\t</script>\n\t</body>\n</html>"); 
    pwe.close();
    bi.close();
    Desktop desk = Desktop.getDesktop();
    desk.open(new File("C:\\Editor\\index.html")); 
    
    Thread.sleep(4000);
    
    File ggf=new File ("C:\\Editor\\index.html");
    PrintWriter pl=new PrintWriter(new FileWriter(ggf));
    pl.println("Powered By Kadysoft");
    pl.close();
    
      
          
          
      }
      
         
        
        
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
 @FXML
void waterreportaction(ActionEvent event) throws IOException {
    //////////////////////////// Start Report //////////////////////////////

    Date currentDate = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    String dateString = sdf.format(currentDate);
    String fileDate = dateString.replace("/", "_");
    String repname = "Water_Report_Of_" + roroname + "_" + fileDate;
    String reppath = System.getProperty("user.home") + "\\Desktop";

    FileChooser dialog = new FileChooser();
    dialog.setInitialDirectory(new File(reppath));
    dialog.setInitialFileName(repname);
    dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
    File dialogResult = dialog.showSaveDialog(null);
    if (dialogResult == null) return;

    String filePath = dialogResult.getAbsolutePath();

    try {
        com.itextpdf.text.Document document = new com.itextpdf.text.Document(PageSize.A4, 30, 30, 20, 30);
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        BaseColor primaryColor = new BaseColor(0, 102, 204);
        BaseColor headerColor = new BaseColor(0, 83, 166);
        BaseColor lightRow = new BaseColor(240, 248, 255);
        BaseColor textGray = new BaseColor(80, 80, 80);

        // لوجو صغير
        try {
            Image logo = Image.getInstance(Files_Dirs.index_dir_X + "\\tandc.png");
            logo.scaleToFit(130, 130);
            logo.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            document.add(logo);
        } catch (Exception ignored) {}

        // عنوان فخم لكن مضغوط
        Paragraph title = new Paragraph("Water Consumption Report", FontFactory.getFont(FontFactory.TIMES_BOLD, 20, primaryColor));
        title.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        title.setSpacingAfter(6);
        document.add(title);

        Paragraph subtitle = new Paragraph("Recipe: " + roroname, FontFactory.getFont(FontFactory.TIMES_BOLD, 16, textGray));
        subtitle.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        subtitle.setSpacingAfter(8);
        document.add(subtitle);

        Paragraph datePara = new Paragraph("Report Date: " + dateString, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
        datePara.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        datePara.setSpacingAfter(12);
        document.add(datePara);

        // جدول المياه - خط صغير ومضغوط
        PdfPTable table = new PdfPTable(3);
        table.setWidthPercentage(95);
        table.setWidths(new float[]{10f, 50f, 40f});
        table.setSpacingAfter(10);

        Font headerFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 11, BaseColor.WHITE);
        Font bodyFont = FontFactory.getFont(FontFactory.TIMES_ROMAN, 10);

        String[] headers = {"Stage", "Stage Name", "Water (Liters)"};
        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setBackgroundColor(headerColor);
            cell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            cell.setVerticalAlignment(com.itextpdf.text.Element.ALIGN_MIDDLE);
            cell.setPadding(6);
            table.addCell(cell);
        }

        int stageNo = 1;
        for (int i = 0; i < list.getItems().size(); i++) {
            BaseColor rowColor = (stageNo % 2 == 0) ? lightRow : BaseColor.WHITE;

            PdfPCell noCell = new PdfPCell(new Phrase(String.valueOf(stageNo++), bodyFont));
            noCell.setBackgroundColor(rowColor);
            noCell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            noCell.setPadding(6);
            table.addCell(noCell);

            PdfPCell nameCell = new PdfPCell(new Phrase(stageslist.getItems().get(i).toString(), bodyFont));
            nameCell.setBackgroundColor(rowColor);
            nameCell.setPadding(6);
            table.addCell(nameCell);

            PdfPCell qtyCell = new PdfPCell(new Phrase(list.getItems().get(i).toString() + " Lt.", bodyFont));
            qtyCell.setBackgroundColor(rowColor);
            qtyCell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            qtyCell.setPadding(6);
            table.addCell(qtyCell);
        }
        document.add(table);

        // قسم الملخص - كروت مضغوطة
        PdfPTable summaryTable = new PdfPTable(2);
        summaryTable.setWidthPercentage(85);
        summaryTable.setWidths(new float[]{60f, 40f});
        summaryTable.setSpacingAfter(10);

        Font labelFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 11, primaryColor);
        Font valueFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 12, headerColor);

        String[][] summaryData = {
            {"Total Water (Liters)", sumofliters.getText() + " Lt."},
            {"Total Water (M³)", sumofliters1.getText() + " M³"},
            {"Price per M³", waterprice.getText() + " EGP"},
            {"Total Water Cost", priceofwater.getText() + " EGP"}
        };

        for (String[] row : summaryData) {
            PdfPCell labelCell = new PdfPCell(new Phrase(row[0], labelFont));
            labelCell.setBackgroundColor(new BaseColor(250, 250, 250));
            labelCell.setPadding(8);
            labelCell.setBorder(Rectangle.NO_BORDER);
            summaryTable.addCell(labelCell);

            PdfPCell valueCell = new PdfPCell(new Phrase(row[1], valueFont));
            valueCell.setBackgroundColor(new BaseColor(230, 240, 255));
            valueCell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            valueCell.setPadding(8);
            valueCell.setBorder(Rectangle.NO_BORDER);
            summaryTable.addCell(valueCell);
        }
        document.add(summaryTable);

        // ملاحظات - اختيارية ومضغوطة
        JFXTextArea notesArea = new JFXTextArea();
        notesArea.setPromptText("اكتب ملاحظات إضافية (اختياري)...");
        notesArea.setMinSize(500, 150);

        Alert notesAlert = new Alert(Alert.AlertType.CONFIRMATION);
        notesAlert.setTitle("إضافة ملاحظات؟");
        notesAlert.setHeaderText(null);
        notesAlert.setGraphic(notesArea);
        notesAlert.getDialogPane().getStylesheets().add(getClass().getResource("cupertino-light.css").toExternalForm());
        notesAlert.showAndWait();

        String notes = notesArea.getText().trim();
        if (!notes.isEmpty()) {
            Paragraph notesTitle = new Paragraph("Notes:", FontFactory.getFont(FontFactory.TIMES_BOLD, 11, primaryColor));
            notesTitle.setSpacingAfter(4);
            document.add(notesTitle);

            Paragraph notesPara = new Paragraph(notes, FontFactory.getFont(FontFactory.COURIER, 10, textGray));
            notesPara.setSpacingAfter(10);
            document.add(notesPara);
        }

        // تذييل صغير
        Paragraph footer = new Paragraph("Generated on " + dateString, FontFactory.getFont(FontFactory.TIMES_ROMAN, 9, BaseColor.LIGHT_GRAY));
        footer.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        document.add(footer);

        document.close();

        Alert success = new Alert(Alert.AlertType.INFORMATION);
        success.setTitle("تم بنجاح");
        success.setHeaderText("تم إنشاء تقرير المياه");
        success.setContentText("التقرير محفوظ على سطح المكتب في صفحة واحدة.");
        success.getDialogPane().getStylesheets().add(getClass().getResource("cupertino-light.css").toExternalForm());
        success.showAndWait();

        Desktop.getDesktop().open(new File(filePath));

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "خطأ في إنشاء التقرير: " + e.getMessage());
    }

    //////////////////////////// End Report //////////////////////////////
}
    
    
    
    
    
    
    
    
    
    
    
    
    
@FXML
void timereportaction(ActionEvent event) throws IOException {
    //////////////////////////// Start Report //////////////////////////////

    Date currentDate = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    String dateString = sdf.format(currentDate);
    String fileDate = dateString.replace("/", "_");
    String repname = "Time_Report_" + fileDate;
    String reppath = System.getProperty("user.home") + "\\Desktop";

    FileChooser dialog = new FileChooser();
    dialog.setInitialDirectory(new File(reppath));
    dialog.setInitialFileName(repname);
    dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
    File dialogResult = dialog.showSaveDialog(null);
    if (dialogResult == null) return;

    String filePath = dialogResult.getAbsolutePath();

    try {
        com.itextpdf.text.Document document = new com.itextpdf.text.Document(PageSize.A4, 30, 30, 20, 30);
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        BaseColor primaryColor = new BaseColor(0, 102, 204);
        BaseColor headerColor = new BaseColor(0, 83, 166);
        BaseColor accentColor = new BaseColor(0, 150, 136);
        BaseColor lightRow = new BaseColor(240, 248, 255);
        BaseColor textGray = new BaseColor(70, 70, 70);

        // لوجو
        try {
            Image logo = Image.getInstance(Files_Dirs.index_dir_X + "\\tandc.png");
            logo.scaleToFit(130, 130);
            logo.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            document.add(logo);
        } catch (Exception ignored) {}

        // إدخال اسم الوصفة
        JFXTextField recipeField = new JFXTextField();
        recipeField.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
        recipeField.setPromptText("Click To Add Recipe Name ....");
        recipeField.setMinWidth(400);

        Alert recipeAlert = new Alert(Alert.AlertType.INFORMATION);
        recipeAlert.setTitle("Add Recipe Name!");
        recipeAlert.setGraphic(recipeField);
        recipeAlert.getDialogPane().getStylesheets().add(
                getClass().getResource("cupertino-light.css").toExternalForm());
        recipeAlert.showAndWait();

        String recipeName = recipeField.getText().trim();
        if (recipeName.isEmpty()) recipeName = "غير محدد";

        // عنوان
        Paragraph title = new Paragraph("Time Analysis Report", FontFactory.getFont(FontFactory.TIMES_BOLD, 20, primaryColor));
        title.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        title.setSpacingAfter(6);
        document.add(title);

        Paragraph subtitle = new Paragraph("For Recipe: " + recipeName, FontFactory.getFont(FontFactory.TIMES_BOLD, 16, textGray));
        subtitle.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        subtitle.setSpacingAfter(10);
        document.add(subtitle);

        Paragraph datePara = new Paragraph("Report Date: " + dateString, FontFactory.getFont(FontFactory.TIMES_ROMAN, 11));
        datePara.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        datePara.setSpacingAfter(12);
        document.add(datePara);

        // جدول المراحل
        PdfPTable stagesTable = new PdfPTable(2);
        stagesTable.setWidthPercentage(90);
        stagesTable.setWidths(new float[]{15f, 85f});
        stagesTable.setSpacingAfter(10);

        Font headerFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 11, BaseColor.WHITE);
        Font bodyFont = FontFactory.getFont(FontFactory.TIMES_ROMAN, 10);

        PdfPCell h1 = new PdfPCell(new Phrase("Stage No.", headerFont));
        h1.setBackgroundColor(headerColor);
        h1.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        h1.setPadding(6);
        stagesTable.addCell(h1);

        PdfPCell h2 = new PdfPCell(new Phrase("Duration (Minutes)", headerFont));
        h2.setBackgroundColor(headerColor);
        h2.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        h2.setPadding(6);
        stagesTable.addCell(h2);

        int stageNo = 1;
        for (int i = 0; i < timelist.getItems().size(); i++) {
            BaseColor rowColor = (stageNo % 2 == 0) ? lightRow : BaseColor.WHITE;

            PdfPCell noCell = new PdfPCell(new Phrase(String.valueOf(stageNo++), bodyFont));
            noCell.setBackgroundColor(rowColor);
            noCell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            noCell.setPadding(6);
            stagesTable.addCell(noCell);

            PdfPCell timeCell = new PdfPCell(new Phrase(timelist.getItems().get(i).toString() + " Minutes", bodyFont));
            timeCell.setBackgroundColor(rowColor);
            timeCell.setPadding(6);
            stagesTable.addCell(timeCell);
        }
        document.add(stagesTable);

        // جدول التفاصيل الإضافية
        PdfPTable detailsTable = new PdfPTable(8);
        detailsTable.setWidthPercentage(100);
        detailsTable.setWidths(new float[]{12.5f, 12.5f, 12.5f, 12.5f, 12.5f, 12.5f, 12.5f, 12.5f});
        detailsTable.setSpacingAfter(10);

        String[] detailHeaders = {"Stone Path", "Recipe Time", "Load/Remove Stone", "Load/Remove Product",
                                  "Temp Time", "Extraction", "Chemical Dosage", "Fill/Empty Tank"};
        for (String h : detailHeaders) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setBackgroundColor(headerColor);
            cell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            cell.setPadding(5);
            detailsTable.addCell(cell);
        }

        String[] values = {stonepath.getText(), recipetime.getText(), loadremovestone.getText(), loadremoveproduct.getText(),
                           temptime.getText(), extraction.getText(), chemicaldosage.getText(), fillemptank.getText()};
        for (String v : values) {
            PdfPCell cell = new PdfPCell(new Phrase(v, bodyFont));
            cell.setBackgroundColor(new BaseColor(245, 250, 255));
            cell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            cell.setPadding(5);
            detailsTable.addCell(cell);
        }
        document.add(detailsTable);

        // الملخص النهائي زي القديم
        document.add(new Paragraph("-------------------------------"));
        document.add(new Paragraph("Recipe Time In Minutes: " + min.getText() + " Minutes.", FontFactory.getFont(FontFactory.TIMES_BOLD, 11, accentColor)));
        document.add(new Paragraph("Recipe Time In Hours: " + hour.getText() + " Hours.", FontFactory.getFont(FontFactory.TIMES_BOLD, 11, accentColor)));
        document.add(new Paragraph("-------------------------------"));
        document.add(new Paragraph("Total Of Time In Minutes: " + allrecipetime.getText() + " Minutes.", FontFactory.getFont(FontFactory.TIMES_BOLD, 12, primaryColor)));
        document.add(new Paragraph("Total Of Time In Hours: " + allrecipetime1.getText() + " Hours.", FontFactory.getFont(FontFactory.TIMES_BOLD, 12, primaryColor)));
        document.add(new Paragraph("-------------------------------"));

        // الملاحظات - رجعتها زي القديم
        JFXTextArea notesArea = new JFXTextArea();
        notesArea.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
        notesArea.setPromptText("Click To Add Some Notes .... ");
        notesArea.setMinSize(500.0D, 200.0D);

        Alert notesAlert = new Alert(Alert.AlertType.INFORMATION);
        notesAlert.setTitle("Add Notes?");
        notesAlert.setGraphic(notesArea);
        notesAlert.getDialogPane().getStylesheets().add(
                getClass().getResource("cupertino-light.css").toExternalForm());
        notesAlert.showAndWait();

        String notes = notesArea.getText().trim();
        if (!notes.isEmpty()) {
            document.add(new Paragraph("Additional Notes:", FontFactory.getFont(FontFactory.TIMES_BOLD, 11, primaryColor)));
            document.add(new Paragraph(notes, FontFactory.getFont(FontFactory.COURIER, 10, textGray)));
        }

        document.close();

        Alert success = new Alert(Alert.AlertType.CONFIRMATION);
        success.setTitle("Info");
        success.setHeaderText("Info!");
        success.setContentText("Time Report was generated successfully");
        success.getDialogPane().getStylesheets().add(
                getClass().getResource("cupertino-light.css").toExternalForm());
        success.showAndWait();

        Desktop.getDesktop().open(new File(filePath));

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, e);
    }

    //////////////////////////// End Report //////////////////////////////
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
void chereportaction(ActionEvent event) throws IOException {
    //////////////////////////// Start Report //////////////////////////////

    Date currentDate = new Date();
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    String dateString = sdf.format(currentDate);
    String fileDate = dateString.replace("/", "_");
    String repname = "Chemicals_Report_" + fileDate;
    String reppath = System.getProperty("user.home") + "\\Desktop";

    FileChooser dialog = new FileChooser();
    dialog.setInitialDirectory(new File(reppath));
    dialog.setInitialFileName(repname);
    dialog.getExtensionFilters().add(new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
    File dialogResult = dialog.showSaveDialog(null);
    if (dialogResult == null) return;

    String filePath = dialogResult.getAbsolutePath();

    try {
        com.itextpdf.text.Document document = new com.itextpdf.text.Document(PageSize.A4, 30, 30, 20, 30);
        PdfWriter.getInstance(document, new FileOutputStream(filePath));
        document.open();

        BaseColor primaryColor = new BaseColor(0, 102, 204);
        BaseColor headerColor = new BaseColor(0, 83, 166);
        BaseColor lightRow = new BaseColor(240, 248, 255);
        BaseColor textGray = new BaseColor(70, 70, 70);

        // لوجو
        try {
            Image logo = Image.getInstance(Files_Dirs.index_dir_X + "\\tandc.png");
            logo.scaleToFit(130, 130);
            logo.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            document.add(logo);
        } catch (Exception ignored) {}

        // إدخال اسم الوصفة
        JFXTextField recipeField = new JFXTextField();
        recipeField.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
        recipeField.setPromptText("Click To Add Recipe Name ....");
        recipeField.setMinWidth(400);

        Alert recipeAlert = new Alert(Alert.AlertType.INFORMATION);
        recipeAlert.setTitle("Add Recipe Name!");
        recipeAlert.setGraphic(recipeField);
        recipeAlert.getDialogPane().getStylesheets().add(
                getClass().getResource("cupertino-light.css").toExternalForm());
        recipeAlert.showAndWait();

        String recipeName = recipeField.getText().trim();
        if (recipeName.isEmpty()) recipeName = "غير محدد";

        // عنوان
        Paragraph title = new Paragraph("Chemicals Report", FontFactory.getFont(FontFactory.TIMES_BOLD, 20, primaryColor));
        title.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        title.setSpacingAfter(6);
        document.add(title);

        Paragraph subtitle = new Paragraph("For " + recipeName + " Recipe", FontFactory.getFont(FontFactory.TIMES_BOLD, 16, textGray));
        subtitle.setAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
        subtitle.setSpacingAfter(12);
        document.add(subtitle);

        // جدول الكيماويات
        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{8f, 11f, 10f, 11f, 12f, 13f, 35f});
        table.setSpacingAfter(10);

        Font headerFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 10, BaseColor.WHITE);
        Font bodyFont = FontFactory.getFont(FontFactory.TIMES_ROMAN, 9);

        String[] headers = {"Stage", "Amount", "Unit", "Dilution", "Price", "Total Price", "Chemical Name"};
        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h, headerFont));
            cell.setBackgroundColor(headerColor);
            cell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER);
            cell.setPadding(5);
            table.addCell(cell);
        }

        int stageNo = 1;
        for (int i = 0; i < amounts.getItems().size(); i++) {
            BaseColor rowColor = (stageNo % 2 == 0) ? lightRow : BaseColor.WHITE;

            table.addCell(new PdfPCell(new Phrase(String.valueOf(stageNo++), bodyFont)) {{setBackgroundColor(rowColor); setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER); setPadding(5);}});
            table.addCell(new PdfPCell(new Phrase(amounts.getItems().get(i).toString(), bodyFont)) {{setBackgroundColor(rowColor); setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER); setPadding(5);}});
            table.addCell(new PdfPCell(new Phrase(units.getItems().get(i).toString(), bodyFont)) {{setBackgroundColor(rowColor); setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER); setPadding(5);}});
            table.addCell(new PdfPCell(new Phrase(dily.getItems().get(i).toString(), bodyFont)) {{setBackgroundColor(rowColor); setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER); setPadding(5);}});
            table.addCell(new PdfPCell(new Phrase(pricelist.getItems().get(i).toString(), bodyFont)) {{setBackgroundColor(rowColor); setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER); setPadding(5);}});
            table.addCell(new PdfPCell(new Phrase(totallist.getItems().get(i).toString(), bodyFont)) {{setBackgroundColor(rowColor); setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_CENTER); setPadding(5);}});
            table.addCell(new PdfPCell(new Phrase(chelist.getItems().get(i).toString(), bodyFont)) {{setBackgroundColor(rowColor); setPadding(5);}});
        }
        document.add(table);

        // الملخص النهائي زي الكود الأول بالضبط
        document.add(new Paragraph("-------------------------------"));
        document.add(new Paragraph("Total Of Prices: " + totallabell.getText() + " $(USD).", FontFactory.getFont(FontFactory.TIMES_BOLD, 11, primaryColor)));
        document.add(new Paragraph("Sum Of Garments: " + pcs.getText() + " PCS.", FontFactory.getFont(FontFactory.TIMES_BOLD, 11, primaryColor)));
        document.add(new Paragraph("One Garment Price: " + onegarment.getText() + " $(USD).", FontFactory.getFont(FontFactory.TIMES_BOLD, 11, primaryColor)));
        document.add(new Paragraph("--------------------------------------------------------------------------------------------"));

        // الملاحظات - رجعتها زي القديم
        JFXTextArea notesArea = new JFXTextArea();
        notesArea.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
        notesArea.setPromptText("Click To Add Some Notes .... ");
        notesArea.setMinSize(500.0D, 200.0D);

        Alert notesAlert = new Alert(Alert.AlertType.INFORMATION);
        notesAlert.setTitle("Add Notes?");
        notesAlert.setGraphic(notesArea);
        notesAlert.getDialogPane().getStylesheets().add(
                getClass().getResource("cupertino-light.css").toExternalForm());
        notesAlert.showAndWait();

        String notes = notesArea.getText().trim();
        if (!notes.isEmpty()) {
            document.add(new Paragraph(notes, FontFactory.getFont(FontFactory.COURIER_BOLD, 10)));
        }

        document.close();

        Alert success = new Alert(Alert.AlertType.CONFIRMATION);
        success.setTitle("Info");
        success.setHeaderText("Info!");
        success.setContentText("Report was generated successfully");
        success.getDialogPane().getStylesheets().add(
                getClass().getResource("cupertino-light.css").toExternalForm());
        success.showAndWait();

        Desktop.getDesktop().open(new File(filePath));

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, e);
    }

    //////////////////////////// End Report //////////////////////////////
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void updateaction(ActionEvent event) {
        
      /////////////////////////////////////////////////////
      recipetime.setText(min.getText());
      chemicaldosage.setText(chemicaldosagefield.getText());
      loadremoveproduct.setText(Double.toString(Double.parseDouble(loadproduct.getText())+Double.parseDouble(removeproduct.getText())));
      loadremovestone.setText(Double.toString(Double.parseDouble(loadstone.getText())+Double.parseDouble(removestone.getText())));
      temptime.setText(Double.toString(Double.parseDouble(numoftemp.getText())*Double.parseDouble(temprature.getText())));
      double mn=watro.getItems().size();
      double vb=Double.parseDouble(filltank.getText())+Double.parseDouble(emptytank.getText());
      double hj=mn*vb;
      fillemptank.setText(Double.toString(hj));
      
      
      /////////////////////////////////////////////////////

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void getalltimeaction(ActionEvent event) {
        
        allrecipetime.setText("0");
        allrecipetime1.setText("0");
        
        double f1=Double.parseDouble(stonepath.getText());
        double f2=Double.parseDouble(recipetime.getText());
        double f3=Double.parseDouble(loadremovestone.getText());
        double f4=Double.parseDouble(loadremoveproduct.getText());
        double f5=Double.parseDouble(temptime.getText());
        double f6=Double.parseDouble(extraction.getText());
        double f7=Double.parseDouble(chemicaldosage.getText());
        double f8=Double.parseDouble(fillemptank.getText());
        
        double sumy=f1+f2+f3+f4+f5+f6+f7+f8;
        
        allrecipetime.setText(Double.toString(Math.floor(sumy)));
        double hoho=sumy/60.0;
        
        allrecipetime1.setText(Double.toString(hoho));
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void spacebaraction(KeyEvent event) {
        
        
     //   calcbtn.fire();
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void stonepathaction(KeyEvent event) {
        
      /////////////////////////////////////////////////////
      
      double d1=Double.parseDouble(stonepath.getText());
      
      if (d1==0.0) {
          loadstone.setText("0.0");
          removestone.setText("0.0");
          cleaningstone.setText("0.0");
          extraction.setText("10.0");
          
          double dos1=Double.parseDouble(loadstone.getText());
          double dos2=Double.parseDouble(removestone.getText());
          double dos3=dos1+dos2;
          loadremovestone.setText(Double.toString(dos3));
          
      }
      else if (d1==1.0){
          loadstone.setText("5.5");
          removestone.setText("4.15");
          cleaningstone.setText("15");
          extraction.setText("20");
          
          double dos1=Double.parseDouble(loadstone.getText());
          double dos2=Double.parseDouble(removestone.getText());
          double dos3=dos1+dos2;
          loadremovestone.setText(Double.toString(dos3));
          
      }
      
      
      else if (d1==2.0){
          
          loadstone.setText("16.5");
          removestone.setText("8.3");
          cleaningstone.setText("20");
          extraction.setText("20");
          
          double dos1=Double.parseDouble(loadstone.getText());
          double dos2=Double.parseDouble(removestone.getText());
          double dos3=dos1+dos2;
          loadremovestone.setText(Double.toString(dos3));
          
          
      }
      
      
      else {
          double v=Double.parseDouble(stonepath.getText());
          double v1=v*4.15;
          double v2=15+((v-1)*1.5);
          loadstone.setText(Double.toString(v2));
          removestone.setText(Double.toString(v1));
          cleaningstone.setText("0");
          extraction.setText("20");
          
          double dos1=Double.parseDouble(loadstone.getText());
          double dos2=Double.parseDouble(removestone.getText());
          double dos3=dos1+dos2;
          loadremovestone.setText(Double.toString(dos3));
          
      }
      
      /////////////////////////////////////////////////////
      
      update.fire();
      getalltime.fire();

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void savetodbaction(ActionEvent event) throws IOException {
        
      JFXTextField grr = new JFXTextField();
      grr.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
      grr.setLabelFloat(true);
      grr.setPromptText("Click To Add Wash Name .... ");
      grr.setMinSize(200.0D, 25.0D);
      Alert aloo = new Alert(Alert.AlertType.INFORMATION);
      aloo.setTitle("Add Wash Name!");
      aloo.setGraphic((Node)grr);
      aloo.setResizable(false);
      aloo.showAndWait();
      ///////////////////////////////////////////////
      JFXTextField gr = new JFXTextField();
      gr.setStyle("-fx-font-size:15;-fx-font-weight:bold;");
      gr.setLabelFloat(true);
      gr.setPromptText("Click To Add Washing Type .... ");
      gr.setMinSize(200.0D, 25.0D);
      Alert alo = new Alert(Alert.AlertType.INFORMATION);
      alo.setTitle("Add Washing Type!");
      alo.setGraphic((Node)gr);
      alo.setResizable(false);
      alo.showAndWait();
      
      
      if (grr.getText().isEmpty()||gr.getText().isEmpty()) {
          
          /////////////////////////////////////////////////////////////
          
      Notifications noti = Notifications.create();
      noti.title("Fatal Error");
      noti.text("We can't continue, fields are empty, please try again!");
      noti.hideAfter(Duration.seconds(2));
      noti.position(Pos.CENTER);
      noti.showError();
          
          
          
          /////////////////////////////////////////////////////////////
          
      }
      
      
      else {
          
            ////////////////////////////////////////////////
            Date currentDate = GregorianCalendar.getInstance().getTime();
            DateFormat df = DateFormat.getDateInstance();
            String dateString = df.format(currentDate);
            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            String timeString = sdf.format(d);
            String value0 = timeString;
      ////////////////////////////////////////////////
      String washname,washingtype,minutes,hours,waterm3,waterpricee,chemicalstotalprice,pcss,onegarmentpricee;
      washname=grr.getText();
      washingtype=gr.getText();
      minutes=allrecipetime.getText();
      double a1=Double.parseDouble(minutes);
      double a2=a1/60;
      hours=Double.toString(a2);
      waterm3=sumofliters1.getText();
      waterpricee=priceofwater.getText();
      chemicalstotalprice=totallabell.getText();
      pcss=pcs.getText();
      onegarmentpricee=onegarment.getText();
      
      ////////////////DB//////////////////
      

        try {

            String sql ="insert into RecipeData (Date,Washing_Name,Washing_Type,Minutes,Hours,Water_In_M3,Water_Price,Chemicals_TotalPrice,PCS,One_Garment_Price) values (?,?,?,?,?,?,?,?,?,?) ";

            pst=conn.prepareStatement(sql);
            pst.setString(1,value0);
            pst.setString(2,washname);
            pst.setString(3,washingtype);
            pst.setString(4,minutes);
            pst.setString(5,hours);
            pst.setString(6,waterm3);
            pst.setString(7,waterpricee);
            pst.setString(8,chemicalstotalprice);
            pst.setString(9,pcss);
            pst.setString(10,onegarmentpricee);

            pst.execute();
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setTitle("Successful Saving!");
            al.setHeaderText("Save");
            al.setContentText("Data Saved Successfully");
            al.setResizable(false);
            al.show();

        }
        catch (Exception e)

        {
            JOptionPane.showMessageDialog(null,e);
        }
        finally {

            try{
                rs.close();
                pst.close();

            }
            catch(Exception e){

            }
        }
        
   
          
          
      }
      
    
        

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void displaydataaction(ActionEvent event) throws IOException {
        
    Stage kady = new Stage();
    Parent root = FXMLLoader.<Parent>load(getClass().getResource("DisplayData.fxml"));
    Scene scene = new Scene(root);
    kady.setTitle("Display Data ...");
    kady.centerOnScreen();
    kady.setResizable(false);
    kady.centerOnScreen();
    kady.setScene(scene);
    kady.show();

    }
    
    
    
    
    
    
    @FXML
    void lodokey(KeyEvent event) {
        
        double aq1=Double.parseDouble(loadproduct.getText());
        double aq2=Double.parseDouble(removeproduct.getText());
        double aq3=aq1+aq2;
        loadremoveproduct.setText(Double.toString(aq3));
        
    }
    
    
    
    
    @FXML
    void removokey(KeyEvent event) {
        
        double aq1=Double.parseDouble(loadproduct.getText());
        double aq2=Double.parseDouble(removeproduct.getText());
        double aq3=aq1+aq2;
        loadremoveproduct.setText(Double.toString(aq3));
        
    }
    
    
    
    
    
    
    @FXML
    void gettemppaction(ActionEvent event) {
        
      /////////////////////////////////////////////////////
      
       //////////////////////Set Temp Over//////////////////
      
       tempover.getItems().clear();
        
        String code = (String)this.webview.getEngine().executeScript("document.documentElement.outerHTML");
        
        if (!code.contains("table")) {
            
            
        }
        
        else {
            
             Document doc = Jsoup.parse(code);
        
        for (Element table : doc.select("table")) {
        for (Element row : table.select("tr")) {
            Elements tds = row.select("td");
            
            if (tds.get(3).text().isEmpty()||tds.get(3).text().contains("/")||tds.get(3).text().contains("\\")||tds.get(3).text().isEmpty()||tds.get(3).text().contains("TEMP")||tds.get(3).text().contains("OPERATOR")||tds.get(3).text().contains("temp")||tds.get(3).text().contains("operator")||tds.get(3).text().matches("[a-zA-Z_ _&_.]+")) {
                
            }
            
            
            
            
            else {
                                String tempo=tds.get(3).text();
                                String pattern = "[a-zA-Z_ _&_.]+";
                                tempo = tempo.replaceAll(pattern, "");
                                if (tempo.matches("[0-9]+")) {
                                int cvd=Integer.parseInt(tempo); 
                                if (cvd>30) { 
                                    
                                
                                
                                 tempover.getItems().add(tempo);
                                
                                }
                                else {}}else {}}
            
            
            
//            else {
//             
//                String fg=tds.get(3).text();
//                int fgh=Integer.parseInt(fg);
//                if (fgh>30) {
//                    tempover.getItems().add(fg);
//                }
//                
//                     
//            }
            
         
        }
        
        
    }
           
        }
        
        numoftemp.setText(Integer.toString(tempover.getItems().size()));
        gettempp.setDisable(true);
      
      /////////////////////////////////////////////////////

      
      /////////////////////////////////////////////////////

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void fullreportaction(ActionEvent event) throws IOException {
        
      /////////////////////////////////////////////////////
      
      if (amounts.isDisabled()||amounts.getItems().isEmpty()) {
      Notifications noti = Notifications.create();
      noti.title("Fatal Error");
      noti.text("You must choose recipe first or get data to save.");
      noti.hideAfter(Duration.seconds(3));
      noti.position(Pos.CENTER);
      noti.showError();
      }
      
      
      
       else {
       aero.clear();
       aero.appendText("<table style=\"width: 100%;\" class=\"fr-alternate-rows\">\n" +
"	<tbody>");
       int ipp=0;  
       while (ipp<amounts.getItems().size()) {
       amounts.getSelectionModel().select(ipp);
       units.getSelectionModel().select(ipp);
       chelist.getSelectionModel().select(ipp);     
       String c1=amounts.getSelectionModel().getSelectedItem().toString();
       String c2=units.getSelectionModel().getSelectedItem().toString();
       String c3=chelist.getSelectionModel().getSelectedItem().toString();  
       aero.appendText("<tr>\n" +
"			<td style=\"width: 33.3333%; text-align: center; vertical-align: middle; background-color: rgb(247, 218, 100);\"><strong>"+c1+"</strong>\n" +
"				<br>\n" +
"			</td>\n" +
"			<td style=\"width: 33.3333%; text-align: center; vertical-align: middle; background-color: rgb(247, 218, 100);\"><strong>"+c2+"</strong>\n" +
"				<br>\n" +
"			</td>\n" +
"			<td style=\"width: 33.3333%; text-align: center; vertical-align: middle; background-color: rgb(247, 218, 100);\"><strong>"+c3+"</strong>\n" +
"				<br>\n" +
"			</td>\n" +
"		</tr>");
       ipp++;
      }
       aero.appendText("</tbody>\n" +
"</table>");
       File fgh=new File (System.getProperty("user.home")+"\\Desktop\\Chemicals_Info.html");
       fgh.createNewFile();
       PrintWriter pw=new PrintWriter (new FileWriter (fgh));
       pw.print(aero.getText()); 
       pw.close();
       
       
       
       
       Desktop d=Desktop.getDesktop();
       d.open(fgh);
       
       }
    
      
      /////////////////////////////////////////////////////

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void deleteelementaction(ActionEvent event) {
        
      int io=totallist.getSelectionModel().getSelectedIndex();
      totallist.getItems().remove(io);

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void dilyaction(MouseEvent event) {
        
      String ite=dily.getSelectionModel().getSelectedItem().toString();
      dilutionfield.setText(ite);

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void cleartotalaction(ActionEvent event) {
        
      totallabell.setText("0");

    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    @FXML
    void opennewrecipeadvaction(ActionEvent event) throws FileNotFoundException, IOException {
        
        ///////////////Clear All////////////////////
        updatecalcs.setVisible(false);
        
        
        ////////////////////////////////////////////
        
        
    FileChooser fcho = new FileChooser();
    //String go = Files_Dirs.recipes_dir_W;
    //fcho.setInitialDirectory(new File(go));
    fcho.getExtensionFilters().add(new FileChooser.ExtensionFilter("Kadysoft Files", new String[] { "*.ks" }));
    fcho.getExtensionFilters().add(new FileChooser.ExtensionFilter("Html Files", new String[] { "*.html" }));
    
    fcho.setTitle("Kady Choose");
    File f = fcho.showOpenDialog((Window)null);
    roroname=f.getName().replaceAll(".ks", "");
    String pathy = f.getAbsolutePath().toString();
   // BufferedReader buf = new BufferedReader(new FileReader(pathy));
   
   klll=pathy;
    
    InputStream inputinstream=new FileInputStream(pathy);
    BufferedReader buf=new BufferedReader (new InputStreamReader (inputinstream,"UTF-8"));
    
//    PrintWriter pw = new PrintWriter(new FileWriter("D:\\Editor\\index.html"));
//    pw.append("<html lang=\"ar\">\n<head>\n<meta charset=\"UTF-8\"/>\n<meta name=\"viewport\" content=\"width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0\"/>\n\t\t<meta http-equiv=\"X-UA-Compatible\" content=\"ie=edge\" />\n\t\t<title></title>\n\t\t<link rel=\"stylesheet\" href=\"./app.css\" />\n\t\t<link rel=\"stylesheet\" href=\"./build/jodit.min.css\" />\n\t\t<script src=\"./build/jodit.js\"></script>\n\t</head>\n\t<body>\n\t\t<style>\n\t\t\t#box {\n\t\t\t\tpadding: 100px;\n\t\t\t\tmargin: 20px;\n\t\t\t\tposition: relative;\n\t\t\t\theight: 500px;\n\t\t\t}\n\n\t\t\t@media (max-width: 480px) {\n\t\t\t\t#box {\n\t\t\t\t\tpadding: 0;\n\t\t\t\t}\n\t\t\t}\n\t\t</style>\n\t\t<div id=\"box\">\n\t\t\t<textarea id=\"editor\">\n\n\n\n\n");
//    String line;
//    while ((line = buf.readLine()) != null)  
//      pw.append(line + "\n"); 
//     
//    pw.append("\n\n\n</textarea>\n\t\t</div>\n\t\t<script>\n\t\t\tconst editor = Jodit.make('#editor' ,{\n\t\t\t\tuploader: {\n\t\t\t\t\t\n\t\t\t\t},\n\t\t\t\tfilebrowser: {\n\t\t\t\t\tajax: {\n\t\t\t\t\t\t\n\t\t\t\t\t}\n\t\t\t\t}\n\t\t\t});\n\t\t</script>\n\t</body>\n</html>");
//    pw.close();
//    buf.close();
//    
//    URI uri = Paths.get("D:\\Editor\\index.html").toAbsolutePath().toUri();
//    this.webview.getEngine().load(uri.toString());


OutputStream instreamm=new FileOutputStream("D:\\Editor\\wysiwyg\\html\\popular\\full.html");
PrintWriter pw = new PrintWriter(new OutputStreamWriter (instreamm,"UTF-8"));

//PrintWriter pw = new PrintWriter(new FileWriter("D:\\Editor\\wysiwyg\\html\\popular\\full.html"));

    pw.append("<!DOCTYPE html>\n" +
"<html lang=\"ar\">\n" +
"\n" 
            
            
       
            + "<style>\n" +
"        body {\n" +
"            user-select: none;\n" +
"            -webkit-user-select: none;\n" +
"            -moz-user-select: none;\n" +
"            -ms-user-select: none;\n" +
"        }\n" +
"    </style>"
            
          +"<script>\n" +
"        document.addEventListener('dragstart', function(event) {\n" +
"            event.preventDefault();\n" +
"        });\n" +
"\n" +
"        document.addEventListener('drop', function(event) {\n" +
"            event.preventDefault();\n" +
"        });\n" +
"\n" +
"        document.addEventListener('contextmenu', function(event) {\n" +
"            event.preventDefault();\n" +
"        });\n" +
"    </script>"  
            
            + "<script>\n" +
"  \n" +
"  window.addEventListener(`contextmenu`, (e) => {\n" +
"    e.preventDefault();\n" +
"});\n" +
"  \n" +
"  </script>"
             + ""
            + "\n<meta charset=\"UTF-8\"/>\n<meta name=\"viewport\" content=\"width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0\"/>\n\t\t<meta http-equiv=\"X-UA-Compatible\" content=\"ie=edge\" />"
            + ""
            + "<script>\n" +
"            \n" +
"            document.addEventListener('keydown', event => {\n" +
"  console.log(`User pressed: ${event.key}`);\n" +
"  event.preventDefault();\n" +
"  return false;\n" +
"});\n" +
"            \n" +
"            </script>"
            
       +"<script>\n" +
"        document.addEventListener('keydown', function (event) {\n" +
"            // Disable specific keys or key combinations\n" +
"            event.preventDefault();\n" +
"        });\n" +
"    </script>"     
            
            +       
            
            
"<head>\n" +
"\n" +
"  <meta charset=\"utf-8\">\n" +
"  <meta name=\"viewport\" content=\"width=device-width, height=device-height, initial-scale=1.0, maximum-scale=1.0\" />\n" +
"  <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.4.0/css/font-awesome.min.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/froala_editor.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/froala_style.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/code_view.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/draggable.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/colors.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/emoticons.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/image_manager.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/image.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/line_breaker.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/table.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/char_counter.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/video.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/fullscreen.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/file.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/quick_insert.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/help.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/third_party/spell_checker.css\">\n" +
"  <link rel=\"stylesheet\" href=\"../../css/plugins/special_characters.css\">\n" +
"  <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/codemirror/5.3.0/codemirror.min.css\">\n" +
"\n" +
"  <style>\n" +
"    body {\n" +
"      text-align: center;\n" +
"    }\n" +
"\n" +
"    div#editor {\n" +
"      width: 81%;\n" +
"      margin: auto;\n" +
"      text-align: left;\n" +
"    }\n" +
"\n" +
"    .ss {\n" +
"      background-color: red;\n" +
"    }\n" +
"  </style>\n" +
"</head>\n" +
"\n" +
"<body>\n" +
"  <div id=\"editor\">\n" +
"    <div id='edit' style=\"margin-top: 30px;\">\n" +
"      \n" +
"	  \n" +
"	  ");
    String line;
    while ((line = buf.readLine()) != null)  
    pw.append(line.replace("ﬦ","A")
       .replace("ﬧ","B")
       .replace("ﬨ","C")
       .replace("﬩","D")
       .replace("שׁ","E")    
       .replace("שׂ","F")        
       .replace("שּׁ","G")         
       .replace("שּׂ","H")         
       .replace("אַ","I")         
       .replace("אָ","J")         
       .replace("אּ","K")         
       .replace("בּ","L")         
       .replace("גּ","M")         
       .replace("דּ","N")         
       .replace("הּ","O")         
       .replace("וּ","P")         
       .replace("זּ","Q")         
       .replace("טּ","R")         
       .replace("יּ","S")         
       .replace("ךּ","T")         
       .replace("כּ","U")         
       .replace("לּ","V")
       .replace("מּ","W")         
       .replace("נּ","X")         
       .replace("סּ","Y")         
       .replace("ףּ","Z")         
       .replace("פּ","0")         
       .replace("צּ","1")         
       .replace("קּ","2")         
       .replace("רּ","3")         
       .replace("שּ","4")         
       .replace("תּ","5")         
       .replace("וֹ","6")         
       .replace("בֿ","7")         
       .replace("כֿ","8")
       .replace("פֿ","9")
       .replace("&NBSP;","") + "\n"); 
    pw.append(" \n" +
"	  \n" +
"	  \n" +
"    </div>\n" +
"\n" +
"   \n" +
"  <script type=\"text/javascript\"\n" +
"    src=\"https://cdnjs.cloudflare.com/ajax/libs/codemirror/5.3.0/codemirror.min.js\"></script>\n" +
"  <script type=\"text/javascript\"\n" +
"    src=\"https://cdnjs.cloudflare.com/ajax/libs/codemirror/5.3.0/mode/xml/xml.min.js\"></script>\n" +
"    <script type=\"text/javascript\" src=\"https://cdnjs.cloudflare.com/ajax/libs/dompurify/2.2.7/purify.min.js\"></script>\n" +
"\n" +
"  <script type=\"text/javascript\" src=\"../../js/froala_editor.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/align.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/char_counter.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/code_beautifier.min.js\"></script>\n" +

"  <script type=\"text/javascript\" src=\"../../js/plugins/colors.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/draggable.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/emoticons.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/entities.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/file.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/font_size.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/font_family.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/fullscreen.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/image.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/image_manager.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/line_breaker.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/inline_style.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/link.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/lists.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/paragraph_format.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/paragraph_style.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/quick_insert.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/quote.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/table.min.js\"></script>\n" +

"  <script type=\"text/javascript\" src=\"../../js/plugins/url.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/video.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/help.min.js\"></script>\n" +

"  <script type=\"text/javascript\" src=\"../../js/third_party/spell_checker.min.js\"></script>\n" +
"  <script type=\"text/javascript\" src=\"../../js/plugins/special_characters.min.js\"></script>\n" +

"\n" +
"  <script>\n" +
"    (function () {\n" +
"      new FroalaEditor(\"#edit\")\n" +
"    })()\n" +
"  </script>\n" +
"</body>\n" +
"\n" +
"</html>");
    pw.close();
    buf.close();
    URI uri = Paths.get("D:\\Editor\\wysiwyg\\html\\popular\\full.html").toAbsolutePath().toUri();
    this.webview.getEngine().load(uri.toString());
    
    
    
   //   crop.setVisible(true);
   //   load.setVisible(true);
    recentfiles.getItems().addAll(new MenuItem(pathy));
    openarecipe.setDisable(true);
    //opennewrecipeadv.setDisable(true);
    waterpane.setDisable(false);
    timepane.setDisable(false);
    chemicalspane.setDisable(false);
    updatecalcs.setVisible(true);
    
      Notifications noti = Notifications.create();
      noti.title("Recipe Tips");
      noti.text("Welcome, Don't forget to remove the header of the recipe\n"
              + "اهلا بك لو سمحت متنساش تحذف مقدمة الرسيبي وتعدل قبل جلب البيانات لو واجهت اي مشكلة");
      noti.hideAfter(Duration.seconds(5));
      noti.position(Pos.CENTER);
      noti.showInformation();
      
      savetodb.setDisable(false);
      
       
      
       /////////////For Water/////////////////
        sumofliters.setText("0");
        sumofliters1.setText("0");
        priceofwater.clear();
        list.getItems().clear();
        stageslist.getItems().clear();
        load.setDisable(false);
        crop.setDisable(false);
        ///////////////////////////////////////
     
        /////////////For Time/////////////////
        stonepath.clear();
        recipetime.setText("0");
        loadremovestone.setText("0");
        loadremoveproduct.setText("0");
        temptime.setText("0");
        extraction.setText("0");
        chemicaldosage.setText("0");
        fillemptank.setText("0");
        numoftemp.setText("0");
        allrecipetime.setText("0");
        allrecipetime1.setText("0");
        min.setText("0");
        hour.setText("0");
        gettempp.setDisable(false);
        gettime.setDisable(false);
        getalltime.setDisable(false);
        update.setDisable(false);
        timelist.getItems().clear();
        tempover.getItems().clear();
        loadstone.setText("0");
        removestone.setText("0");
        cleaningstone.setText("0");
        loadproduct.setText("2.45");
        removeproduct.setText("0.5");
        temprature.setText("1.5");
        filltank.setText("1.5");
        emptytank.setText("3.55");
        chemicaldosagefield.setText("6.3");
        loadremoveproduct.setText("2.95");
        ///////////////////////////////////////
        
        /////////////For Chemicals/////////////
        getche.setDisable(false);
        getche1.setDisable(false);
        chename.setDisable(false);
        dilutionn.setDisable(false);
        amounts.getItems().clear();
        dily.getItems().clear();
        pricelist.getItems().clear();
        chelist.getItems().clear();
        units.getItems().clear();
        totallist.getItems().clear();
        pcs.setText("0");
        dilutionlist.clear();
        totallabell.setText("0");
        onegarment.setText("0");
        ///////////////////////////////////////
        
        
      
      
      
     
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
      
     
        this.conn = db.java_db();
        amounts.setCellFactory(TextFieldListCell.forListView());
        pricelist.setCellFactory(TextFieldListCell.forListView());
        dily.setCellFactory(TextFieldListCell.forListView());
        
        
        
    }    
    
}
