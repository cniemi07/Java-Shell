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

        if (parts[1].ignoreCaseEquals("exit")) break;
       
        if (parts[1].ignoreCaseEquals("echo")) 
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
