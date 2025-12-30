import java.util.LinkedList;

public class StudentList {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();
        list.add("Dog");
        list.add("Cat");
        list.addFirst("Lion");
        list.addLast("Tiger");
        System.out.println(list);


    }

}
