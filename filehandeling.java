import java.io.File;
import java.io.IOException;

public class filehandeling {
    public static void main(String[] args) {
       try {
        File Obj = new File("myfile22.txt");
        if(Obj.createNewFile()){
            System.out.println("file created "+  Obj.getName());
            System.out.println(Obj.getAbsolutePath());
            System.out.println(Obj.length());

        }else{
            System.out.println("file already exist");
        }

        }catch(IOException e){
            System.out.println("An error has Occure");
            e.printStackTrace();
        }
    }

    
}
