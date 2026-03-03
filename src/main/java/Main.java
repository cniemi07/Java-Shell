import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

 Scanner input = new Scanner(System.in);
 String command;
 String err_msg;
       while(true){
         System.out.print("$ ");
      
        
        command = input.nextLine();
        if (command.trim().isEmpty()) {
            continue;
        }
        if (command.toLowerCase().equals("exit"))
        {break;}
        err_msg = command + ": command not found";
         
        System.out.println(err_msg);
       
       }    
    }
}
