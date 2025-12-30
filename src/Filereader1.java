import java.io.*;


public class Filereader1 {
    public static void main(String[] args) {
        try{
            FileReader fileReader = new FileReader("D:\\java_practice\\src\\Filereader1.java");
            File f = new File("D:\\java_practice\\src\\Filereader1.java");
            if(f.exists()){
                System.out.println("The file exists");
            }else{
                System.out.println("The file does not exist");
            }
            System.out.println("Reading using array : \n");
            int i ;
            while((i=fileReader.read()) != -1){
                System.out.print((char)i);
            }
//            System.out.println("Reading using array : \n");
//            char[] charArray = new char[10];
//            fileReader.read(charArray);
//            System.out.println(charArray);
//            fileReader.close();
        }catch(Exception e){
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

}
