
import java.io.BufferedWriter;
import java.io.FileWriter;



public class FileHandler{
    public static void main(String[] args) {

        // File Read Use Buffer


        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("data.txt"));

            String line = bufferedReader.readLine();
            while(line != null){
                System.out.println(line);
                line = bufferedReader.readLine();
            }

            bufferedReader.close();

        } catch (Exception e) {
            System.out.println("An error occurred: "+ e.getMessage());
        }

         // File Read

        try {
           FileReader fileReader = new FileReader("data.txt");
           System.out.print((char)fileReader.read());
           System.out.println((char)fileReader.read());

       } catch (Exception e) {

        System.out.println("Error: "+ e.getMessage());
       }

      // File Read 

       try {
        FileReader fileReader = new FileReader("data.txt");

        int character = fileReader.read();

        while(character != -1){
            char ch = (char)character;
            System.out.print(ch);
            character = fileReader.read();

        }

          fileReader.close();
          
      } catch (Exception e) {

        System.out.println("Find the Error: "+ e.getMessage());
      }

     // File Write

     try {
        FileWriter fileWriter = new FileWriter("Output.txt");
        fileWriter.write("Hello world.");
        fileWriter.write("\nWelcome to Kauym.");
        fileWriter.close();
         
     } catch (Exception e) {
        System.out.println("An Error: "+ e.getMessage());
     }
    
    // File Write Use Buffer


    try {
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("Output.txt",true));

        bufferedWriter.newLine();
        bufferedWriter.write("my project is the best.\n");
        bufferedWriter.write("Hi, this is a test.\n");
        bufferedWriter.write("this is a second line.");
        bufferedWriter.close();

        
    } catch (Exception e) {

        System.out.println("Find the error: "+ e.getMessage());
    }
        
    }
}