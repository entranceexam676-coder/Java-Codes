import java.util.*;
public class iteratusingiterator {
    public static void main(String[] args) {
        List<String>list= new ArrayList<>();
        
        list.add("Sahil");
        list.add("Napahde");
        list.add("false");
        Iterator<String>it = list.iterator();

        while(it.hasNext()){
            String element = it.next();
            System.out.println(element);
        }

    }
}
