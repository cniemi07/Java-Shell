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
        if ("exit".equalsIgnoreCase(command)) break;
       
        if ("echo".equalsIgnoreCase(command)) 
        {
            System.out.println(command);
            System.out.println();
        }
        else{
        err_msg = command + ": command not found";
         
        System.out.println(err_msg);
        }
       }    
    }
}
