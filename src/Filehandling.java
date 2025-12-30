import java.io.*;
import java.io.IOException;
import java.util.*;





public class Filehandling {
//    public static void main(String[] args) throws IOException{
//        FileInputStream fis = new FileInputStream("Java.bin");
//        int i;
//        while((i=fis.read()) != -1){
//            System.out.println((char) i);
//        }
//        fis.close();
//
//    }

















public static void main(String[] args) throws IOException {
//    FileOutputStream fos = new FileOutputStream("Java.bin");
//    String msg = "Hello Java";
//    fos.write(msg.getBytes());
//    fos.close();
//    System.out.println("Successfully written");
    Scanner scn = new Scanner(System.in);
    //String path = scn.nextLine();
    try(FileWriter writer = new FileWriter("Java.txt")){
        String str = "Hello Geeks!\nWelcome to GeeksforGeeks.";
        writer.write(str);
        System.out.println("Data written to the file successfully");
    }
    catch(IOException e){
        System.out.println("An error occurred: " + e.getMessage());
    }



}
}
