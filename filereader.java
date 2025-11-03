import java.io.FileReader;
import java.io.FileWriter;
public class filereader {
public static void main(String[] args) {
    try{
        FileReader fRead = new FileReader("myfile22.txt");
        int i;
        System.out.println("file content");
        while((i=fRead.read()) != -1)
        System.out.print((char)i);
        fRead.close();
    }catch(Exception e){
        e.printStackTrace();

    }finally{
        System.out.println("file read complet");
    }
}
}
