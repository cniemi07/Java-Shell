import java.io.File;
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
        String cmd = parts[0];
        String arg = null;
        if (parts.length > 1)  arg = parts[1];

        if (cmd.equalsIgnoreCase("exit")) break;
       
        else if (cmd.equalsIgnoreCase("echo")) 
        {
            if (parts.length > 1){
            System.out.println(arg);
            }
        }
          else if (cmd.equalsIgnoreCase("type")) 
          {
            if (arg == null){
                continue;
            }
          

            else if (arg.equalsIgnoreCase("echo") ||
             arg.equalsIgnoreCase("exit") || arg.equalsIgnoreCase("type")) {
                System.out.println(arg + " is a shell builtin");
            }
        
            
            else {
                boolean found = false;
                 String pathEnv = System.getenv("PATH");
                 String [] directories = pathEnv.split(File.pathSeparator);
                 for (int i = 0; i < directories.length;i++){
                    File f = new File(directories[i], arg);
                    if (f.exists() && f.isFile() && f.canExecute()) {
                        System.out.println(arg + " is " + f.getPath());
                        found  = true;
                        break;
                    }
                    
                 }
                 if (!found) System.out.println(arg +  ": not found");
            }
          }
        else{
        err_msg = command + ": command not found";
         
        System.out.println(err_msg);
        }
       }    
    }
}
