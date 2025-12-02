
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ahmed.elkady
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    
    
    
    
    public static void main(String[] args) throws FileNotFoundException, IOException {
     
        String string="DISPERSE";
//        
//     //   System.out.println(string.substring(string.indexOf("=") + 1 , string.length()));  //After it/
//        
//        System.out.println(string.substring(0,string.indexOf("=")-0));  //Before it/
//        


BufferedReader buf=new BufferedReader (new FileReader ("D:\\Dictionary.txt"));
String line;
String linebeforeequal;
String lineafterequal;
while ((line=buf.readLine())!=null) {
    
    linebeforeequal=line.substring(0,line.indexOf("=")-0);
    lineafterequal=line.substring(line.indexOf("=") + 1 , line.length());
    
    if (string.equals(lineafterequal)) {
        System.out.println(linebeforeequal);
        break;
    }
    else {
        
    }
    
}
buf.close();



        
    }
    
}
