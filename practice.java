import java.util.Scanner;
public class practice {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int num;
    System.out.println("enter Your age");
    num =sc.nextInt();

    if(num >=18  && num <=100){
        System.out.println("You are eligible");
    }else if (num<18 && num >0) {
        System.out.println("You are Not Eligible");
    }else{
        System.out.println("Invalid Entry");
    }

}
}
