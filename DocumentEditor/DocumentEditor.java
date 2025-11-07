import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
//bad class
class DocumentEditor{
     
     private ArrayList<String> documentElement=new ArrayList<>();
     private String renderedDocument="";
     
     //methods;
     public void addText(String text){
         documentElement.add(text);
     }
     public void addImage(String imagePath){
          documentElement.add(imagePath);
     }

      // Render method
    public String renderDocument() {
        if (renderedDocument.isEmpty()) {
            StringBuilder result = new StringBuilder();

            for (String element : documentElement) {
                if (element.length() > 4 && 
                   (element.endsWith(".jpg") || element.endsWith(".png"))) {
                    result.append("[Image: ").append(element).append("]\n");
                } else {
                    result.append(element).append("\n");
                }
            }

            renderedDocument = result.toString();
        }
        return renderedDocument;
    }
    
    public void saveToFile(){
        try(BufferedWriter write=new BufferedWriter(new FileWriter("document.txt"))){
            write.write(renderDocument());
            System.out.println("Document saved to document.txt");
        }catch(IOException e){
           System.out.println("Error: Unable to open file for writing");
        }
    }

    public static void main(String[] args) {
       DocumentEditor editor =new DocumentEditor();
       editor.addText("hello world");
       editor.addImage("picture.jpg");
       editor.addText("this is document editor");
          System.out.println(editor.renderDocument());
          editor.saveToFile();
           
 }
};

