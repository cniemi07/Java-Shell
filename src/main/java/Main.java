import java.io.File;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);
        String command;
        Set<String> BUILTINS = new HashSet<>();
        BUILTINS.add("echo");
        BUILTINS.add("exit");
        BUILTINS.add("type");
        BUILTINS.add("pwd");
        BUILTINS.add("cd");

        while (true) {

            System.out.print("$ ");

            command = input.nextLine();
            if (command.trim().isEmpty()) {
                continue;
            }

            String[] parts = command.split("\\s+");
            String cmd = parts[0];
            String executableFile = null;
            
                
            

            if (cmd.equals("exit")) {
                break;
            }

            else if (cmd.equals("echo")) {

                if (parts.length > 1) {
             for (int i = 1; i < parts.length; i++) {
                 System.out.print(parts[i]);

                    if (i < parts.length - 1) {
                        System.out.print(" ");
                    }
                }
                    System.out.println();
             } else {
                  System.out.println();
                    }
            }

          else if (cmd.equals("type")) {

            if (parts.length < 2) {
                    continue;
            }

            else if (BUILTINS.contains(parts[1])) System.out.println(parts[1] + " is a shell builtin");
                
        }
    
         else {

                    executableFile = findExecutable(parts[1]);

                    if (executableFile == null) {
                        System.out.println(parts[1] + ": not found");
                    } else {
                        System.out.println(parts[1] + " is " + executableFile);
                    }
                }
            }

            else {

              //  executableFile = findExecutable(cmd);

                if (executableFile == null) {
                    System.err.println(cmd + ": command not found");
                }

                else {
                    
                    ProcessBuilder pb = new ProcessBuilder(parts);

                    pb.inheritIO();
                    Process p = pb.start();
                    p.waitFor();
                }
            }
        }
    }

    static boolean isValid(File f) {
        if (f.exists() && f.isFile() && f.canExecute()) {
            return true;
        } else {
            return false;
        }
    }

    static String findExecutable(String cmd) {

        if (cmd.contains("/")) {

            File f = new File(cmd);

            if (isValid(f)) {
                return cmd;
            } else {
                return null;
            }
        }

        else {

            String pathEnv = System.getenv("PATH");
            if (pathEnv == null) return null;

            String[] directories = pathEnv.split(File.pathSeparator);

            for (int i = 0; i < directories.length; i++) {
                File f = new File(directories[i], cmd);
                if (isValid(f)) {
                    return f.getAbsolutePath();
                }
            }

            return null;
        }
    }
