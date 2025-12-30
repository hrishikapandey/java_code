package Map;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;

public class Learnmap {
    public static void main(String[] args) {
        Map <String,Integer> numbers = new TreeMap<>();
        numbers.put("One",1);
        numbers.put("Two",2);
        numbers.put("Three",3);
        numbers.put("Four",4);
        numbers.put("Five",5);
        System.out.println("Map: " + numbers);
//        if(!numbers.containsKey("Two")){
//            numbers.put("Two",22);
//        }
        System.out.println("After updating, Map: " + numbers);

        for(Map.Entry<String, Integer> e: numbers.entrySet()){
            System.out.println(e.getKey() + " : " + e.getValue());
        }


    }
}
