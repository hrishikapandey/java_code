public class Exceptionalhandling {
    public static int divide(int a, int b)  {
        return a / b;
    }
    public static void main(String[] args) throws ArithmeticException {
//        int n = 10;
//        int m = 0;
//
//        try{
//            int ans = n/m;
//            System.out.println("Answer is" + ans);
//        } catch(ArithmeticException e){
//            System.out.println("You cannot divide a number by zero");
//        }

//        int [] arr = {1,2,3,4,5};
//        try{
//            System.out.println(arr[7]);
//        }catch(ArrayIndexOutOfBoundsException e){
//            System.out.println("Array index is out of bounds" + e);
//        }
//        finally{
//            System.out.println("The try-catch block is finished");
//        }
//        System.out.println("Program continues...");
//Throw Throws
//        int numarator = 1;
//        int denominator = 0;
//        if(denominator == 0){
//            throw new ArithmeticException("Cannot divide by zero");
//        }else {
//            System.out.println(numarator/denominator);
//        }
//        System.out.println(divide(10,0));

        try {
            int[] arr = new int[5];
            arr[10] = 50;
        } catch (ArithmeticException e) {
            System.out.println("Math error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array error");
        }

    }
}
