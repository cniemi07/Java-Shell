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

        if (parts[0].equalsIgnoreCase("exit")) break;
       
        if (parts[0].equalsIgnoreCase("echo")) 
        {
            if (parts.length > 1){
            System.out.println(parts[1]);
            }
        }
          if (parts[0].equalsIgnoreCase("type")) 
          {
            if (parts[1].equals("echo" || "exit" || "type")) {
                System.out.println(parts[1] + " is a shell builtin");
            }
            else {
                System.out.println(parts[1] + ": is an invalid command");
            }
          }
        else{
        err_msg = command + ": command not found";
         
        System.out.println(err_msg);
        }
       }    
    }
}
