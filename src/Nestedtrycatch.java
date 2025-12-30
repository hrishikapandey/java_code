//public class Nestedtrycatch {
//    public static void main(String[] args) {
////
////        try {
////            System.out.println("Outer try block");
////
////            try {
////                int a = 10 / 0;  // ArithmeticException
////            } catch (ArithmeticException e) {
////                System.out.println("Inner catch block: " + e);
////            }
////
////            String str = null;
////            System.out.println(str.length()); // NullPointerException
////
////        } catch (NullPointerException e) {
////            System.out.println("Outer catch block: " + e);
////        }
//    }
//}


public class Nestedtrycatch {
    static void method() throws Exception {
        throw new Exception("Error occurred");
    }

    public static void main(String[] args) throws Exception {
        method();
    }
}