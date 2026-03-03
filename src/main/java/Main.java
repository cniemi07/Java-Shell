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
        String[] parts = command.split(" ", 2);

        if (parts[0].equalsIgnoreCasequals("exit")) break;
       
        if (parts[0].equalsIgnoreCase("echo")) 
        {
            String echo = command.substring(4);
            System.out.println(echo);

        }
        else{
        err_msg = command + ": command not found";
         
        System.out.println(err_msg);
        }
       }    
    }
}
