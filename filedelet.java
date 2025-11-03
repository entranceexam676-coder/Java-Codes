import java.io.File;
public class filedelet {
    public static void main(String[] args) {
        File obj = new File("myfile22.txt");
        if (obj.delete()){
System.out.println("The deleted file is "+obj.getName());
        }else{
            System.out.println("fail to delting the file");
        }
    }

}
