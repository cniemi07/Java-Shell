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
       
        else if (parts[0].equalsIgnoreCase("echo")) 
        {
            if (parts.length > 1){
            System.out.println(parts[1]);
            }
        }
          else if (parts[0].equalsIgnoreCase("type")) 
          {
            if (parts.length >  1 && parts[1].equals("echo") || parts[1].equals("exit") || parts[1].equals("type")) {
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
