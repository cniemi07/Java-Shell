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
        String[] parts = command.split(" ");
        String cmd = parts[0];
        String arg = null;
        String executableFile = null;
       

        if (cmd.equalsIgnoreCase("exit")) break;
       
        else if (cmd.equalsIgnoreCase("echo")) 
        {
            if (parts.length > 1){
                String[] echo = new String[parts.length - 1];
                for (int i = 0; i < echo.length; i++)
                {
                    echo[i] = parts[i+1];
                }
            System.out.println(String.joing(" ", echo));
            }
        }
          else if (cmd.equalsIgnoreCase("type")) 
          {
            if (parts.length < 2){
                continue;
            }
          

            else if (parts[1].equalsIgnoreCase("echo") ||
             parts[1].equalsIgnoreCase("exit") || parts[1].equalsIgnoreCase("type")) {
                System.out.println(parts[1] + " is a shell builtin");
            }
        
            
            else {
            
                 String pathEnv = System.getenv("PATH");
                 String [] directories = pathEnv.split(File.pathSeparator);
                 for (int i = 0; i < directories.length;i++){
                    File f = new File(directories[i], parts[1]);
                    if (isValid(f)) {
                        System.out.println(parts[1] + " is " + f.getPath());
                       executableFile = f.getAbsolutePath();
            
                        break;
                    }
                    
                }
                 if (executableFile == null) System.out.println(parts[1] +  ": not found");
                 
            }
          }
        else{



            if (cmd.contains("/")){
                 File f = new File(cmd);
                    if (isValid(f)) {
                        executableFile = cmd;
            }
        }
            else {
           
                 String pathEnv = System.getenv("PATH");
                 String [] directories = pathEnv.split(File.pathSeparator);
                 for (int i = 0; i < directories.length; i++){
                    File f = new File(directories[i], cmd);
                    if (isValid(f)) {
                        executableFile = f.getAbsolutePath();
                        break;
                    }

                 }
                }
            if (executableFile == null)  System.out.println(cmd + ": command not found");

            else {
               // String[] argv = new String[parts.length+1];
              //  argv[0] = executableFile;
             //   for (int i = 0; i < parts.length; i++){
                   // argv[i+1] = parts[i];
             //   }
                ProcessBuilder pb =  new ProcessBuilder(parts);
    
                 pb.inheritIO();
                 Process p = pb.start();
                 p.waitFor();
            }
           
        }



       
       }    
    }
    static boolean isValid(File f){
        if (f.canExecute() && f.isFile() && f.exists()) return true;
        else return false;
        }
    }
