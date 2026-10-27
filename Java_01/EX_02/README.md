## 1. What is the JVM?

The JVM (Java Virtual Machine) is the program that runs my .class file. javac does not
translate my code for my CPU: it writes bytecode, simple instructions that the JVM
understands. On each computer, a JVM made for that system reads this bytecode and does the
real work. This is why the same Hello.class file runs on Windows, Linux and macOS: my file
never changes, only the JVM under it does. It is like a small machine inside the computer.

Source: https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-1.html

## 2. The JDK and the JRE: what is the difference?

The JRE is only for running Java: the JVM plus the libraries. The JDK is the JRE plus the
tools I need to write Java, like javac (the compiler) and javap. In EX_00 I had to type
javac Test.java, and a JRE has no javac at all: it would answer "command not found". So
the JRE alone cannot do the exercise. That is why we install the JDK, which is bigger
because it contains both the tools and the JRE.

Source: https://docs.oracle.com/en/java/javase/21/docs/specs/man/index.html

## 3. What is inside Hello.class? (javap -c Hello)

Compiled from "Hello.java"
public class Hello {
  public Hello();
    Code:
       0: aload_0
       1: invokespecial #1                  // Method java/lang/Object."<init>":()V
       4: return

  public static void main(java.lang.String[]);
    Code:
       0: ldc           #7                  // String Eason
       2: astore_1
       3: ldc           #9                  // String 2024900807
       5: astore_2
       6: getstatic     #11                 // Field java/lang/System.out:Ljava/io/PrintStream;
       9: aload_1
      10: invokedynamic #17,  0             // InvokeDynamic #0:makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
      15: invokevirtual #21                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
      18: getstatic     #11                 // Field java/lang/System.out:Ljava/io/PrintStream;
      21: aload_2
      22: invokedynamic #27,  0             // InvokeDynamic #1:makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
      27: invokevirtual #21                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
      30: getstatic     #11                 // Field java/lang/System.out:Ljava/io/PrintStream;
      33: ldc           #28                 // String I am learning Java.
      35: invokevirtual #21                 // Method java/io/PrintStream.println:(Ljava/lang/String;)V
      38: return
}

Two lines explained:

1: invokespecial #1              // Method java/lang/Object."<init>":()V
I never wrote a constructor, but javap shows "public Hello();". javac adds a default
constructor for me, and it only calls the constructor of Object, because every class in
Java extends Object. The line before it, 0: aload_0, passes "this" (the object itself) as
the argument of that call.

10: invokedynamic #17, 0          // InvokeDynamic #0:makeConcatWithConstants:(Ljava/lang/String;)Ljava/lang/String;
The + between two strings is not one instruction. javac turns it into a call that builds
the new string while the program runs. Before Java 9 it created a StringBuilder and called
append instead; the new way is shorter and faster. Just above, 0: ldc #7 // String Eason
only loads my name into a variable.

Source: https://docs.oracle.com/en/java/javase/21/docs/specs/man/javap.html

## 4. Is Python really never compiled?

Not exactly. Python compiles too: when I import or run a .py file, it is first translated
into bytecode, and the result is saved in a __pycache__ folder (the .pyc file). Then
Python runs that bytecode. The differences: I never type a compile command, the .pyc is
only a cache that Python rebuilds when I change the .py, and I do not give it to other
people, while in Java the .class written by javac is exactly what I run. Java also checks
types before running, Python only when the line runs.

Source: https://docs.python.org/3/tutorial/modules.html#compiled-python-files

## 5. Three companies or apps in China that use Java

1. Alibaba (Taobao and Tmall). Java is their main language for the shop backend. They
   created Dubbo, a Java tool that connects their services, and they wrote the Alibaba Java
   Coding Guidelines for their Java teams.

   Source: https://github.com/alibaba/p3c

2. Meituan (food delivery). Their order backend is Java, and they made Leaf, a Java tool
   that generates unique order IDs.

   Source: https://github.com/Meituan-Dianping/Leaf

3. JD.com (online shopping). JoyQueue, the messaging system that carries messages between
   their services, is written in Java.

   Source: https://github.com/jd-opensource/joyqueue

## 6. My method

Three questions I asked an AI for this exercise:

1. What is inside a .class file, and what does javap -c show?
2. Why does javap show a constructor when I did not write one?
3. Does Python compile my .py file, or does it really read the text directly?

How I checked one answer: for question 3, I did not trust the answer. I wrote a small
mod.py, imported it in Python, and a __pycache__ folder appeared next to it; I deleted it,
imported again, and it came back. The official Python page says the same thing, so I kept
the answer.
