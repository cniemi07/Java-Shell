Java Shell
A Unix-style shell interpreter built in Java, developed as part of a CodeCrafters challenge.
Features

Built-in commands: echo, pwd, cd, type, exit
PATH resolution — finds and runs executables from your system PATH
Process spawning — runs external programs via Java's ProcessBuilder
Quoted string tokenization — correctly handles single and double quoted arguments

How to Run

Clone the repository
Compile with javac Main.java
Run with java Main

Usage
$ echo hello world
hello world
$ pwd
/home/user
$ type echo
echo is a shell builtin
$ cd ..
$ exit
Built With Java
