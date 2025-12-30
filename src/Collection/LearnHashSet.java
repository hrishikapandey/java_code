package Collection;
import java.util.LinkedHashSet;
import java.util.Set;


import java.util.HashSet;
import java.util.TreeSet;

public class LearnHashSet {
    public static void main(String[] args) {
        //Set<Integer> set = new LinkedHashSet<>();
//
//        Set<Integer> set = new TreeSet<>();
//        set.add(10);
//        set.add(20);
//        set.add(30);
//        set.add(20);
//        set.add(40);
//        set.add(50);
//        set.add(10);
//        set.add(2);
//
//
//        // Duplicate, will not be added
//        System.out.println("HashSet: " + set);
//
//        set.remove(50);
//        System.out.println("After removing 50, HashSet: " + set);
//
//
//        set.contains(21);
//
//        System.out.println("Does set contain 21? " + set.contains(21));

  Set<Student> studentSet = new HashSet<>();
  studentSet.add(new Student("Alice", 1));
  studentSet.add(new Student("Bob", 2));
  studentSet.add(new Student("henry", 3)); // Duplicate based on overridden equals and
        System.out.println(studentSet);

















    }
}
