import java.io.FileWriter;
import java.io.IOException;
public class filewrite {  
public static void main(String[] args) {
    try{
        FileWriter fwrite = new FileWriter("myfile22.txt");
        fwrite.write("Hello \n HOw are you\n");
        fwrite.write("My name is Sahil address loni \n");
        fwrite.write("iAm in MIT ADT\n");
        fwrite.close();
        System.out.println("File Has been printed..........");
    }
    catch(IOException e){
        System.out.println("An error oucc");
        e.printStackTrace();
    }
}
}
