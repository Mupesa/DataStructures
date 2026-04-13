import java.io.File;
import java.io.IOException;

public class javafilecreator {
    public static void main(String[]args)
    {
        try{

            File myObj = new File("\\file2.txt");  //creating file object
            if(myObj.createNewFile())
                System.out.print("File created"+ myObj.getName()) ;
                else
                    System.out.print("File Exists");
        }
            catch(IOException e) {
                System.out.println("Something went wrong");
            }
    }
}
