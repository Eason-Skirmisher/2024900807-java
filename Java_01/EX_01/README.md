Q1:
new file: Hello.class
javac generates it, java starts the JVM → JVM executes it

Q2:
hello.java:1: 错误: 类 Hello 是公共的, 应在名为 Hello.java 的文件中声明
public class Hello {
       ^
1 个错误

Reason: The class name of a public class must exactly match the file name. Windows isn’t case-sensitive, but Javac is. VS Code's Java extension renamed the class too when I renamed the file, so the mismatch disappeared. I had to change the class name back manually.

Q3:
错误: 在类 Hello 中找不到 main 方法, 请将 main 方法定义为:
   public static void main(String[] args)
否则 JavaFX 应用程序类必须扩展javafx.application.Application

Main is just an ordinary method name, the syntax is legal, and javac doesn't check what a method is called, so it compiles. When the JVM starts a class, it looks for the entry point using a fixed signature, which is public static void main(String[]). If the signature doesn’t match, it throws a "Main method not found" error.