
import java.util.Scanner;
class Student {
    String name;
    String city;
    int age;

    void addData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        name = sc.nextLine();

        System.out.print("Enter city: ");
        city = sc.nextLine();

        System.out.print("Enter age: ");
        age = sc.nextInt();
    }

    void printData() {
        System.out.println("Name: " + name);
        System.out.println("City: " + city);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        System.out.println("Enter details for Student 1:");
        s1.addData();
        System.out.println("Details of Student 1:");
        s1.printData();

        System.out.println("Enter the details of Student 2:");
        s1.addData();
        System.out.println("Details of Student 2:");
        s1.printData();
	}
}