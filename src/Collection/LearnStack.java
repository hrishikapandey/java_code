package Collection;

import java.util.Stack;

public class LearnStack {
    public static void main(String[] args) {
        Stack<String> animals = new Stack<>();
        animals.push("Dog");
        animals.push("Cat");
        animals.push("Elephant");
        System.out.println("Stack: " + animals);
        System.out.println("Top element: " + animals.peek());
        System.out.println("Popped element: " + animals.pop());
        animals.push("Lion");
        System.out.println("Stack after pop and push: " + animals);
        System.out.println("Is stack empty? " + animals.isEmpty());
        System.out.println("Position of 'Dog' from top: " + animals.search("Dog"));
    }
}
