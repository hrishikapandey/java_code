package Collection;
import java.util.ArrayList;
import java.util.LinkedList;

public class Conversion {
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Cherry");
         //conversion

       LinkedList<String> linkedList = new LinkedList<>(arrayList);


        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);
    }
}
