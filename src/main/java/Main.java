import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import net.datastructures.*;

public class Main {

    static List<String> tokenize(String command) {

        List<String> tokens = new ArrayList<>();
        StringBuilder currentToken = new StringBuilder();

        boolean inDoubleQuotes = false;
        boolean inSingleQuotes = false;

        for (int i = 0; i < command.length(); i++) {
            char c = command.charAt(i);

            if (c == '"' && !inSingleQuotes) {
                inDoubleQuotes = !inDoubleQuotes;
                continue;
            }

            if (c == '\'' && !inDoubleQuotes) {
                inSingleQuotes = !inSingleQuotes;
                continue;
            }

            if (Character.isWhitespace(c) && !inDoubleQuotes && !inSingleQuotes) {
                if (currentToken.length() > 0) {
                    tokens.add(currentToken.toString());
                    currentToken.setLength(0);
                }
                continue;
            }

            currentToken.append(c);
        }

        if (currentToken.length() > 0) {
            tokens.add(currentToken.toString());
        }

        return tokens;
    }

    public static void main(String[] args) throws Exception {

        Scanner input = new Scanner(System.in);

        Set<String> BUILTINS = new HashSet<>();
        BUILTINS.add("echo");
        BUILTINS.add("exit");
        BUILTINS.add("type");
        BUILTINS.add("pwd");
        BUILTINS.add("cd");
        String currentDirectory = System.getProperty("user.dir");
        while (true) {

            System.out.print("$ ");
            String command = input.nextLine();

            if (command.trim().isEmpty()) {
                continue;
            }

            List<String> tokenList = tokenize(command);
            if (tokenList.isEmpty()) continue;

            String[] parts = tokenList.toArray(new String[0]);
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
                }
                System.out.println();
            }

            else if (cmd.equals("type")) {

                if (parts.length < 2) {
                    continue;
                }

                else if (BUILTINS.contains(parts[1])) {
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
            else if(cmd.equals("pwd")){
                System.out.println(currentDirectory);

            }
            else if (cmd.equals("cd")){
                if (parts.length > 1) {
                String newPath = parts[1];
                File f = new File(newPath);
                if (!f.exists() || !f.isDirectory()){
                        System.err.println("cd: " + newPath + ": No such file or directory");
                }
                else {
                  currentDirectory = f.getAbsolutePath();
                  }
             }
            

          }

            else {

                executableFile = findExecutable(cmd);

                if (executableFile == null) {
                    System.err.println(cmd + ": command not found");
                }

                else {
                    ProcessBuilder pb = new ProcessBuilder(parts);
                    File workingDir = new File(currentDirectory);
                    pb.directory(workingDir);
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
        if (pathEnv == null) return null;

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