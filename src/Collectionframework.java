import java.util.*;
import java.io.*;


public class Collectionframework {
    public static void main(String[] args) {
        int arr[] = new int[] {5, 2, 8, 1, 3};
        Vector<Integer> v = new Vector();
        Hashtable<Integer,String> h = new Hashtable();

        v.addElement(1);
        v.addElement(2);

        h.put(1,"Apple");
        h.put(2,"Banana");

        System.out.println(arr[0]);
        System.out.println(v.elementAt(0));
        System.out.println(h.get(1));
        System.out.println(arr);
    }
}
