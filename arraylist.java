
import java.util.*;

public class arraylist {

    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        for (int i = 1; i < 5; i++) {
            a.add(i);
        }
        System.out.println(a);
        a.remove(3);
        System.out.println(a);
        for (int i = 1; i < a.size(); i++) 
            System.out.println(a.get(i) + " ");
        }

    }

