import java.io.File;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);

        Set<String> BUILTINS = new HashSet<>();
        BUILTINS.add("echo");
        BUILTINS.add("exit");
        BUILTINS.add("type");
        BUILTINS.add("pwd");
        BUILTINS.add("cd");

        while (true) {

            System.out.print("$ ");

            String command = input.nextLine();
            if (command.trim().isEmpty()) {
                continue;
            }

            String[] parts = command.split("\\s+");
            String cmd = parts[0];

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
                }

                System.out.println();
            }

            else if (cmd.equals("type")) {

                if (parts.length < 2) {
                    continue;
                }

                String target = parts[1];

                if (BUILTINS.contains(target)) {
                    System.out.println(target + " is a shell builtin");
                } else {
                    String executableFile = findExecutable(target);

                    if (executableFile == null) {
                        System.out.println(target + ": not found");
                    } else {
                        System.out.println(target + " is " + executableFile);
                    }
                }
            }

            else {

                String executableFile = findExecutable(cmd);

                if (executableFile == null) {
                    System.err.println(cmd + ": command not found");
                } else {
                    ProcessBuilder pb = new ProcessBuilder(parts);
                    pb.inheritIO();
                    Process p = pb.start();
                    p.waitFor();
                }
            }
        }
    }

    static boolean isValid(File f) {
        return f.exists() && f.isFile() && f.canExecute();
    }

    static String findExecutable(String cmd) {

        if (cmd.contains("/")) {
            File f = new File(cmd);
            return isValid(f) ? cmd : null;
        }

        String pathEnv = System.getenv("PATH");
        if (pathEnv == null) {
            return null;
        }

        String[] directories = pathEnv.split(File.pathSeparator);

        for (String dir : directories) {
            File f = new File(dir, cmd);
            if (isValid(f)) {
                return f.getAbsolutePath();
            }
        }

        return null;
    }
}