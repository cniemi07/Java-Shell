import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);
        String command;

        while (true) {

            System.out.print("$ ");

            command = input.nextLine();
            if (command.trim().isEmpty()) {
                continue;
            }

            String[] parts = command.split("\\s+");
            String cmd = parts[0];
            String executableFile = null;

            if (cmd.equalsIgnoreCase("exit")) {
                break;
            }

            else if (cmd.equalsIgnoreCase("echo")) {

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

            else if (cmd.equalsIgnoreCase("type")) {

                if (parts.length < 2) {
                    continue;
                }

                else if (
                    parts[1].equalsIgnoreCase("echo") ||
                    parts[1].equalsIgnoreCase("exit") ||
                    parts[1].equalsIgnoreCase("type")
                ) {
                    System.out.println(parts[1] + " is a shell builtin");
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

                executableFile = findExecutable(cmd);

                if (executableFile == null) {
                    System.err.println(cmd + ": command not found");
                }

                else {
                    parts[0] = executableFile;
                    ProcessBuilder pb = new ProcessBuilder(parts);

                    pb.inheritIO();
                    Process p = pb.start();
                    p.waitFor();
                }
            }
        }
    }

    static boolean isValid(File f) {
        if (f.canExecute() && f.isFile() && f.exists()) {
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
}