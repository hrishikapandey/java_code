package Collection;
import java.util.*;
    import java.io.*;

import java.util.ArrayList;

public class IterateUsingEnhancedForLoop {
    public static void main(String[] args) {
//        List<String> list = new ArrayList<String>();
//        list.add("geeks");
//        list.add("for");
//        list.add("geeks");
//
//        for(String element : list){
//            System.out.println(element);
//        }


       List<String> list = new ArrayList<>();
       list.add("geeks");
         list.add("for");
            list.add("geeks");

            Iterator<String> iterator = list.iterator();
            while(iterator.hasNext()){
                String element = iterator.next();
                System.out.println(element);
            }


    }
}
